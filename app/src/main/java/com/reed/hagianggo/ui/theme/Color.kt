package com.reed.hagianggo.ui.theme

import androidx.compose.ui.graphics.Color

// ==========================================
// Karst Expedition Palette (Google Stitch Mẫu 5)
// High-contrast Dark Topographic Cockpit & Expedition UI
// ==========================================

// Bề mặt & Nền (Karst Stratification)
val KarstLowest = Color(0xFF080F15)       // Rãnh sâu địa hình & viền halo chữ bản đồ
val AppBackground = Color(0xFF0D141A)     // Obsidian Ground: Nền tổng thể toàn ứng dụng
val KarstSheetLow = Color(0xFF151C22)     // Karst Sheet: Nền tấm kéo trượt 3 nấc & BottomSheet
val SurfaceWhite = Color(0xFF192026)      // Karst Card: Bề mặt Card, Bento Box, Pill chính
val SurfaceCard = SurfaceWhite
val SurfaceGlass = Color(0xEB192026)      // Kính mờ Obsidian 92% cho Header & Thanh Nav nổi
val SurfaceMuted = Color(0xFF242B31)      // Basalt High: Khay Segmented Tab, Box phụ, Squircle
val SurfaceHover = Color(0xFF2F363C)      // Đá bazan sáng: Trạng thái nhấn, viên nang tab chọn
val SoftShadowColor = Color(0x8A000000)   // Bóng đổ sâu cho lớp nổi trên bản đồ tối
val SoftAmbientShadow = Color(0x66000000) // Bóng khuếch tán nhẹ cho Header/Nav Pill

// Đường viền cấu trúc 1dp (Chiselled Stone Borders)
val BorderSubtle = Color(0xFF2B353E)      // Viền mảnh 1dp chuẩn cho Card, Divider, NavBar
val BorderHairline = Color(0xFF263038)    // Viền siêu mảnh cho thẻ lồng nhau
val BorderMedium = Color(0xFF3B4752)      // Viền Input, thanh kéo Sheet, nút phụ
val BorderFocus  = Color(0xFFF97316)      // Campfire Amber: Viền khi focus

// Typography Tương Phản Cao (WCAG AAA trên nền đá tối)
val TextPrimary   = Color(0xFFE6EDF5)     // Pure Alabaster: Tiêu đề & số liệu chính
val TextSecondary = Color(0xFFAAB8C5)     // Limestone: Nội dung phụ, mô tả
val TextMuted     = Color(0xFF7E8E9E)     // Slate Dust: Nhãn phụ, timestamp, đơn vị đo
val TextSubtle    = Color(0xFF5C6B7A)     // Placeholder & icon thụ động

// ==========================================
// Điểm Nhấn Chiến Thuật (Expedition Accents)
// ==========================================
val ElectricOrange = Color(0xFFF97316)        // Campfire Amber (Primary CTA & Tuyến chính)
val ElectricOrangeHover = Color(0xFFFFB690)   // Warm Peach Highlight (Độ tương phản cao trên nền tối)
val ElectricOrangeSoft = Color(0xFF2E1B11)    // Nền cam đất đậm
val ElectricOrangeBorder = Color(0xFF9A3412)

val EmeraldGreen = Color(0xFF34D399)          // Karst Signal Green (GPS Lock / REC Active)
val EmeraldGreenSoft = Color(0xFF14533D)      // Karst Emerald Container
val EmeraldGreenBorder = Color(0xFF1E6B52)
val EmeraldGreenText = Color(0xFF96D3B7)      // Karst Mint (Chữ & đường biểu đồ trên nền tối)

val AmberWarning = Color(0xFFF59E0B)          // Hổ phách cảnh báo đèo tối 17:15 / Cây xăng
val AmberWarningSoft = Color(0xFF2D210B)
val AmberWarningBorder = Color(0xFF92400E)
val AmberWarningText = Color(0xFFFCD34D)

val RoseDestructive = Color(0xFFE11D48)       // Crimson SOS 2G / Cảnh báo nguy hiểm / Xóa
val RoseDestructiveSoft = Color(0xFF5C111B)
val RoseDestructiveBorder = Color(0xFF9F1239)
val RoseDestructiveText = Color(0xFFFFB4AB)

val SkyTelemetry = Color(0xFF7BD0FF)          // Glacier Sky (Độ cao Altimeter, sông, Telemetry)
val SkyTelemetrySoft = Color(0xFF0C2D3E)
val SkyTelemetryBorder = Color(0xFF00A6DF)

// ==========================================
// Tương thích ngược với các tên cũ
// ==========================================
val SunsetOrange = ElectricOrange
val SunsetOrangeLight = ElectricOrangeSoft
val SunsetOrangeDark = ElectricOrangeHover

val HighlandGreen = EmeraldGreen
val HighlandGreenLight = EmeraldGreenSoft

val AlertRed = RoseDestructive
val AlertRedLight = RoseDestructiveSoft

val FuelGold = AmberWarning
val FuelGoldLight = AmberWarningSoft

val AmberGlow = AmberWarning
val SlateBlue = TextSecondary
val MistBlue = TextMuted
val HaGiangSlate80 = SurfaceWhite
val HaGiangSlate60 = BorderSubtle
val HaGiangSlate20 = SurfaceMuted

// Zinc scale tokens
val Zinc950 = Color(0xFF09090B)
val Zinc900 = Color(0xFF18181B)
val Zinc800 = Color(0xFF27272A)
val Zinc700 = Color(0xFF3F3F46)
val Zinc600 = Color(0xFF52525B)
val Zinc500 = Color(0xFF71717A)
val Zinc400 = Color(0xFFA1A1AA)
val Zinc300 = Color(0xFFD4D4D8)
val Zinc200 = Color(0xFFE4E4E7)
val Zinc100 = Color(0xFFF4F4F5)
val Zinc50  = Color(0xFFFAFAFA)
