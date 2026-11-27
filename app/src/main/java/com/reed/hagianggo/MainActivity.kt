package com.reed.hagianggo

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoMode
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.core.content.ContextCompat
import com.reed.hagianggo.model.elevationMeters
import com.reed.hagianggo.ui.MainViewModel
import com.reed.hagianggo.ui.components.*
import com.reed.hagianggo.ui.screens.NearbyScreen
import com.reed.hagianggo.ui.screens.NotebookScreen
import com.reed.hagianggo.ui.screens.TodayScreen
import com.reed.hagianggo.ui.screens.TripScreen
import com.reed.hagianggo.ui.theme.*
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onResume() {
        super.onResume()
        viewModel.onAppResumed()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            HaGiangGoTheme {
                val context = LocalContext.current
                val selectedTab by viewModel.selectedTab.collectAsState()
                val activeNavigation by viewModel.activeNavigation.collectAsState()
                val notificationMessage by viewModel.notificationMessage.collectAsState()
                val isFullScreenNav = activeNavigation != null && selectedTab == 0

                BackHandler(enabled = isFullScreenNav) {
                    viewModel.stopInAppNavigation()
                }

                var showGlobalZonePicker by remember { mutableStateOf(false) }
                val snackbarHostState = remember { SnackbarHostState() }

                val permissionLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestMultiplePermissions()
                ) { permissions ->
                    val fineGranted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true
                    val coarseGranted = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
                    if (fineGranted || coarseGranted) {
                        viewModel.locationTracker.startListening()
                    }
                }

                LaunchedEffect(Unit) {
                    val hasFine = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.ACCESS_FINE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED
                    val hasPostNotif = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                        ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.POST_NOTIFICATIONS
                        ) == PackageManager.PERMISSION_GRANTED

                    val missingPerms = mutableListOf<String>()
                    if (!hasFine) {
                        missingPerms.add(Manifest.permission.ACCESS_FINE_LOCATION)
                        missingPerms.add(Manifest.permission.ACCESS_COARSE_LOCATION)
                    }
                    if (!hasPostNotif && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        missingPerms.add(Manifest.permission.POST_NOTIFICATIONS)
                    }

                    if (missingPerms.isNotEmpty()) {
                        permissionLauncher.launch(missingPerms.toTypedArray())
                    }
                }

                LaunchedEffect(notificationMessage) {
                    notificationMessage?.let { msg ->
                        snackbarHostState.showSnackbar(msg)
                        viewModel.clearNotification()
                    }
                }

                // Keep-Alive Pre-Warmed Tab Host: giữ MapView và 4 tab ấm trong bộ nhớ,
                // chuyển tab ngay lập tức (0ms cold inflation) mà không phá hủy OSMDroid MapView.
                val mountedTabs = remember { mutableStateListOf(selectedTab) }
                if (selectedTab !in mountedTabs) {
                    mountedTabs.add(selectedTab)
                }

                LaunchedEffect(Unit) {
                    delay(450L)
                    for (tabIdx in listOf(0, 1, 2, 3)) {
                        if (tabIdx !in mountedTabs) {
                            withFrameNanos { }
                            mountedTabs.add(tabIdx)
                            delay(200L)
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(AppBackground)
                ) {
                    // 1. Khung 4 màn hình giữ trạng thái mượt mà tức thì
                    Box(modifier = Modifier.fillMaxSize()) {
                        for (tab in mountedTabs) {
                            key(tab) {
                                KeepAliveTabSlot(
                                    tabIndex = tab,
                                    selectedTab = selectedTab
                                ) {
                                    when (tab) {
                                        0 -> TripScreen(viewModel = viewModel)
                                        1 -> TodayScreen(viewModel = viewModel)
                                        2 -> NearbyScreen(viewModel = viewModel)
                                        3 -> NotebookScreen(viewModel = viewModel)
                                    }
                                }
                            }
                        }
                    }

                    // 1B. Lớp Scrim chuyển sắc mờ mép trên & dưới cho các tab cuộn (chống đè chữ tuyệt đối)
                    if (!isFullScreenNav && selectedTab != 0) {
                        val topScrimHeight = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 72.dp
                        val bottomScrimHeight = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 84.dp
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .fillMaxWidth()
                                .height(topScrimHeight)
                                .background(
                                    Brush.verticalGradient(
                                        0.0f to AppBackground,
                                        0.72f to AppBackground.copy(alpha = 0.96f),
                                        1.0f to Color.Transparent
                                    )
                                )
                        )
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .fillMaxWidth()
                                .height(bottomScrimHeight)
                                .background(
                                    Brush.verticalGradient(
                                        0.0f to Color.Transparent,
                                        0.32f to AppBackground.copy(alpha = 0.94f),
                                        1.0f to AppBackground
                                    )
                                )
                        )
                    }

                    // 2. Cụm Header nổi kiểu Flighty (thu nhận state cục bộ tránh recompose cả 4 tab)
                    AnimatedVisibility(
                        visible = !isFullScreenNav,
                        enter = fadeIn(tween(180)) + slideInVertically { -it / 2 },
                        exit = fadeOut(tween(150)) + slideOutVertically { -it / 2 },
                        modifier = Modifier.align(Alignment.TopCenter)
                    ) {
                        MainFloatingHeaderHost(
                            viewModel = viewModel,
                            onOpenZonePicker = { showGlobalZonePicker = true }
                        )
                    }

                    // 3. Snackbar thông báo nằm gọn ngay trên Thanh viên thuốc đáy
                    SnackbarHost(
                        hostState = snackbarHostState,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .navigationBarsPadding()
                            .padding(bottom = if (isFullScreenNav) 210.dp else 82.dp, start = 16.dp, end = 16.dp)
                    )

                    // 4. Thanh điều hướng viên thuốc nổi (ẩn mượt khi đang Dẫn đường Full-Screen)
                    AnimatedVisibility(
                        visible = !isFullScreenNav,
                        enter = fadeIn(tween(180)) + slideInVertically { it / 2 },
                        exit = fadeOut(tween(150)) + slideOutVertically { it / 2 },
                        modifier = Modifier.align(Alignment.BottomCenter)
                    ) {
                        FloatingPillNavBar(
                            selectedTab = selectedTab,
                            onTabSelected = { viewModel.selectTab(it) }
                        )
                    }
                }

                // 5. Toàn bộ BottomSheet & Dialog được tách phạm vi StateFlow riêng
                MainOverlaysHost(
                    viewModel = viewModel,
                    showGlobalZonePicker = showGlobalZonePicker,
                    onDismissZonePicker = { showGlobalZonePicker = false }
                )
            }
        }
    }
}

@Composable
private fun KeepAliveTabSlot(
    tabIndex: Int,
    selectedTab: Int,
    content: @Composable () -> Unit
) {
    val isActive = tabIndex == selectedTab
    val alpha by animateFloatAsState(
        targetValue = if (isActive) 1f else 0f,
        animationSpec = tween(durationMillis = 125, easing = FastOutSlowInEasing),
        label = "TabAlpha"
    )
    val offsetDp by animateDpAsState(
        targetValue = when {
            isActive -> 0.dp
            tabIndex > selectedTab -> 12.dp
            else -> (-12).dp
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = 900f
        ),
        label = "TabOffset"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .zIndex(if (isActive) 1f else 0f)
            .layout { measurable, constraints ->
                val placeable = measurable.measure(constraints)
                layout(placeable.width, placeable.height) {
                    if (isActive || alpha > 0.005f) {
                        placeable.placeRelative(0, 0)
                    }
                }
            }
            .graphicsLayer {
                this.alpha = alpha
                this.translationX = offsetDp.toPx()
            }
            .pointerInput(isActive) {
                if (!isActive) {
                    awaitPointerEventScope {
                        while (true) {
                            val ev = awaitPointerEvent(PointerEventPass.Initial)
                            ev.changes.forEach { it.consume() }
                        }
                    }
                }
            }
    ) {
        content()
    }
}

@Composable
private fun MainFloatingHeaderHost(
    viewModel: MainViewModel,
    onOpenZonePicker: () -> Unit
) {
    val activeZone by viewModel.activeZone.collectAsState()
    val liveRideState by viewModel.liveRideState.collectAsState()
    val isGpsEnabled by viewModel.isGpsEnabled.collectAsState()
    val currentLocation by viewModel.currentLocation.collectAsState()
    val isOutsideHaGiang by viewModel.isOutsideHaGiang.collectAsState()

    FlightyFloatingHeader(
        activeZoneName = activeZone?.name ?: "TP. Hà Giang",
        activeAltitudeMeters = if (liveRideState.isTracking && liveRideState.currentAltitude > 10) {
            liveRideState.currentAltitude.toInt()
        } else {
            activeZone?.elevationMeters ?: 120
        },
        isGpsLive = isGpsEnabled && currentLocation != null,
        isOutsideHaGiang = isOutsideHaGiang,
        isTrackingRide = liveRideState.isTracking,
        currentSpeedKmh = liveRideState.currentSpeedKmh,
        onStatusClick = {
            if (liveRideState.isTracking) {
                viewModel.openCockpit()
            } else {
                onOpenZonePicker()
            }
        },
        onWhatNowClick = { viewModel.openWhatNow() }
    )
}

@Composable
private fun MainOverlaysHost(
    viewModel: MainViewModel,
    showGlobalZonePicker: Boolean,
    onDismissZonePicker: () -> Unit
) {
    val context = LocalContext.current

    // Modal Đổi cụm chặng nhanh từ Header Pill
    if (showGlobalZonePicker) {
        val zones by viewModel.zones.collectAsState()
        AlertDialog(
            onDismissRequest = onDismissZonePicker,
            containerColor = SurfaceWhite,
            shape = RoundedCornerShape(20.dp),
            title = {
                Text(
                    "Chọn cụm chặng hiện tại",
                    color = TextPrimary,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            },
            text = {
                LazyColumn {
                    item {
                        ListItem(
                            headlineContent = { Text("Tự động theo GPS", color = EmeraldGreenText, fontWeight = FontWeight.SemiBold) },
                            leadingContent = { Icon(Icons.Default.AutoMode, contentDescription = null, tint = EmeraldGreen) },
                            colors = ListItemDefaults.colors(containerColor = SurfaceWhite),
                            modifier = Modifier.clickable {
                                viewModel.setManualZoneOverride(null)
                                onDismissZonePicker()
                            }
                        )
                        HorizontalDivider(color = BorderSubtle)
                    }
                    items(zones) { zone ->
                        ListItem(
                            headlineContent = { Text("${zone.seq}. ${zone.name}", color = TextPrimary, fontWeight = FontWeight.Medium) },
                            supportingContent = { Text("Độ cao ~${zone.elevationMeters}m", color = TextSecondary) },
                            leadingContent = { Icon(Icons.Default.Place, contentDescription = null, tint = ElectricOrange) },
                            colors = ListItemDefaults.colors(containerColor = SurfaceWhite),
                            modifier = Modifier.clickable {
                                viewModel.setManualZoneOverride(zone.id)
                                onDismissZonePicker()
                            }
                        )
                    }
                }
            },
            confirmButton = {
                ShadcnButton(
                    onClick = onDismissZonePicker,
                    variant = ShadcnButtonVariant.Ghost
                ) {
                    Text("Đóng", color = TextSecondary)
                }
            }
        )
    }

    // Bottom Sheet: Làm gì bây giờ?
    val isWhatNowOpen by viewModel.isWhatNowOpen.collectAsState()
    if (isWhatNowOpen) {
        val whatNowQuery by viewModel.whatNowQuery.collectAsState()
        val zones by viewModel.zones.collectAsState()
        val activeZone by viewModel.activeZone.collectAsState()
        val suggestions by viewModel.whatNowSuggestions.collectAsState()
        WhatNowBottomSheet(
            query = whatNowQuery,
            zones = zones,
            activeZone = activeZone,
            suggestions = suggestions,
            onQueryChanged = { updated -> viewModel.updateWhatNowQuery(updated) },
            onZoneManualSelected = { zoneId -> viewModel.setManualZoneOverride(zoneId) },
            onRefreshAlternative = { viewModel.refreshWhatNowAlternative() },
            onToggleBookmark = { id -> viewModel.toggleBookmark(id) },
            onToggleVisited = { id -> viewModel.toggleVisited(id) },
            onNavigateInApp = { place -> viewModel.requestNavigationTo(place) },
            onDismiss = { viewModel.closeWhatNow() }
        )
    }

    // Dialog: Thêm / Sửa địa điểm
    val isPlaceFormOpen by viewModel.isPlaceFormOpen.collectAsState()
    if (isPlaceFormOpen) {
        val editingPlace by viewModel.editingPlace.collectAsState()
        val zones by viewModel.zones.collectAsState()
        val activeZone by viewModel.activeZone.collectAsState()
        PlaceFormDialog(
            initialPlace = editingPlace,
            zones = zones,
            defaultZoneId = activeZone?.id ?: "tp_ha_giang",
            onSave = { place -> viewModel.savePlace(place) },
            onDelete = { id -> viewModel.deletePlace(id) },
            onDismiss = { viewModel.closePlaceFormDialog() }
        )
    }

    // Cockpit HUD Chạy xe (Live Ride Mode)
    val isCockpitOpen by viewModel.isCockpitOpen.collectAsState()
    if (isCockpitOpen) {
        val liveRideState by viewModel.liveRideState.collectAsState()
        val fuelState by viewModel.fuelState.collectAsState()
        val fuelAdvisory by viewModel.fuelAdvisory.collectAsState()
        LiveRideCockpitSheet(
            state = liveRideState,
            fuelState = fuelState,
            fuelAdvisory = fuelAdvisory,
            onRefuelFull = { viewModel.markTankRefueled() },
            onOpenSos = {
                viewModel.closeCockpit()
                viewModel.openSosSheet()
            },
            onNavigateInApp = { place -> viewModel.requestNavigationTo(place) },
            onPause = { viewModel.pauseRide() },
            onResume = { viewModel.resumeRide() },
            onStop = { viewModel.stopRide() },
            onDismiss = { viewModel.closeCockpit() }
        )
    }

    // Bottom Sheet: Cứu hộ đèo núi & Phát tọa độ SMS sóng 2G
    val isSosSheetOpen by viewModel.isSosSheetOpen.collectAsState()
    if (isSosSheetOpen) {
        val currentLocation by viewModel.currentLocation.collectAsState()
        val isGpsEnabled by viewModel.isGpsEnabled.collectAsState()
        val liveRideState by viewModel.liveRideState.collectAsState()
        val activeZone by viewModel.activeZone.collectAsState()
        val places by viewModel.places.collectAsState()
        val fuelState by viewModel.fuelState.collectAsState()
        MountainSosSheet(
            currentLat = currentLocation?.first,
            currentLng = currentLocation?.second,
            isGpsLive = isGpsEnabled && currentLocation != null,
            currentAltitudeM = if (liveRideState.isTracking && liveRideState.currentAltitude > 10) {
                liveRideState.currentAltitude.toInt()
            } else {
                activeZone?.elevationMeters ?: 120
            },
            activeZone = activeZone,
            places = places,
            emergencyPhone = fuelState.emergencyContactPhone,
            onSaveEmergencyPhone = { phone -> viewModel.saveEmergencyPhone(phone) },
            onNotify = { msg -> viewModel.notifyMessage(msg) },
            onNavigateInApp = { place -> viewModel.requestNavigationTo(place) },
            onDismiss = { viewModel.closeSosSheet() }
        )
    }

    // Bottom Sheet: Hỏi lựa chọn Bản đồ trong app hoặc Google Maps (khi chọn "Hỏi mỗi lần")
    val pendingNavChoicePlace by viewModel.pendingNavChoicePlace.collectAsState()
    pendingNavChoicePlace?.let { destPlace ->
        NavigationChoiceSheet(
            place = destPlace,
            onChooseInApp = { rememberDefault ->
                viewModel.confirmNavChoiceInApp(destPlace, rememberDefault)
            },
            onChooseGoogleMaps = { rememberDefault ->
                viewModel.confirmNavChoiceGoogleMaps(destPlace, rememberDefault)
            },
            onDismiss = { viewModel.dismissNavChoice() }
        )
    }

    // Bottom Sheet: Dự báo thời tiết đèo cao & Tỷ lệ săn mây 8 cụm
    val isWeatherSheetOpen by viewModel.isWeatherSheetOpen.collectAsState()
    if (isWeatherSheetOpen) {
        val zones by viewModel.zones.collectAsState()
        val activeZone by viewModel.activeZone.collectAsState()
        val weatherForecasts by viewModel.weatherForecasts.collectAsState()
        val isWeatherSyncing by viewModel.isWeatherSyncing.collectAsState()
        WeatherCloudSheet(
            zones = zones,
            activeZone = activeZone,
            forecasts = weatherForecasts,
            isSyncing = isWeatherSyncing,
            onSyncNow = { viewModel.syncMountainWeatherNow() },
            onApplyToWhatNow = { zone, fc -> viewModel.applyZoneWeatherToWhatNow(zone, fc) },
            onDismiss = { viewModel.closeWeatherSheet() }
        )
    }

    // Bottom Sheet: Xuất Poster Tổng kết Chuyến đi (Strava × Polarsteps)
    val isRecapSheetOpen by viewModel.isRecapSheetOpen.collectAsState()
    if (isRecapSheetOpen) {
        val tripConfig by viewModel.tripConfig.collectAsState()
        val zones by viewModel.zones.collectAsState()
        val places by viewModel.places.collectAsState()
        val expenses by viewModel.expenses.collectAsState()
        val journal by viewModel.journal.collectAsState()
        val rideStats by viewModel.rideStats.collectAsState()
        TripRecapSheet(
            tripConfig = tripConfig,
            zones = zones,
            places = places,
            expenses = expenses,
            journalCount = journal.size,
            rideStats = rideStats,
            onNotify = { msg -> viewModel.notifyMessage(msg) },
            onDismiss = { viewModel.closeRecapSheet() }
        )
    }

    // Dialog: Tải gói Bản đồ Offline lưu vĩnh viễn vào filesDir
    val isOfflineMapDialogOpen by viewModel.isOfflineMapDialogOpen.collectAsState()
    if (isOfflineMapDialogOpen) {
        val offlineMapStatus by viewModel.offlineMapStatus.collectAsState()
        OfflineMapPackDialog(
            status = offlineMapStatus,
            onStartDownload = { viewModel.startOfflineMapDownload() },
            onCancelDownload = { viewModel.cancelOfflineMapDownload() },
            onPreviewOfflineLayer = { viewModel.previewOfflineTopoLayer() },
            onDismiss = { viewModel.closeOfflineMapDialog() }
        )
    }

    // Bottom Sheet: Chụp nhanh gắn Watermark Độ cao & Tọa độ GPS
    val quickSnapRequest by viewModel.quickSnapRequest.collectAsState()
    quickSnapRequest?.let { req ->
        val zones by viewModel.zones.collectAsState()
        val currentLocation by viewModel.currentLocation.collectAsState()
        val liveRideState by viewModel.liveRideState.collectAsState()
        QuickSnapSheet(
            request = req,
            zones = zones,
            currentLat = currentLocation?.first,
            currentLng = currentLocation?.second,
            liveAltitudeM = if (liveRideState.isTracking && liveRideState.currentAltitude > 10) {
                liveRideState.currentAltitude.toInt()
            } else {
                0
            },
            onSaveToJournal = { placeId, dayNum, zId, contentText, savedPhotoPath ->
                viewModel.addJournalEntry(placeId, dayNum, zId, contentText, savedPhotoPath)
                viewModel.closeQuickSnap()
                viewModel.notifyMessage("📷 Đã lưu ảnh gắn Watermark vào Nhật ký!")
            },
            onNotify = { msg -> viewModel.notifyMessage(msg) },
            onDismiss = { viewModel.closeQuickSnap() }
        )
    }
}
