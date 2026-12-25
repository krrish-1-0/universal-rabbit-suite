# Universal Rabbit Suite — Source Code Recovery Notes

Recovered from `Universal Rabbit Suite (1).apk` (`com.universalbrowser.app.debug`, `versionCode=7`, `versionName=6.1.0-debug`, `minSdk=26`, `targetSdk=36`, `compileSdk=36`, AGP `8.9.1`, Kotlin `2.3.0`).

## Project Layout

- **`app/`** — Main Android application module (`:app`) with reconstructed Kotlin source files (`app/src/main/java/com/universalbrowser/app/...`), recovered `AndroidManifest.xml`, XML resources (`res/`), and exact WebExtension assets (`assets/extensions/`).
- **`embedded_app/`** — Embedded notes module (`:embedded_app`) with `EmbeddedAppEntry.kt`.
- **`decompiled/`** — **All 143 unmodified `jadx` v1.5.7 decompiled `.java` files** verbatim from the 13 app DEX files (`classes2.dex`, `classes4.dex`–`classes15.dex`). Treat this folder as the ground-truth archive if you need to inspect any exact bytecode-level detail.

## Recovery Fidelity

### Recovered Byte-for-Byte / Verbatim
- All 5 WebExtension files under `app/src/main/assets/extensions/`:
  - `rabbit_proxy/manifest.json`, `rabbit_proxy/background.js`
  - `universal_shield/manifest.json`, `universal_shield/background.js`, `universal_shield/content.js`
- `app/src/main/AndroidManifest.xml` (app-declared permissions, features, queries, `MainActivity`, `MediaPlaybackService`, and both Glance widget receivers; third-party engine services/providers merge from their AAR manifests)
- `app/src/main/res/` XML drawables (`ic_launcher_foreground.xml`, `ic_rabbit_mascot.xml` with recovered gradients), adaptive mipmaps, colors (`#FF14213D`), strings, themes, and widget metadata XMLs
- All 143 decompiled `.java` reference files under `decompiled/com/universalbrowser/`

### Reconstructed Clean Kotlin Source Files
- **Core / Data / Media / Utils / ViewModel / Widgets:** Faithfully reconstructed from the decompiled Java sources, including:
  - `UniversalBrowserApp.kt`, `MainActivity.kt`, `EmbeddedAppEntry.kt`
  - `core/vpn/RabbitVpnManager.kt` (RFC 1928 SOCKS5 & HTTP CONNECT handshake cleaned up from a `jadx` type-inference warning), `core/icons/RealSiteIcon.kt`, `core/permissions/PermissionManager.kt`, `core/profile/ProfileSessionFactory.kt`, `core/telemetry/RealTelemetryStore.kt`
  - `cloner/CloneEngine.kt`
  - `data/*` (all 14 stores/models/parsers/scanners/proxy fetcher)
  - `media/*` (`MediaPlaybackService.kt`, `MediaSessionBridge.kt`, `VlcMediaPlayerEngine.kt`)
  - `util/*` (`AppUpdater.kt`, `DownloadHelper.kt`, `KetchDownloadBridge.kt`, `MediaDownloadEngine.kt`, `RabbitStorage.kt`, `ShareHelper.kt`, `ShortcutHelper.kt`, `UrlUtils.kt`, `WebAppManifestExtractor.kt`, `YouTubeStreamExtractor.kt`)
  - `widget/RabbitQuickWidget.kt` (both `RabbitQuickWidget` and `RabbitAppsVpnWidget`)
  - `browser/BrowserViewModel.kt` (all 77 fields of `BrowserUiState`, `ActiveWorkspace`, `SuiteApp`, `PendingDialog`, `TabUiSummary`, `CloneTabSummary`, GeckoView delegates, tab/profile/clone isolation, VPN/proxy/WireGuard, downloads, smart playlists, local audio, and VLC controls)
- **Compose UI Screens (Simplified/Clean Reconstructions):**
  - `ui/theme/Theme.kt`
  - `ui/tour/FeatureTourOverlay.kt` (exact 5-step tour copy recovered verbatim)
  - `ui/RabbitHome.kt` (exact 7 speed-dial items, omnibox, privacy stats, quick actions)
  - `ui/cloner/RabbitClonerScreen.kt` (clean functional reconstruction of the 3,311-line decompiled file)
  - `ui/video/RabbitVideoScreen.kt` (clean functional reconstruction of the 4,006-line decompiled file; omits some advanced gesture/HUD animations that remain inspectable in `decompiled/.../RabbitVideoScreenKt.java`)
  - `ui/music/RabbitMusicScreen.kt` (clean functional reconstruction of the 4,881-line decompiled file; UI equalizer slider is local state — original hardware `Equalizer` binding remains inspectable in `decompiled/.../RabbitMusicScreenKt.java`)
  - `ui/BrowserScreen.kt` (clean functional reconstruction covering all 24 composables/sheets/dialogs from the **82,144-line / 7.39 MB** decompiled `BrowserScreenKt.java`; for any exact pixel/styling detail or minor sub-dialog like custom platform creation or profile creation/deletion forms, refer to `decompiled/com/universalbrowser/app/ui/BrowserScreenKt.java`)

## Known Manual Items Before Building

1. **Pin `+` Dependency Versions in `app/build.gradle.kts`:**
   These native/engine libraries did not expose exact version metadata in the APK's `META-INF/*.version` files or local Gradle cache, so they are marked with `+`:
   - `org.mozilla.geckoview:geckoview`
   - `org.videolan.android:libvlc-all`
   - `com.wireguard.android:tunnel`
   - `com.github.khushpanchal:Ketch`
   - `io.github.junkfood02.youtubedl-android:library` and `ffmpeg`
2. **FileProvider for `AppUpdater.kt`:**
   `AppUpdater.kt` calls `FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)`, while the original APK's merged `AndroidManifest.xml` does **not** declare a matching `<provider>` element. Add a `androidx.core.content.FileProvider` entry and `res/xml/file_paths.xml` if you want in-app APK installation to succeed.
3. **Gradle Wrapper / Build Verification:**
   This machine had no `gradle` CLI on `PATH`, no cached Gradle wrapper distributions, and unpinned `+` dependencies, so a live Gradle compile/assemble was **not** run in this session. Open the folder in Android Studio with:
   - **JDK 17:** `C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot`
   - **Android SDK:** already set in `local.properties` (`C:\Users\kapta\AppData\Local\Android\Sdk`)
4. **Original APK Signing:**
   The original APK was a debug build (`6.1.0-debug`). Rebuilding will produce a new debug keystore signature.

## Exact Verified Dependency Versions Found in APK / Cache

- `androidx.activity`: `1.10.1`
- `androidx.appcompat`: `1.6.1`
- `androidx.compose.*`: `1.9.0`
- `androidx.compose.material`: `1.8.0`
- `androidx.compose.material:material-icons-*`: `1.7.8`
- `androidx.compose.material3`: `1.3.2`
- `androidx.core`: `1.18.0`
- `androidx.datastore`: `1.0.0`
- `androidx.glance`: `1.2.0`
- `androidx.lifecycle`: `2.10.0`
- `androidx.media`: `1.7.0`
- `androidx.room`: `2.6.1`
- `androidx.work`: `2.9.1`
- `kotlinx-coroutines`: `1.9.0`
- `coil-compose`: `2.7.0`
- `okhttp`: `4.12.0`
- `media3`: `1.11.2`
