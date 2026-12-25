# Universal Rabbit Suite (v7.0.0)

Android browser, media, and productivity suite built with Jetpack Compose, GeckoView, libVLC, WireGuard, Ketch, and yt-dlp/FFmpeg.

## Download Latest APK

APKs are hosted for free on **GitHub Releases** (since the full multi-ABI APK is ~590 MB and exceeds GitHub's 100 MB git file limit):

- **[Latest Release](https://github.com/krrish-1-0/universal-rabbit-suite/releases/latest)**
- **Update Feed (`version.json`):** `https://raw.githubusercontent.com/krrish-1-0/universal-rabbit-suite/main/version.json`

## Built-in Auto-Update System

On app launch (and from **Menu → Check for Updates** or **More → About → Check for updates**), `AppUpdater.kt`:

1. Fetches `version.json` from this repository over HTTPS:
   ```json
   {
     "latest_version": 8,
     "version_name": "7.0.0",
     "apk_url": "https://github.com/krrish-1-0/universal-rabbit-suite/releases/download/v7.0.0/UniversalRabbitSuite-v7.0.0-debug.apk",
     "release_notes": "Bug fixes and improvements."
   }
   ```
2. Compares `latest_version` against the installed app's `versionCode` (falls back to GitHub Releases API if `version.json` is unreachable).
3. If `latest_version` is higher, displays an **Update Available** dialog with **Update Now** and **Later**.
4. Downloads the APK via Android's `DownloadManager`, verifies the download completed, and opens Android's package installer (`Intent.ACTION_VIEW` with `application/vnd.android.package-archive` and `FileProvider`).

`REQUEST_INSTALL_PACKAGES` is declared in `AndroidManifest.xml`, and the app prompts the user to allow "Install unknown apps" the first time they update.

## Publishing a New Update (Whenever You Fix a Bug)

1. Bump `versionCode` (must be higher than previous `latest_version`) and `versionName` in `app/build.gradle.kts`.
2. Build the APK:
   ```powershell
   .\build_apk.bat
   ```
   (or `gradle assembleDebug` on PATH).
3. Run the release helper script to upload the APK to GitHub Releases, update `version.json`, and push:
   ```powershell
   .\publish_release.ps1 -VersionCode 9 -VersionName "7.0.1" -Notes "Fixed X and Y"
   ```

Installed copies of the app will automatically show **Update Available** the next time they open.
