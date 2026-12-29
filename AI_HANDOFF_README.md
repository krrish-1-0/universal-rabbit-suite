# Universal Rabbit Suite — Master AI Handoff & Engineering README

> **Purpose:** This document is the single source of truth for any AI assistant or developer resuming work on **Universal Rabbit Suite**. Read this file first to understand the exact architecture, visual design system, every fix already applied, strict "do not break" invariants, build/release commands, and the remaining backlog.

---

## 1. Current Project State (Verified)

| Field | Value |
| :--- | :--- |
| **App Name / Package** | Universal Rabbit Suite (`com.universalbrowser.app`, debug: `com.universalbrowser.app.debug`) |
| **Local Project Path** | `C:\Users\kapta\Downloads\Archives\UniversalRabbitSuite-v7\UniversalRabbitSuite` |
| **GitHub Repository** | `krrish-1-0/universal-rabbit-suite` (branch: `main`) |
| **Current Version** | **`v9.2.1`** (`versionCode = 17`) |
| **Latest Commit (`HEAD`)** | `fe2ef94` — synced with `origin/main` |
| **Latest GitHub Release** | **`v9.2.1` (Latest)** — `UniversalRabbitSuite-v9.2.1-arm64-v8a-debug.apk` (~203 MB) |
| **Unit Tests** | **9/9 passing** (`AppUpdaterAndSecurityTest`: 6/6, `CapabilityRegistryTest`: 3/3) |
| **Build Status** | `gradle testDebugUnitTest assembleDebug` — **`BUILD SUCCESSFUL`** |

### Recent Commit History (`main`)
- `fe2ef94` — `chore: update version.json to v9.2.1 (build 17)`
- `0d28d92` — `v9.2.1: replace launcher icon with Browser 05 matte obsidian & 3D gold compass`
- `6361374` — `chore: update version.json to v9.2.0 (build 16)`
- `fb59c11` — `v9.2.0: direct in-app background auto-download & 1-tap forced auto-install`
- `c790c6c` — `v9.2.0: Rabbit Volt Obsidian UI/UX overhaul, ABI splits (202.7 MB), and Round 2 audit fixes`
- `a2c2204` — `chore: update version.json to v9.1.0 (build 15)`

---

## 2. Tech Stack & Local Build Environment

- **OS / Shell:** Windows (PowerShell)
- **JDK:** OpenJDK 17 (`Temurin-17.0.21.1+2`)
- **Gradle:** `9.9.4` (installed at `C:\Users\kapta\AppData\Local\Gradle\gradle-9.9.4\bin` on PATH; invoke via `gradle`, there is no `gradlew.bat`)
- **Android SDK:** `C:\Users\kapta\AppData\Local\Android\Sdk` (`compileSdk = 37` minor 2, `targetSdk = 36`, `minSdk = 26`)
- **UI Framework:** Kotlin + Jetpack Compose (`1.9.0`) + Material 3 (`1.3.2`) + Glance Widgets (`1.2.0`)
- **Browser Engine:** Mozilla **GeckoView** (`162.0.20261218144139`) with bundled WebExtensions:
  - `app/src/main/assets/extensions/universal_shield/` (tracker/ad blocking & Shorts blocker)
  - `app/src/main/assets/extensions/rabbit_proxy/` (HTTP/HTTPS/SOCKS4/SOCKS5 proxy routing + failover)
- **Media & Downloads:** AndroidX Media3 (`1.11.2`), libVLC (`4.0.0-eap29`), Ketch (`2.0.6`), `youtubedl-android` + FFmpeg (`0.18.1`)
- **VPN:** WireGuard Android Tunnel (`1.0.20260102`)
- **Packaging (`app/build.gradle.kts`):**
  - Uses `splits { abi { isEnable = true; reset(); include("arm64-v8a", "armeabi-v7a"); isUniversalApk = false } }`.
  - Produces `app-arm64-v8a-debug.apk` (~203 MB) and `app-armeabi-v7a-debug.apk` (~190 MB) — **67% smaller** than the earlier 619 MB 4-ABI universal APK.
  - **CRITICAL RULE:** Never re-add `ndk { abiFilters += ... }` inside `defaultConfig` while `splits.abi` is enabled; Gradle will fail with a conflicting configuration error.

---

## 3. Codebase Map (Key Files & Responsibilities)

```text
app/src/main/
├── AndroidManifest.xml                   # Permissions, MainActivity (singleTask, PiP, adjustResize), MediaPlaybackService, FileProvider, Widgets
├── assets/extensions/
│   ├── universal_shield/                 # GeckoView WebExtension: ad/tracker blocking, Shorts blocker, blocked host reporting
│   └── rabbit_proxy/                     # GeckoView WebExtension: per-domain / global proxy routing & failover
├── res/
│   ├── drawable/
│   │   ├── ic_launcher_background.xml    # Browser 05 matte obsidian charcoal + subtle warm gold radial sheen
│   │   ├── ic_launcher_foreground.xml    # Browser 05 3D split-bevel metallic brushed-gold compass rose + NE-SW needle
│   │   └── ic_launcher_monochrome.xml    # Browser 05 monochrome compass silhouette for Android 13+ Material You themed icons
│   ├── mipmap-anydpi-v26/                # Adaptive launcher icon configs (ic_launcher.xml, ic_launcher_round.xml)
│   └── xml/file_paths.xml                # FileProvider paths (Download/updates/, external_files, cache)
└── java/com/universalbrowser/app/
    ├── UniversalBrowserApp.kt            # Application class: GeckoRuntime init (HTTPS_ONLY), background YoutubeDL/FFmpeg init + CountDownLatch
    ├── MainActivity.kt                   # Edge-to-edge, FLAG_SECURE in private mode, Light/Dark system bar contrast, Android 12+ auto-PiP
    ├── browser/
    │   └── BrowserViewModel.kt           # Central ViewModel: GeckoSession tab manager, history, bookmarks, downloads, VLC/MediaPlayer, VPN, profiles
    ├── core/
    │   ├── capability/CapabilityRegistry.kt
    │   ├── permissions/PermissionManager.kt
    │   ├── profile/ProfileSessionFactory.kt
    │   └── vpn/RabbitVpnManager.kt       # WireGuard GoBackend + direct/proxy connection probing (atomic StateFlow, cancellable)
    ├── data/
    │   ├── AppearanceStore.kt            # ThemeMode, AccentPreset (default: RABBIT_VOLT), WallpaperPreset, UrlBarStyle, feature toggles
    │   ├── ProxyConfig.kt                # AES-256-GCM Android Keystore encrypted proxy credentials + Gecko payload builder
    │   └── (Bookmark/History/Download/Playlist/Profile/SpeedDial/Stats/WebApp/ClonedApp stores)
    ├── media/
    │   ├── MediaPlaybackService.kt       # ForegroundService (mediaPlayback) for background audio + notification controls
    │   ├── MediaSessionBridge.kt         # Process-wide media callback bridge (must be nulled in BrowserViewModel.onCleared!)
    │   └── VlcMediaPlayerEngine.kt       # libVLC wrapper with @Volatile released guards & main-thread callback marshaling
    ├── ui/
    │   ├── theme/Theme.kt                # "Rabbit Volt — Flagship Obsidian Glass" Material 3 palette & typography
    │   ├── designsystem/RabbitComponents.kt # Shared Obsidian Glass cards, segmented controls, LEDs, equalizer, dialogs
    │   ├── shell/SuiteDestination.kt     # 4-destination floating pill dock (Browse, Library, Apps, Control)
    │   ├── BrowserScreen.kt              # Root Compose shell: GeckoView AndroidView, BackHandler, sheets, forced in-app updater dialog
    │   ├── RabbitHome.kt                 # Browse Home (Profile + Shield pills, Omni-Search, 2x2 Bento Grid, Private Isolation card)
    │   ├── apps/AppsRootScreen.kt        # App Spaces (Web Apps + Containers, Rabbit Volt "+ New Space" pill)
    │   ├── cloner/RabbitClonerScreen.kt  # Isolated container / cloned web app manager
    │   ├── library/LibraryRootScreen.kt  # Media Library wrapper (Music, Video, Downloads, Lists)
    │   ├── music/RabbitMusicScreen.kt    # Offline Music Studio
    │   ├── video/RabbitVideoScreen.kt    # Video Cinema (libVLC 4K, gestures, PiP, aspect ratio, screen lock)
    │   └── more/MoreRootScreen.kt        # Control Center (Universal Shield hero ring, Shields/HTTPS-Only bento, VPN, Settings)
    └── util/
        ├── AppUpdater.kt                 # Direct in-app HTTPS streaming updater, cached APK reuse, ZIP header check, ABI selection
        ├── MediaDownloadEngine.kt        # Thread-safe youtubedl-android/FFmpeg download engine
        └── UrlUtils.kt                   # Scheme blocking (javascript/file/data/content), localhost routing, home URL detection
```

---

## 4. Visual Design System & Branding Rules

### A. Palette ("Rabbit Volt — Flagship Obsidian Glass")
- **Default Theme:** `ThemeMode.DARK` + `AccentPreset.RABBIT_VOLT` (all 7 presets remain selectable in Theme Studio).
- **Dark Mode Tokens (`ui/theme/Theme.kt`):**
  - `background`: `#0C0E12` (AMOLED: `#000000`)
  - `surface`: `#14161B`
  - `surfaceVariant` / elevated: `#1D2028`
  - `outlineVariant`: `#262A34`
  - `primary` (`RabbitVolt`): **`#C8F526`** (14.9:1 WCAG AAA contrast on `#0C0E12`)
  - `onPrimary`: **`#111408`** (14.68:1 WCAG AAA contrast on `#C8F526` — **NEVER** put white text on `#C8F526`!)
  - `BravePurple` (Private Mode): `#936BFF` on `#161326` / `#CC19152B`
- **Light Mode Tokens:**
  - `primary` (Olive Volt): **`#4A6300`** (6.83:1 WCAG AA/AAA on white `#FFFFFF`)
  - `onPrimary`: `#FFFFFF`
  - `primaryContainer`: `#C8F526` at 35% alpha with `onPrimaryContainer = #111408`
- **Contrast Rule:** Always use `MaterialTheme.colorScheme.primary` and `MaterialTheme.colorScheme.onPrimary` on filled accent buttons/pills instead of hardcoded `CarrotEmberDeep` or `#140904`. Always supply explicit `contentColor` on translucent glass `Surface`s and transparent `Scaffold`s.

### B. App Launcher Icon ("Browser 05")
- Implemented as resolution-independent `108dp × 108dp` Android Adaptive VectorDrawables:
  - `ic_launcher_background.xml`: Matte obsidian charcoal (`#1E1F23` → `#0B0C0F`) with soft warm gold center sheen.
  - `ic_launcher_foreground.xml`: 3D split-bevel brushed-gold compass rose, outer beveled ring, 4 cardinal spikes, diagonal NE–SW needle, recessed obsidian center pivot.
  - `ic_launcher_monochrome.xml`: Matching compass silhouette for Android 13+ Material You themed icons.

---

## 5. Complete Changelog of Verified Fixes (v9.1.0 → v9.2.1)

### v9.1.0 (build 15) — Round 1 Audit & Hardening
1. **Cold-Start ANR Fix (`UniversalBrowserApp.kt`):** Offloaded `YoutubeDL.init()` and `FFmpeg.init()` to `Dispatchers.IO` with a `CountDownLatch` (`awaitMediaToolsReady()`).
2. **Startup Privacy Alignment (`UniversalBrowserApp.kt`):** Changed initial `GeckoRuntimeSettings` from `ALLOW_ALL` to `HTTPS_ONLY` to match the UI default.
3. **Android 12–15 FGS Crash Fix (`MediaPlaybackService.kt`):** Handled `null` intents cleanly, returned `START_NOT_STICKY`, and updated notification on all playback actions.
4. **VLC Thread Safety (`VlcMediaPlayerEngine.kt`):** Added `@Volatile released` guards and marshaled callbacks onto the main thread (`mainHandler.post`).
5. **Download Engine Safety (`MediaDownloadEngine.kt`):** Switched `runningIds` to `ConcurrentHashMap.newKeySet()`, awaited media tools init, and blocked non-`http`/`https` URLs.
6. **URL Security (`UrlUtils.kt`):** Added `isBlockedScheme()` to safely route `javascript:`, `file:`, `data:`, `content:` to search, and routed `localhost`/`127.0.0.1` to `http://`.

### v9.2.0 (build 16) — UI/UX Overhaul, Round 2 Audit & Direct In-App Auto-Updater
7. **ViewModel Memory Leak & Safe Teardown (`BrowserViewModel.kt`):** Nulled all 5 `MediaSessionBridge.onLocal*` callbacks in `onCleared()` and wrapped `localMediaPlayer?.release()`, `vlcEngineLazy.value.release()`, and session closing in `runCatching`.
8. **Complete Browsing Data Clearing (`BrowserViewModel.kt`):** Fixed `clearAllBrowsingData()` to close all open `GeckoSession`s *before* calling `StorageController.clearData(StorageController.ClearFlags.ALL)` (per official Mozilla GeckoView docs, open sessions re-accumulate cleared cookies/storage), clear `pendingBlockedHosts`, and open a clean Home tab.
9. **Back-Button & Android 15–16 Predictive Back Fix (`BrowserScreen.kt`):** Scoped `BackHandler(enabled = !inPipMode && hasInAppBackAction)` so pressing Back on Browse Home with no open sheet/history delegates cleanly to the OS instead of trapping the user in the app.
10. **GeckoView Detach Guard (`BrowserScreen.kt`):** Added `onRelease = { gv -> runCatching { gv.releaseSession() } }` to the `GeckoView` Compose `AndroidView` to prevent `IllegalStateException` on session reattachment.
11. **Light Mode System Bar Icons & Android 12+ Auto-PiP (`MainActivity.kt`):** Resolved `effectiveDarkTheme` from `themeMode`, `isSystemInDarkTheme()`, and `isPrivateMode` so status/nav bar icons are dark on Light Mode; added `setAutoEnterEnabled(isMediaPlaying)` on API 31+ and restricted manual `onUserLeaveHint()` PiP entry to API < 31.
12. **VPN Concurrency & Cancellation (`RabbitVpnManager.kt`):** Replaced non-atomic `_status.value = ...` with `_status.update { ... }`, synchronized `GoBackend` initialization (`@Volatile` + `synchronized(this)`), and added `isActive` cancellation checks in `probeFirstWorkingProxy()`.
13. **Direct In-App Background Auto-Updater (`AppUpdater.kt`, `BrowserScreen.kt`):**
    - Replaced external `DownloadManager` with direct in-app `HttpURLConnection` streaming, `.tmp` atomic staging, `PK\x03\x04` ZIP/APK header verification (`hasApkZipHeader()`), and per-hop HTTPS redirect validation against trusted GitHub hosts.
    - Added `getCachedValidApk()` so already-downloaded valid APKs launch the installer directly with **zero re-downloads** (only deleting stale APKs from *older* versions).
    - Background download starts **immediately** on forced update detection even before "Install unknown apps" permission is granted; once permission is granted and the user returns (`ON_RESUME`), the installer launches immediately from cache.
    - Added ABI-aware asset selection (`selectBestAbiAsset()` + `apk_urls` map support in `version.json`) and removed the external `"Open Download"` browser redirect from forced update dialogs.
14. **Rabbit Volt Obsidian UI (`AppearanceStore.kt`, `Theme.kt`, `SuiteDestination.kt`, `RabbitHome.kt`, `MoreRootScreen.kt`, `AppsRootScreen.kt`):** Added `RABBIT_VOLT` default accent, dynamic bottom nav pill, Browse Home Profile + Shield pills, Private Mode `Local session isolation active` card, Control Center Universal Shield hero ring, and App Spaces `+ New Space` Volt pill.
15. **APK Size Optimization (`app/build.gradle.kts`, `publish_release.ps1`):** Enabled `splits.abi` for `arm64-v8a` and `armeabi-v7a` (cutting APK size from 619 MB → 203 MB).

### v9.2.1 (build 17) — New Launcher Icon
16. **Browser 05 Launcher Icon (`ic_launcher_*.xml`):** Replaced the old orange rabbit launcher icon with the matte obsidian & 3D brushed-gold compass rose adaptive icon + Android 13+ monochrome icon, built, tested, and published to GitHub Release `v9.2.1`.

---

## 6. Critical "Do Not Break" Invariants

1. **Always close open `GeckoSession`s before `StorageController.clearData()`** — otherwise GeckoView re-persists cleared site data.
2. **Always keep `onRelease = { gv -> runCatching { gv.releaseSession() } }`** on `GeckoView` `AndroidView`.
3. **Never leak `BrowserViewModel` via `MediaSessionBridge`** — keep all 5 callback nullifications in `onCleared()`.
4. **Never make `BackHandler` unconditionally enabled** — it breaks Android 15–16 Predictive Back and traps users on Browse Home.
5. **Never mix `ndk.abiFilters` with `splits.abi`** in `app/build.gradle.kts`.
6. **Always write `version.json` as UTF-8 WITHOUT BOM** (already handled in `publish_release.ps1`, and `AppUpdater` also strips BOM defensively).
7. **Android Sideload Installer Limit:** Android OS requires a single user tap on the system **Install / Update** prompt for non-Play apps; everything prior to that tap (check, download, verify, cache, launch installer) is automated in-app.

---

## 7. Build, Test & Release Commands (Windows PowerShell)

Run from `C:\Users\kapta\Downloads\Archives\UniversalRabbitSuite-v7\UniversalRabbitSuite`:

```powershell
# 1. Run all unit tests and build split debug APKs
gradle testDebugUnitTest assembleDebug

# Output APKs:
#   app\build\outputs\apk\debug\app-arm64-v8a-debug.apk   (~203 MB)
#   app\build\outputs\apk\debug\app-armeabi-v7a-debug.apk (~190 MB)

# 2. Bump versionCode and versionName in app/build.gradle.kts (next: versionCode = 18, versionName = "9.2.2")

# 3. Commit and push source changes
git add -A
git commit -m "v9.2.2: <concise description>"
git push origin main

# 4. Publish GitHub Release + upload APK + update & push version.json (triggers forced in-app auto-update)
.\publish_release.ps1 -VersionName "9.2.2" -VersionCode 18 -Notes "<release notes>"
```

> **Tip:** Uploading the ~203 MB APK to GitHub Releases takes ~2–4 minutes. If `gh release create` ever stalls on a Draft release for >5 minutes, cancel it, run `gh release delete <tag> --repo krrish-1-0/universal-rabbit-suite --yes --cleanup-tag`, and retry.

---

## 8. Remaining Backlog & On-Device QA Checklist

### Next Recommended Improvements
1. **Remaining Reference Screen Polish (Screens 04, 05, 06, 09, 10):**
   - `RabbitMusicScreen.kt` (Screen 04): Volt Lime circular play/pause button & equalizer polish.
   - `RabbitVideoScreen.kt` (Screen 05): Horizontal "Resume Watching" strip & Direct Stream URL card polish.
   - Download Center (Screen 06): Dual-tone progress bar & Video-Merge / Audio Extraction tabs polish.
   - VPN Control Center (Screen 09): Glowing Verified orb + real-time traffic sparkline chart.
   - Theme Studio (Screen 10): Live Dark/Light mini phone preview thumbnails + circular accent swatches.
2. **Dual-ABI Publishing in `publish_release.ps1`:** Optionally upload both `app-arm64-v8a-debug.apk` and `app-armeabi-v7a-debug.apk` and emit the `apk_urls` map in `version.json` (`AppUpdater.kt` already supports `apk_urls`!).
3. **Instrumented Compose UI Tests:** Add on-device tests once an Android phone or emulator is connected via `adb`.

### On-Device QA Checklist (Android 8–16)
- [ ] Verify new **Browser 05** gold compass adaptive icon (and Android 13+ Material You monochrome icon).
- [ ] Verify **v9.2.0 → v9.2.1** forced in-app auto-update: background download starts automatically, zero re-download on permission return, installer launches directly.
- [ ] Verify **Back button** on Browse Home exits cleanly with Android 15–16 Predictive Back animation.
- [ ] Verify **Light Mode** status bar and navigation bar icons are dark and readable.
- [ ] Verify **Private Browsing**: `FLAG_SECURE` blocks screenshots, indigo `Local session isolation active` card displays, closing private tab clears session.
- [ ] Verify **Clear All Browsing Data** logs out active sites cleanly without re-accumulating cookies.
- [ ] Verify **Auto-PiP** on Android 12+ when leaving app during video playback.

---

## 9. Copy-Paste Prompt for Any Future AI Assistant

> Read `C:\Users\kapta\Downloads\Archives\UniversalRabbitSuite-v7\UniversalRabbitSuite\AI_HANDOFF_README.md` completely before making any edits. Follow all documented design tokens, "Do Not Break" invariants, and build/test commands, then continue with the next requested feature or fix.
