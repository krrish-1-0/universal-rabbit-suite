# Universal Rabbit Suite — Audit & Continuation Guide

**Last Updated:** 2026-12-29  
**Current Version:** `v9.2.0` (`versionCode = 16`)  
**Project Folder:** `C:\Users\kapta\Downloads\Archives\UniversalRabbitSuite-v7\UniversalRabbitSuite`  
**Git Branch:** `main`  
**Latest Verified Local Build:** `v9.2.0` (`app\build\outputs\apk\debug\app-arm64-v8a-debug.apk`) — **8/8 unit tests passed**, `BUILD SUCCESSFUL`

---

## 1. Completed So Far (Verified)

### v9.2.0 (build 16) — Rabbit Volt Obsidian UI/UX Upgrade, Direct In-App Updater, ABI Splits & Round 2 Deep Audit
All changes below were verified with `gradle testDebugUnitTest assembleDebug` (**9/9 unit tests passed**, 0 failures, 0 errors, `BUILD SUCCESSFUL`):
- **Direct In-App Updater with Zero Re-Downloads (`util/AppUpdater.kt`, `ui/BrowserScreen.kt`)**
  - Replaced external `DownloadManager` polling with direct in-app HTTPS streaming download using `HttpURLConnection`, per-hop redirect host validation against trusted GitHub domains, `.tmp` staging, and `PK\x03\x04` ZIP/APK magic header verification.
  - Added `getCachedValidApk()` check before downloading so if the matching APK is already downloaded and intact locally, it launches the installer directly with **zero re-download** (preserving the current APK across permission prompts/retries and deleting only older stale APKs).
  - Added ABI-aware APK selection (`selectBestAbiAsset()` and `apk_urls` map support in `version.json`) and removed the external `"Open Download"` redirect button from forced update dialogs so the entire update flow stays in-app.
- **APK Size Optimization (`app/build.gradle.kts`, `publish_release.ps1`)**
  - Replaced `ndk.abiFilters` with `splits { abi { isEnable = true; reset(); include("arm64-v8a", "armeabi-v7a"); isUniversalApk = false } }` — cut `app-arm64-v8a-debug.apk` from **619 MB → 202.7 MB** (67% smaller).
- **Rabbit Volt Obsidian Theme & WCAG-AA Contrast (`data/AppearanceStore.kt`, `ui/theme/Theme.kt`, `ui/shell/SuiteDestination.kt`, `ui/apps/AppsRootScreen.kt`)**
  - Added `AccentPreset.RABBIT_VOLT` (`#C8F526` Volt Lime on `#0C0E12`/`#14161B` Obsidian Dark with `#111408` `onPrimary`, and WCAG-AA `#4A6300` Olive Volt on Light surfaces) matching the 10-screen Rabbit reference design.
  - Replaced hardcoded `CarrotEmberDeep` / dark-brown text in `SuiteBottomNavBar` and `RabbitHome` with dynamic `MaterialTheme.colorScheme.primary` / `onPrimary`.
  - Upgraded the App Spaces button to a high-contrast Rabbit Volt **`+ New Space`** pill matching Screen 07.
- **Browse Home, Private Browsing & Universal Shield UI (`ui/RabbitHome.kt`, `ui/more/MoreRootScreen.kt`)**
  - Added the Reference Screen 01 active Profile pill + interactive Volt `Shield On/Off` pill strip on `RabbitHome`.
  - Added the Reference Screen 03 dedicated `Local session isolation active` indigo card + `Private Session` & `Screen Shield On` status pills in private mode.
  - Added the Reference Screen 08 Universal Shield radial ring card (`Protected / Shield Paused` + live tracker count) to `MoreRootScreen`.
- **Browser Core, Memory Leak & Privacy Fixes (`browser/BrowserViewModel.kt`, `ui/BrowserScreen.kt`)**
  - Nulled out all 5 `MediaSessionBridge.onLocal*` callbacks in `onCleared()` to eliminate the process-wide `BrowserViewModel` memory leak, and wrapped `localMediaPlayer?.release()` and `vlcEngineLazy.value.release()` in `runCatching`.
  - Fixed `clearAllBrowsingData()` to close all open `GeckoSession`s before calling `storageController.clearData(StorageController.ClearFlags.ALL)` (preventing open sessions from re-accumulating cleared cookies/storage per official GeckoView docs), clear `pendingBlockedHosts`, and open a clean Home tab.
  - Fixed `BackHandler` in `BrowserScreen.kt` so Back on Browse Home with no active overlays/history delegates cleanly to Android 15–16 Predictive Back instead of swallowing the system back gesture.
  - Added `onRelease = { gv -> runCatching { gv.releaseSession() } }` to the `GeckoView` Compose `AndroidView` to prevent `IllegalStateException` on session reattachment.
- **System Bar Contrast & Android 12–16 Auto-PiP (`MainActivity.kt`)**
  - Fixed invisible white status/nav bar icons in Light Mode by resolving `effectiveDarkTheme` from `themeMode`, `isSystemInDarkTheme()`, and `isPrivateMode`.
  - Added `setPictureInPictureParams` with `setAutoEnterEnabled(isMediaPlaying)` on API 31+ and restricted manual `onUserLeaveHint()` PiP entry to API < 31.
- **VPN State Atomicity & Cancellation (`core/vpn/RabbitVpnManager.kt`)**
  - Replaced non-atomic `_status.value = ...` updates with `_status.update { ... }`, guarded `GoBackend` initialization with `@Volatile` + `synchronized(this)`, and added `isActive` cancellation checks in `probeFirstWorkingProxy()`.
- **Unit Tests (`app/src/test/java/com/universalbrowser/app/AppUpdaterAndSecurityTest.kt`)**
  - Expanded to 5 tests covering semver comparison, trusted HTTPS update URLs, blocked URL schemes, `AccentPreset.RABBIT_VOLT` & `ThemeMode` defaults, and `ProxyConfig` normalization/domain parsing (8/8 total unit tests passing).

### v9.1.0 (build 15) — Autonomous Audit & Repair (Round 1)
All changes below were verified with `gradle testDebugUnitTest assembleDebug` (**6/6 unit tests passed**, 0 failures, `BUILD SUCCESSFUL`):
- **`app/src/main/java/com/universalbrowser/app/UniversalBrowserApp.kt`**
  - Offloaded `YoutubeDL.getInstance().init()` and `FFmpeg.getInstance().init()` off the main thread onto `Dispatchers.IO` with a `CountDownLatch` (`awaitMediaToolsReady()`) to eliminate cold-start ANR risk.
  - Changed initial `GeckoRuntimeSettings` from `ALLOW_ALL` to `HTTPS_ONLY` so startup behavior matches the `HTTPS-Only: ENFORCED` UI default.
- **`app/src/main/java/com/universalbrowser/app/media/MediaPlaybackService.kt`**
  - Fixed Android 12–15 `ForegroundServiceDidNotStartInTimeException` risk by handling `null` intents cleanly, returning `START_NOT_STICKY`, and calling `updatePlaybackNotification()` on all playback control actions (`ACTION_PLAY`, `ACTION_PAUSE`, `ACTION_PREV`, `ACTION_NEXT`).
- **`app/src/main/java/com/universalbrowser/app/media/VlcMediaPlayerEngine.kt`**
  - Added `@Volatile released` post-release guards across all player methods and marshaled `onPlaybackStateChanged` / `onError` callbacks onto the main thread (`mainHandler.post`).
- **`app/src/main/java/com/universalbrowser/app/util/MediaDownloadEngine.kt`**
  - Replaced non-thread-safe `LinkedHashSet` (`runningIds`) with `ConcurrentHashMap.newKeySet()`, added `awaitMediaToolsReady()`, and rejected non-`http`/`https` media URLs.
- **`app/src/main/java/com/universalbrowser/app/util/AppUpdater.kt`**
  - Added `isTrustedUpdateUrl()` enforcing strict `https://` and official GitHub hosts, added finishing/destroyed `Activity` guards, and added automatic cleanup of stale `.apk` files in `updates/`.
- **`app/src/main/java/com/universalbrowser/app/util/UrlUtils.kt`**
  - Added `isBlockedScheme()` to route dangerous schemes (`javascript:`, `file:`, `data:`, `content:`) safely to search, and routed `localhost` / `127.0.0.1` to `http://`.
- **UI Consistency (`BrowserScreen.kt`, `RabbitMusicScreen.kt`, `RabbitClonerScreen.kt`, `RabbitVideoScreen.kt`)**
  - Unified `ModalBottomSheet` Obsidian Glass styling and explicit `contentColor` on `BrowserScreen` and `RabbitMusicScreen`.
  - Added explicit `contentColor = MaterialTheme.colorScheme.onBackground` to transparent `Scaffold`s in `RabbitClonerScreen` and `RabbitVideoScreen`.

---

## 3. Additional Backlog Items to Audit & Improve

- **APK Size Optimization (`app/build.gradle.kts` & `publish_release.ps1`)**
  - Currently `app-debug.apk` bundles all 4 ABIs (`arm64-v8a`, `armeabi-v7a`, `x86`, `x86_64`) at ~619 MB. Consider ABI splits (e.g., dedicated `arm64-v8a` APK) and update `publish_release.ps1` accordingly so downloads and GitHub uploads are much faster.
- **Deeper `BrowserViewModel.kt` Audit**
  - Inspect `pendingBlockedHosts` thread safety, tab switching/closing edge cases, download history persistence, and exception handling across proxy/media/cloner flows.
- **Credential & Storage Audit**
  - Audit how proxy credentials and browser data stores handle persistence and clearing.
- **Instrumented UI Tests**
  - Add Compose UI tests covering Browse, Media Library, App Spaces, and Control Center once an Android emulator or device is connected.

---

## 4. Build, Test & Release Commands (Windows PowerShell)

Run from `C:\Users\kapta\Downloads\Archives\UniversalRabbitSuite-v7\UniversalRabbitSuite`:

```powershell
# 1. Run unit tests and build debug APK
gradle testDebugUnitTest assembleDebug

# 2. Bump versionCode and versionName in app/build.gradle.kts (next: versionCode = 16, versionName = "9.2.0")

# 3. Commit and push source changes
git add -A
git commit -m "v9.2.0: Round 2 audit & repair"
git push origin main

# 4. Publish GitHub Release + upload APK + update version.json
.\publish_release.ps1 -VersionName "9.2.0" -VersionCode 16 -Notes "Round 2 audit & repair notes here"
```

> **Note:** If a large APK upload via `publish_release.ps1` stalls on an untagged draft for >5 minutes, stop it, run `gh release delete <tag> --repo krrish-1-0/universal-rabbit-suite --yes --cleanup-tag`, and retry.
