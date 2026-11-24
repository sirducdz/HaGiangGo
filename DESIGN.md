# Design System: Karst Expedition (Hà Giang Go)

Outdoor high-contrast expedition UI & topographic cockpit design system locked from Google Stitch Mẫu 5 (`Chuyến đi - Bản đồ Địa hình & HUD`).

## 1. Visual Theme & Atmosphere

High-contrast outdoor functionalism with ambient topographic depth inspired by the Đồng Văn Karst Plateau. Deep slate-stone surfaces preserve night/dusk vision and OLED battery life during full-day Hà Giang Loop rides while keeping telemetry (speed, elevation, gradient, fuel range, sunset cutoff, and SOS 2G alerts) legible in a single glance.

## 2. Color Palette & Roles

### Primary Foundation
- **Obsidian Ground (`#0D141A`)**: Base canvas and dark topographic map ground.
- **Deep Trench (`#080F15`)**: Recessed wells, map label halos, and deepest topographic basin tint.
- **Karst Sheet (`#151C22`)**: 3-detent sliding cockpit bottom sheet surface.
- **Karst Card (`#192026`)**: Primary Bento cards, map marker pills, and glassmorphic floating header/navigation base (`#EB192026`).
- **Basalt High (`#242B31`)**: Segmented tab trays, secondary controls, icon squircles, and elevated pills.
- **Chiselled Border (`#2B353E` / `#3B4752`)**: `1dp` structural hairline borders replacing heavy drop shadows.

### Accent & Interactive
- **Campfire Amber (`#F97316`)**: Primary action CTA, active navigation route highlights, main loop highlight, and speed gauge bar.
- **Warm Peach Highlight (`#FFB690`)**: High-contrast warm numerical emphasis (fuel range, highway shields).
- **Karst Emerald (`#14533D`) & Karst Mint (`#96D3B7`)**: Live GPS lock beacon, `REC` active status, safe terrain gradient, and topographic elevation profile curve.
- **Glacier Sky (`#7BD0FF`) & Deep River (`#00A6DF`)**: Altimeter readouts, Nho Quế river lines, live location radar, and weather telemetry.

### Typography & Text Hierarchy
- **Pure Alabaster (`#E6EDF5`)**: Primary titles, place names, and large speedometer figures.
- **Limestone (`#AAB8C5`)**: Secondary descriptions, subtitles, and units.
- **Slate Dust (`#7E8E9E`)**: Supporting captions, muted timestamps, and coordinate metadata.

### Functional States
- **SOS Crimson (`#E11D48`) on Deep Wine (`#5C111B`) with Coral Text (`#FFB4AB`)**: `SOS 2G` emergency action, critical fuel depletion, and hazard/gravel warnings.
- **Mist Amber (`#F59E0B`) on Dusk (`#2D210B`) with Gold Text (`#FCD34D`)**: Sunset fog cutoff warning (`17:15`) and refueling reminders.

## 3. Typography Rules

- **Plus Jakarta Sans (`400`, `500`, `600`, `700`, `800`)**: Unified geometric sans-serif bundled offline in `res/font/` with crisp Vietnamese diacritic rendering across vibration-prone mountain rides.
- **Tabular Numerals (`fontFeatureSettings = "tnum"`)**: Strictly enforced on all live readouts (`metric-huge-mobile` at `38sp/40sp` Bold/ExtraBold for speed & fuel, `20sp`–`24sp` headlines, `14sp` body, and `10sp`–`12sp` uppercase tracking labels).

## 4. Component Stylings

- **Buttons**: `12dp` rounded rectangles (`rounded-xl`), `44dp`–`52dp` rider-friendly touch height. Primary CTA in Campfire Amber `#F97316` with `#FFFFFF` bold text; secondary instrument action in Basalt `#242B31` with `1dp` `#2B353E` border.
- **Cards & Bottom Sheets**: `#192026` cards (`16dp` radius) inside `#151C22` 3-detent sheets (`24dp` top radius) with `1dp` `#2B353E` structural borders.
- **Floating Map Pills & Marker Pins**: Translucent Obsidian `#EB192026` pills with `1dp` `#2B353E` borders; dark-stone map marker badges (`#192026` fill, `#E6EDF5` label, semantic dot/border).

## 5. Layout Principles

- **Spatial Map + Cockpit Stage**: Full-bleed dark topographic `RealMapView` behind `FlightyFloatingHeader`, floating Mist/Sunset Beacon pill, right-edge square `12dp` map controls + `SOS 2G` pill, 3-detent bottom cockpit sheet (`PEEK` / `HALF` / `EXPANDED`), and bottom floating 4-tab pill bar.
- **Ergonomic Grid**: `4dp` / `8dp` baseline spacing, `16dp` horizontal margins, `10dp`–`12dp` Bento grid gutters.

## 6. Stitch Generation Notes

- **Atmosphere keywords**: Karst Expedition dark topographic HUD, Obsidian `#0D141A` canvas, Karst Slate `#192026` Bento cards, Campfire Amber `#F97316`, Karst Mint `#96D3B7`, Glacier Sky `#7BD0FF`, Plus Jakarta Sans tabular telemetry.
- **Component prompts**: Full-bleed dark topographic contour map with glowing route curves, frosted obsidian floating status pills, compact 12-column telemetry Bento grid (`km/h`, altimeter `m`, slope `%`, fuel range `km`), SVG mountain elevation sparkline, and 2-button cockpit control row.
