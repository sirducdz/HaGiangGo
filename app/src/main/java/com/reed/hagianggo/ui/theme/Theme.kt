package com.reed.hagianggo.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Giao diện Tối Karst Expedition (mặc định theo thiết kế Google Stitch Mẫu 5)
private val DarkColorScheme = darkColorScheme(
    primary = ElectricOrange,
    onPrimary = Color.White,
    primaryContainer = ElectricOrangeSoft,
    onPrimaryContainer = ElectricOrangeHover,
    secondary = EmeraldGreenText,
    onSecondary = Color(0xFF003827),
    secondaryContainer = EmeraldGreenSoft,
    onSecondaryContainer = EmeraldGreenText,
    tertiary = SkyTelemetry,
    onTertiary = Color(0xFF00354A),
    tertiaryContainer = SkyTelemetrySoft,
    onTertiaryContainer = SkyTelemetry,
    background = AppBackground,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceMuted,
    onSurfaceVariant = TextSecondary,
    outline = BorderSubtle,
    outlineVariant = BorderMedium,
    error = RoseDestructive,
    onError = Color.White,
    errorContainer = RoseDestructiveSoft,
    onErrorContainer = RoseDestructiveText
)

private val LightColorScheme = lightColorScheme(
    primary = ElectricOrange,
    onPrimary = Color.White,
    primaryContainer = ElectricOrangeSoft,
    onPrimaryContainer = ElectricOrangeHover,
    secondary = EmeraldGreen,
    onSecondary = Color.White,
    background = AppBackground,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceMuted,
    onSurfaceVariant = TextSecondary,
    outline = BorderSubtle,
    outlineVariant = BorderMedium,
    error = RoseDestructive,
    onError = Color.White
)

@Composable
fun HaGiangGoTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Transparent.toArgb()
            window.navigationBarColor = Color.Transparent.toArgb()
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !darkTheme
            controller.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
