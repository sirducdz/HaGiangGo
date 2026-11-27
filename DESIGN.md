# Design System: Karst Daylight Expedition (Hà Giang Go)

Crisp, high-contrast outdoor alpine expedition UI & topographic cockpit design system pairing **Mẫu 5 (`Chuyến đi - Bản đồ Địa hình & HUD`)** layout with **Daylight Clean Light Mode** readability and bundled **`Plus Jakarta Sans`** typography.

## 1. Visual Theme & Atmosphere

Bright, sun-readable alpine instrumentation inspired by AllTrails, Flighty, and high-visibility mountain GPS units. Crisp `#FFFFFF` Bento cards sit over cool `#F2F5F9` / `#F3F6FA` karst limestone surfaces with `1dp` structural hairlines (`#D6E0EB`) so every telemetry metric (speed, altimeter, slope, fuel range, sunset cutoff, and SOS 2G) reads effortlessly in direct mountain sunlight.

## 2. Color Palette & Roles

### Primary Foundation
- **Alpine Ground (`#F2F5F9`)**: Cool daylight canvas background framing crisp white cards.
- **Karst Sheet (`#F3F6FA`)**: 3-detent sliding cockpit bottom sheet base.
- **Pure White Card (`#FFFFFF`)**: Primary Bento cards, map marker pills, and active segmented capsules (`#F5FFFFFF` frosted glass for floating header & bottom nav bar).
- **Muted Slate (`#E8EEF5` / `#DCE5F0`)**: Segmented tab trays, icon squircles, and progress tracks.
- **Hairline Border (`#D6E0EB` / `#B8C6D6`)**: `1dp` crisp structural borders replacing heavy dark shadows.

### Accent & Interactive
- **Campfire Amber (`#F97316`) & Terracotta (`#C2410C`)**: Primary CTA buttons, active navigation highlights, Hà Giang Loop route highlight, and speedometer gauge fill.
- **Karst Signal Green (`#059669`) & Pine Ink (`#047857`)**: Live GPS lock beacon, `REC` active badge, slope telemetry, and elevation sparkline curve on `#ECFDF5` soft containers.
- **Glacier Sky (`#0284C7`)**: Altimeter readouts, rivers, and live location radar on `#F0F9FF` soft containers.

### Typography & Text Hierarchy
- **Deep Slate Ink (`#0B1320`)**: Primary titles, place names, and large speedometer figures (`16.8:1` contrast on white).
- **Slate Body (`#334155`)**: Secondary descriptions, subtitles, and units.
- **Slate Dust (`#52637A`)**: Supporting captions, muted timestamps, and coordinate metadata.

### Functional States
- **SOS Crimson (`#E11D48`) on `#FFF1F2` / solid `#E11D48` white-text map beacon**: `SOS 2G` emergency trigger and critical fuel warnings.
- **Mist Amber (`#D97706`) on `#FFFBEB` with `#B45309` text**: Sunset fog cutoff (`17:15`) and refueling reminders.

## 3. Typography Rules

- **Plus Jakarta Sans (`400`, `500`, `600`, `700`, `800`)**: Unified geometric sans-serif bundled offline in `res/font/` with crisp Vietnamese diacritics on handlebar mounts.
- **Tabular Numerals (`fontFeatureSettings = "tnum"`)**: Enforced on all live readouts (`MetricHugeMobileStyle` at `38sp/40sp` ExtraBold for speed & fuel, `20sp`–`24sp` headlines, `13sp`–`15sp` body, and `10sp`–`12sp` uppercase tracking labels).

## 4. Component Stylings

- **Buttons**: `12dp` rounded rectangles (`rounded-xl`), `42dp`–`52dp` rider touch height. Primary CTA in `#F97316` with `#FFFFFF` bold text; secondary instrument action in `#FFFFFF` with `1dp` `#D6E0EB` border.
- **Cards & Bottom Sheets**: `#FFFFFF` Bento cards (`14dp`–`16dp` radius) inside `#F3F6FA` 3-detent sheets (`24dp` top radius) with `1dp` `#D6E0EB` structural borders.
- **Floating Map Pills & Marker Pins**: Frosted daylight glass (`#F5FFFFFF`) pills with `1dp` `#D6E0EB` borders; crisp white map marker pills (`#FFFFFF` fill, `#0B1320` text, colored category dot & border).

## 5. Layout Principles

- **Spatial Map + Cockpit Stage**: Full-bleed daylight topographic `RealMapView` behind `FlightyFloatingHeader`, floating Mist/Sunset Beacon pill, right-edge square `12dp` map controls + `SOS 2G` pill, 3-detent bottom cockpit sheet (`PEEK` / `HALF` / `EXPANDED`), and bottom floating 4-tab pill bar.
- **Ergonomic Grid**: `4dp` / `8dp` baseline spacing, `16dp` horizontal margins, `8dp`–`10dp` Bento grid gutters ensuring both primary cockpit buttons remain visible above the floating nav bar in `HALF` detent.

## 6. Stitch Generation Notes

- **Atmosphere keywords**: Karst Daylight Expedition, Crisp `#F2F5F9` Alpine Light Mode, `#FFFFFF` Bento cards with `1dp` `#D6E0EB` borders, Campfire Amber `#F97316`, Signal Green `#059669`, Glacier Sky `#0284C7`, Plus Jakarta Sans tabular telemetry.
- **Component prompts**: Full-bleed daylight topographic map with high-visibility orange route loop, frosted white floating status pills, compact 12-column telemetry Bento grid (`km/h`, altimeter `m`, slope `%`, fuel range `km`), green elevation sparkline, and visible 2-button cockpit control row above bottom pill navigation.
