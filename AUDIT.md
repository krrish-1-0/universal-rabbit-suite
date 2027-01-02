# Universal Rabbit Suite — Phase 1 Audit (`AUDIT.md`)

**App:** Universal Rabbit Suite (`com.universalbrowser.app`, debug suffix `.debug`)  
**Version Audited:** `v9.2.1` (`versionCode = 17`)  
**Framework & Platforms:** Android (Kotlin, Jetpack Compose `1.9.0`, Material 3 `1.3.2`, Glance `1.2.0`, Room `2.6.1`, DataStore, WorkManager, OkHttp, Coil, Media3 `1.11.2`, GeckoView `162.0`, LibVLC `4.0.0-eap29`, WireGuard tunnel, Ketch downloader, `youtubedl-android` + ffmpeg, `:embedded_app`), `minSdk = 26`, `targetSdk = 36`, `compileSdk = 37 (minor 2)`, ABI splits `arm64-v8a` / `armeabi-v7a`.  
**Git Remote:** `https://github.com/krrish-1-0/universal-rabbit-suite` (base commit `60fbc51`)

---

## 1. Complete Inventory (Zero Feature Loss)

- **Top-Level Shell & Navigation (`SuiteDestination.kt`, `BrowserScreen.kt`):**
  - 4-destination pill dock: `Browse`, `Library` (with active download badge), `Apps`, `Control` (`More`).
  - Workspaces: `Browser`, `RabbitHome`, `Standalone PWA`, `Music`, `Video`, `Library`, `Apps`, `Cloner`, `More`, `FeatureTourOverlay`.
- **Browser Core (`BrowserScreen.kt`, `MainActivity.kt`, `BrowserViewModel`):**
  - Multi-tab browsing (normal & private tabs with `FLAG_SECURE`), GeckoView + WebView support, Shield / ad & tracker blocking, Proxy / WireGuard tunnel toggle, standalone PWA mode with dynamic app theme color, Picture-in-Picture (`PictureInPictureParams`), fullscreen sensor-landscape video, custom wallpapers (`MIDNIGHT_OLED`, `NEBULA_GLOW`, etc.), home shortcuts & Glance widgets (`rabbit_widget_action`).
- **Media & Library (`LibraryRootScreen.kt`, `RabbitMusicScreen.kt`, `RabbitVideoScreen.kt`):**
  - Music player with vinyl hero & mini-player bar, Video player (Media3 / LibVLC), Ketch + `youtubedl-android` downloads, playlists.
- **Apps & Cloner (`AppsRootScreen.kt`, `RabbitClonerScreen.kt`):**
  - Installed Web Apps & Web Containers, app cloner workflows.
- **Auto-Update (`AppUpdater`, `version.json`, `publish_release.ps1`):**
  - Reads `version.json` from GitHub `main` with SHA-256 + byte-size verification per ABI (`arm64-v8a`), downloads APK from GitHub Releases, supports `force_update` flag.
- **Permissions, Saved Data, Payments:**
  - Existing permissions in `AndroidManifest.xml` preserved untouched (zero new permissions added).
  - Room DB, DataStore preferences, downloaded media, bookmarks, web apps, and tabs preserved untouched.
  - No paid SDKs or in-app billing.

---

## 2. Accessibility, Design & Quality Findings

1. **Zero TalkBack Semantic Roles & Headings (High Priority):**
   - Across all 12 Compose UI files, `semantics { heading() }` and explicit `Role.Button` / `Role.Tab` semantics are completely absent (`0` occurrences).
   - `SuiteBottomNavBar` tabs and `RabbitPressCard` lack `Role.Tab` / `Role.Button` and `selected` state announcements.
2. **10 Sub-48dp Interactive Touch Targets (High Priority — WCAG 2.2 / Material 3):**
   - `BrowserScreen.kt`: `onBack` (`38.dp`), `onForward` (`38.dp`), `onReloadOrStop` (`32.dp`), `onOpenShields` (`38.dp`), `onOpenMenu` (`38.dp`), and find/banner `onClose` (`28.dp`).
   - `RabbitHome.kt`: mini-player `onToggleMiniPlayPause` (`36.dp`) and `onMiniNextTrack` (`36.dp`).
   - `RabbitMusicScreen.kt`: `onPrevTrack` (`38.dp`) and `onNextTrack` (`38.dp`).
   - `SuiteDestination.kt`: bottom dock items lack explicit `heightIn(min = 48.dp)` floor.
3. **Light Mode Contrast & Hardcoded Color Leaks (Medium Priority):**
   - `RabbitComponents.kt`: `CapabilityStatus.EXPERIMENTAL` badge hardcodes dark surface `Color(0xFF2D1E10)` + light text `Color(0xFFFFBD73)` regardless of theme; primary CTA button hardcodes `contentColor = Color(0xFF140904)` instead of `MaterialTheme.colorScheme.onPrimary`, reducing contrast on Light Mode primary fills.
   - `RabbitComponents.kt`: `StatusLedDot` inactive dot uses `Color.White.copy(alpha = 0.20f)` which is invisible on Light Mode white surfaces.
4. **Live Emulator / Device QA:**
   - No Android emulator or ADB-connected physical device is installed on this Windows host; live screenshots, `< 2s` cold-start profiling, live TalkBack walkthrough, and in-place upgrade verification remain open for on-device QA.
