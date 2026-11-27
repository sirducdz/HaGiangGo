package com.reed.hagianggo.ui.theme

import androidx.compose.ui.graphics.Color

// ==========================================
// Karst Daylight Expedition Palette (Google Stitch Mẫu 5 Layout + Crisp High-Contrast Light Mode)
// Tươi sáng, sắc nét, độ tương phản cao ngoài trời vùng cao nguyên đá
// ==========================================

// Bề mặt & Nền (Crisp Alpine Daylight Surfaces)
val KarstLowest = Color(0xFFE8EEF5)       // Nền rãnh sâu nhạt / nền schematic
val AppBackground = Color(0xFFF2F5F9)     // Crisp Alpine Background: Làm nổi bật thẻ trắng Pure White
val KarstSheetLow = Color(0xFFF3F6FA)     // Nền tấm kéo trượt 3 nấc & BottomSheet
val SurfaceWhite = Color(0xFFFFFFFF)      // Pure White: Bề mặt Card, Bento Box, Pill
val SurfaceCard = SurfaceWhite
val SurfaceGlass = Color(0xF5FFFFFF)      // Kính mờ sáng 96% cho Header & Thanh Nav nổi
val SurfaceMuted = Color(0xFFE8EEF5)      // Khay Segmented Tab, Squircle, Box phụ
val SurfaceHover = Color(0xFFDCE5F0)      // Track thanh tiến độ, trạng thái nhấn, badge phụ
val SoftShadowColor = Color(0x1F0F172A)   // Bóng đổ mềm tự nhiên
val SoftAmbientShadow = Color(0x140F172A) // Bóng khuếch tán nhẹ cho Header/Nav Pill

// Đường viền cấu trúc 1dp (Crisp Hairline Borders)
val BorderSubtle = Color(0xFFD6E0EB)      // Viền mảnh 1dp chuẩn cho Card, Divider, NavBar
val BorderHairline = Color(0xFFE2E8F0)    // Viền siêu mảnh dịu mắt cho thẻ lồng nhau
val BorderMedium = Color(0xFFB8C6D6)      // Viền Input, thanh kéo Sheet, nút phụ
val BorderFocus  = Color(0xFFF97316)      // Campfire Amber: Viền khi focus

// Typography Tương Phản Cao (WCAG AAA trên nền sáng)
val TextPrimary   = Color(0xFF0B1320)     // Deep Slate Ink: Tiêu đề & số liệu chính sắc nét
val TextSecondary = Color(0xFF334155)     // Slate-700: Nội dung phụ, mô tả
val TextMuted     = Color(0xFF52637A)     // Slate Dust: Nhãn phụ, timestamp, đơn vị đo
val TextSubtle    = Color(0xFF7C8EA3)     // Placeholder & icon thụ động

// ==========================================
// Điểm Nhấn Chiến Thuật (Expedition Accents)
// ==========================================
val ElectricOrange = Color(0xFFF97316)        // Campfire Amber (Primary CTA & Tuyến chính)
val ElectricOrangeHover = Color(0xFFC2410C)   // Deep Terracotta Orange (Đậm nét trên nền sáng)
val ElectricOrangeSoft = Color(0xFFFFF4EC)    // Nền pastel cam ấm
val ElectricOrangeBorder = Color(0xFFFDBA74)

val EmeraldGreen = Color(0xFF059669)          // Karst Signal Green (GPS Lock / REC Active / Biểu đồ)
val EmeraldGreenSoft = Color(0xFFECFDF5)      // Nền pastel xanh ngọc
val EmeraldGreenBorder = Color(0xFF6EE7B7)
val EmeraldGreenText = Color(0xFF047857)      // Pine Green (Đậm rõ trên nền trắng)

val AmberWarning = Color(0xFFD97706)          // Hổ phách cảnh báo đèo tối 17:15 / Cây xăng
val AmberWarningSoft = Color(0xFFFFFBEB)
val AmberWarningBorder = Color(0xFFFCD34D)
val AmberWarningText = Color(0xFFB45309)

val RoseDestructive = Color(0xFFE11D48)       // Crimson SOS 2G / Cảnh báo nguy hiểm / Xóa
val RoseDestructiveSoft = Color(0xFFFFF1F2)
val RoseDestructiveBorder = Color(0xFFFDA4AF)
val RoseDestructiveText = Color(0xFFBE123C)

val SkyTelemetry = Color(0xFF0284C7)          // Glacier Sky (Độ cao Altimeter, sông, Telemetry)
val SkyTelemetrySoft = Color(0xFFF0F9FF)
val SkyTelemetryBorder = Color(0xFF7DD3FC)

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
