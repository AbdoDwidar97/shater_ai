# SHATER AI — Design Tokens

Source of truth: the **Shater AI** project in Claude Design (screens `Main`/`HomeDark`, `Record*`, `Details*`, `Chat*`, `Logo`, each with light, dark and Arabic variants). Re-verify against it if tokens differ.

**In code:** these tokens are implemented in `me.dwidar.shaterai.feature.ui_kit_feature.theme`. Never hard-code hex values in UI. Read colors from `MaterialTheme.colorScheme.*`, brand-only colors from `ShaterAITheme.extendedColors.*`, text styles from `MaterialTheme.typography.*`, and shapes from `MaterialTheme.shapes.*`.

---

## 1. Color Palette (light / dark)

| M3 role | Light | Dark | Used for |
|---|---|---|---|
| `background` | `#FBF8F5` | `#0F1626` | Screen backdrop |
| `onBackground` / `onSurface` | `#1A1F2B` | `#EEF1F7` | Primary text, icons |
| `surface` | `#FFFFFF` | `#18223A` | Meeting cards, bottom sheet, chat bubbles |
| `onSurfaceVariant` | `#5B6270` | `#A3AEC6` | Secondary text, summaries, "All meetings · 6" |
| `outline` / `outlineVariant` | `#E8DDD3` | `#2B3857` | 1dp card borders, dividers, sheet handle, slider track |
| `surfaceVariant` / `surfaceContainerHigh` | `#F6E7DC` | `#243152` | Chips (date, duration, speakers), tonal buttons, selected sheet row |
| `primary` | `#1F3864` | `#F28C4E` | "New meeting" extended FAB, send button, focus ring |
| `onPrimary` | `#FFFFFF` | `#2B1100` | Content on primary |
| `secondary` (brand orange) | `#C55A11` | `#F28C4E` | Record button, playback progress, bullet dots |
| `onSecondary` | `#FFFFFF` | `#2B1100` | Content on secondary |
| `secondaryContainer` | `#FBE3D2` | `#4A2410` | Meeting avatar circle |
| `onSecondaryContainer` | `#7A3207` | `#FFD9C0` | Mic icon in avatar |
| `tertiary` | `#A94A0C` | `#F6A06B` | Same as `metaText` |
| `errorContainer` | `#FAD9D6` | `#5C1A15` | "End and summarize" button |
| `onErrorContainer` | `#410E0B` | `#FFDAD6` | Content on errorContainer |
| `scrim` | `#80000000` | `#80000000` | Bottom sheet backdrop |

### Extended (`ShaterAITheme.extendedColors`)
| Token | Light | Dark | Used for |
|---|---|---|---|
| `brandShater` | `#C55A11` | `#F28C4E` | "SHATER" half of the logo |
| `brandAi` | `#1F3864` | `#9FB6E8` | "AI" half of the logo |
| `metaText` | `#A94A0C` | `#F6A06B` | Card metadata "Today · 42 min" |
| `fabShadow` | `rgba(31,56,100,.30)` | `rgba(0,0,0,.5)` | Primary FAB shadow |

---

## 2. Corner Radiuses (`MaterialTheme.shapes`)

* **extraSmall `6.dp`:** small indicators
* **small `10.dp`:** info chips (`12.dp` for the playback speed pill)
* **medium `16.dp`:** list rows, bottom sheet items
* **large `20.dp`:** meeting cards
* **extraLarge `28.dp`:** extended FAB (fully rounded, 56dp tall), bottom sheet top corners
* **Circles:** avatar 48dp (radius 24), icon buttons 48dp, record button 88dp, tonal buttons 44dp tall (radius 22)

---

## 3. Shadows & Elevations (`ShaterElevation`)

* **Cards and sheets:** flat (`0.dp`), separated by a `1.dp` `outline` border
* **Primary FAB:** shadow `0 6px 16px` in `extendedColors.fabShadow`

---

## 4. Typography Scale (`MaterialTheme.typography`)

UI font: **Manrope** (`ManropeFontFamily`, bundled in `res/font/manrope_*.ttf`, 400–800). Logo font: **Montserrat ExtraBold** (`ShaterBrandLogoTextStyle`). Arabic screens use **Cairo** 400–800 (`CairoFontFamily`, bundled as the variable font `res/font/cairo_variable.ttf`) with the same scale; `ShaterAITheme` switches to it automatically when the app locale is `ar`.

| Style | Size / Weight | Used for |
|---|---|---|
| `ShaterBrandLogoTextStyle` | Montserrat 23sp / 800, letter spacing 0.5sp | "SHATER AI" wordmark |
| `displayLarge` | 52sp / 800 | Recording timer |
| `headlineSmall` | 19sp / 700 | Screen titles |
| `titleLarge` | 18sp / 800 | Sheet and section titles ("Language") |
| `titleMedium` | 16sp / 700 | Card title, sheet rows |
| `titleSmall` | 14.5sp / 700 | Sub-section headings |
| `bodyLarge` | 16sp / 400, line height 1.5 | Transcript, chat |
| `bodyMedium` | 13.5sp / 400, line height 1.5 | Card summary (2-line clamp) |
| `bodySmall` | 13sp / 400, line height 1.5 | Secondary body |
| `labelLarge` | 15sp / 700 | FAB label, buttons |
| `labelMedium` | 13sp / 600 | "All meetings · 6" |
| `labelSmall` | 12sp / 600 | Card metadata "Today · 42 min" |

---

## 5. Spacing & Layout Metrics

* **Design frame:** 390 × 844
* **Top app bar:** height `64.dp`, padding start `20.dp` / end `8.dp`, 48dp icon buttons
* **Section label padding:** `8.dp 20.dp 10.dp`
* **List padding:** horizontal `16.dp`, bottom `110.dp` (clears the FAB); card gap `10.dp`
* **Meeting card:** padding `14.dp 16.dp`, gap between avatar and text `14.dp`, text line gap `3.dp`
* **Extended FAB:** height `56.dp`, padding start `18.dp` / end `22.dp`, icon gap `10.dp`, `20.dp` from end, `24.dp` from bottom
* **Bottom sheet:** padding `20.dp 16.dp 32.dp`, handle `36 × 4.dp`, rows min height `56.dp`
