# Building Universal Rabbit Suite v7.0.0 APK

## Option 1 — Android Studio (Recommended)
1. Extract `UniversalRabbitSuite-v7.zip`.
2. Open Android Studio and choose **File → Open**, then select the `UniversalRabbitSuite` folder.
3. Let Gradle sync finish (Android Studio will automatically download Gradle 8.11.1 via `gradle/wrapper/gradle-wrapper.properties`).
4. Click **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Your debug APK will be generated at:
   `app/build/outputs/apk/debug/app-debug.apk`

## Option 2 — Command Line (Windows / macOS / Linux)
Make sure **JDK 17** and **Android SDK (API 36)** are installed, and `local.properties` points to your Android SDK (`sdk.dir=...`).

```bash
# If Gradle is installed on PATH:
gradle assembleDebug
```

Or on Windows, double-click `build_apk.bat` (or run it in Command Prompt).

## Key v7.0.0 Changes Included
- **Version bumped** to `7.0.0` (`versionCode = 8`).
- **Compile blockers fixed**: resolved `loadInstalledPhoneApps` → `queryLaunchableApps` and `resolveWebUrlForPackage` → `resolveWebUrl` in `RabbitClonerScreen.kt`.
- **Capability Registry**: added `CapabilityRegistry.kt` as the single source of truth for feature statuses.
- **Quiet Burrow Theme v7**: warm paper/ink light & dark palettes plus selectable `System`, `Light`, `Dark`, and `AMOLED Black` modes and `Reset Appearance`.
- **Truthful Onboarding & Privacy**: replaced the 5-step overclaiming tour with a skippable 3-card v7 onboarding; removed unimplemented Fingerprint Protection and Split Screen toggles; removed fake toggle-based HTTPS upgrade increments; labeled beta/experimental/estimated features honestly.
- **Encrypted Proxy Credentials**: proxy username/password are now encrypted at rest with Android Keystore AES-256-GCM (with automatic legacy migration and Clear Credentials), and public proxies carry an explicit untrusted warning.
- **Contextual Media Permissions & Honest Media Controls**: removed surprise startup notification prompt; added runtime media permission rationale in Music & Video; removed fake equalizer/shuffle/repeat controls in Music; wired real libVLC aspect ratio scaling and full screen-lock in Video.
- **Editable Speed Dial & Quick Notes**: Home shortcuts are now editable (Add/Remove/Restore defaults) via `SpeedDialStore`; `EmbeddedAppEntry` is polished into **Quick Notes** with editing and Undo on delete.
- **Widget Intent Routing**: `MainActivity` now routes widget taps (`focus_search`, `new_private_tab`, `open_proxy`, `open_downloads`, `open_web_app`).
- **Minimized Manifest Permissions**: removed unused `QUERY_ALL_PACKAGES`, `REQUEST_INSTALL_PACKAGES`, `HIGH_SAMPLING_RATE_SENSORS`, `RECEIVE_BOOT_COMPLETED`, and `MODIFY_AUDIO_SETTINGS`.
