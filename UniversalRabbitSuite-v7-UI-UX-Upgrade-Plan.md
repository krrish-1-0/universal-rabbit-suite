# Universal Rabbit Suite - v7 UI/UX Redesign & Upgrade Plan

| Field | Value |
|---|---|
| Status | Plan only. No application source files are changed by this document. |
| Target release | 7.0.0 |
| Audited baseline | Project versionName `6.1.0`, versionCode `7`; APK `com.universalbrowser.app.debug` |
| Audit date | 2026-12-25 |
| Platform | Android, minSdk 26, compileSdk/targetSdk 36; Kotlin 2.3.0; AGP 8.9.1 |
| Project root | `C:\Users\kapta\OneDrive\Desktop\0 ND 1\PROJECTS\UniversalRabbitSuite` |
| Evidence basis | Static source and resource review of the reconstructed project and `decompiled/` reference material. No device or build verification was possible. |
| Reference-plan note | `C:\Users\kapta\Downloads\FILES ND APK\NightSkyCameraStudio-v2-UI-UX-Upgrade-Plan.md` was not found in Downloads or in a OneDrive glob search. This document follows the agreed audit, truth-matrix, design-system, screen-spec, roadmap, QA and release-gate structure without inventing its contents. |

> **Guiding rule:** a surface may only promise what the shipped build can demonstrate. When a capability is incomplete, uncertain or unsafe, the UI must say so, hide it, or clearly mark it as experimental. "Trustworthy utility" is the v7 brand.

## Contents

1. Executive Summary
2. Evidence, Method and Limits
3. Current Product Audit
4. Findings and Severity
5. Truthfulness Matrix
6. v7 Principles and Voice
7. Design System v7
8. Information Architecture and Navigation
9. Screen and Flow Specifications
10. Supporting Architecture
11. Accessibility, Privacy, Security and Permissions
12. Performance Budgets
13. Delivery Roadmap
14. File-Level Work Map
15. QA and Release Gates
16. Risks, Assumptions and Open Decisions

---

## 1. Executive Summary

Universal Rabbit Suite has an unusually broad feature set for a mobile app: a Gecko-based browser, a local media hub, a VLC video player, web-app and web-container creation, profiles, a proxy/WireGuard backend, download tooling, widgets and a notes sample. The main problem is not a lack of features. It is that several features are presented as finished while their implementation is partial, unreachable or absent, and the interface is arranged around those isolated features rather than around the user's jobs.

The current build shows three symptoms:

1. **A truth gap.** The start-up tour promises fingerprint blocking, verified VPN nodes, a 5-band equalizer, gesture-controlled video, profiles and pinning favourite sites. Static review found no working implementation for several of those claims. Other controls change only local visual state. A privacy tool that overstates protection is worse than one that plainly marks a feature as experimental.
2. **A navigation and scale gap.** Fourteen browser sheets, suite-specific headers, a suite switcher, a VLC workspace, standalone web-app mode and an embedded notes screen share no consistent shell. Settings are scattered across menus, shields, appearance, network and library areas. `BrowserScreen.kt` (1,795 lines) and `BrowserViewModel.kt` (2,145 lines) concentrate most of the app's UI and state logic.
3. **A finish gap.** Real playback, scanning and download engines exist, but permissions, empty states, persistence, error handling and the controls users see do not line up. Examples include media permissions being declared but never requested, widget action extras having no consumer, and a cloner screen calling a method that does not exist in the source.

### v7 vision

**"One suite, four clear places, every status honest."**

v7 restructures the app into one top-level shell with four destinations:

- **Browse** - the browser, its tabs, page tools and privacy state.
- **Library** - music, video, playlists and downloads.
- **Apps** - web apps, lightweight web containers and (when genuinely available) profiles.
- **More** - network/proxy controls, notes, settings and about/update information.

It creates a three-layer experience: a stable shell, task-focused screens, and modal sheets only for short decisions. It replaces the feature-tour carousel with a truthful, optional welcome and contextual help. It makes every feature's status consistent through a single capability registry.

### v7 definition of success

| Outcome | Acceptance statement |
|---|---|
| Truth | Every value shown as a protection or saving is real, sourced or explicitly labelled "Estimated". Unimplemented controls do not appear enabled. |
| Clarity | A new user can reach search, a privacy control, a media file and settings without learning the old "suite" model. |
| Completeness | A control either works end-to-end, is disabled with a reason, or is hidden behind an explicitly labelled experimental flag. |
| Continuity | Switching between Browse, Library, Apps and More preserves the open page, tab set, scroll position and in-progress task. |
| Accessibility | All primary tasks are operable at 200% text scale, with TalkBack, and with reduced motion; touch targets are at least 48dp. |
| Safety | Network credentials are never stored in clear text; update installation and local-app listing have explicit consent and verification paths. |
| Quality | A clean, reproducible build passes unit, UI, screenshot, security and permission-denial checks before release. |

### Scope

In scope: information architecture, navigation, all user-visible surfaces, visual and interaction design, copy, onboarding, permission UX, capability-status architecture, security-relevant affordances, and the UI/state refactoring required to deliver them.

Not promised by this plan: a new browsing engine, native Android-app cloning, bypassing paywalls/DRM or website terms, a claim of complete tracker blocking, malware certification of free proxies, or simultaneous delivery of every backend-only feature.

---

## 2. Evidence, Method and Limits

### 2.1 What was reviewed

- Project configuration, `AndroidManifest.xml`, resources and Gradle settings.
- Kotlin UI and state: `BrowserScreen.kt`, `BrowserViewModel.kt`, `MainActivity.kt`, `RabbitHome.kt`, `FeatureTourOverlay.kt`, `Theme.kt`, `AppearanceStore.kt`.
- Feature areas: `RabbitVideoScreen.kt`, `RabbitClonerScreen.kt`, `RabbitMusicScreen.kt`, `RabbitQuickWidget.kt`, `MediaDownloadEngine.kt`, `YouTubeStreamExtractor.kt`, `RabbitStorage.kt`.
- Core behavior and security: `RabbitVpnManager.kt`, `ProxyConfig.kt`, `FreeProxyFetcher.kt`, `StatsStore.kt`, `RealTelemetryStore.kt`, `AppUpdater.kt`, `ShortcutHelper.kt`, `DownloadHelper.kt`, `KetchDownloadBridge.kt`, `MediaPlaybackService.kt`, `PermissionManager.kt`, `IsolatedWebCloneEngine` / `CloneEngine.kt`, `NativeVirtualAppEngine`.
- Extension sources and manifests, especially `universal_shield/background.js`, `universal_shield/content.js` and `rabbit_proxy`.
- `embedded_app` notes screen and `RECOVERY_NOTES.md` provenance notes.

Measured source sizes from the current tree include:

| File | Lines | Planning implication |
|---|---:|---|
| `BrowserViewModel.kt` | 2,145 | Split responsibility before large UI refactors. |
| `BrowserScreen.kt` | 1,795 | Extract shell, bars, pages and sheet components incrementally. |
| `RabbitVideoScreen.kt` | 630 | Player state and player chrome need their own contract. |
| `RabbitClonerScreen.kt` | 542 | Separate web apps from clones and remove unavailable native claims. |
| `RabbitVpnManager.kt` | 504 | Split WireGuard orchestration from proxy settings presentation. |
| `RabbitMusicScreen.kt` | 496 | Align visible controls with service and player state. |
| `RabbitHome.kt` | 461 | Replace fixed shortcuts with customizable data and real empty states. |
| `FeatureTourOverlay.kt` | 304 | Rewrite as truthful, optional onboarding. |
| `Theme.kt` | 177 | Evolve into a token system rather than a palette file only. |

### 2.2 Limits that shape every finding

- The app/project is a reconstruction. Some Kotlin is inferred from decompiled bytecode. A behavior visible in this tree is not proof that every shipped APK behaves identically; conversely, an unused reconstructed class is not proof that no older build used it.
- There is no `gradlew`/`gradlew.bat` in the project root and Gradle was not available on PATH during the audit. No compile, lint, unit test or device run was executed. Build status is therefore unverified.
- `RabbitClonerScreen.kt:100` calls `IsolatedWebCloneEngine.loadInstalledPhoneApps(context)`. No definition of that method exists in the app source; the available method is `queryLaunchableApps`. This is a static unresolved-symbol blocker in the reconstructed tree.
- The audit is static and source-first. Animation smoothness, focus order, process-death restoration, actual Gecko rendering, libVLC output and runtime permission behavior need a device test pass.

### 2.3 Severity scale

| Level | Meaning |
|---|---|
| Blocker | Prevents a trustworthy v7 build/release or creates a false safety/security promise. Resolve before beta. |
| High | Major feature promise is broken, unsafe, unreachable or likely to cause data loss or material user confusion. |
| Medium | Creates meaningful friction, inconsistency or missed accessibility; schedule in v7. |
| Low | Polish and consistency issue; can follow core delivery. |
| Unverified | Static evidence is insufficient. The plan requires a spike or device test before a final claim. |

---

## 3. Current Product Audit

### 3.1 Surface inventory

| Surface | Current entry | Current behavior | Primary UX concern |
|---|---|---|---|
| Browser workspace | Launch / Browse | Gecko page, home chrome, address bar, bottom controls, possible clone-tab strip | Dense, variable chrome; controls differ by page mode and workspace. |
| Home / speed dial | Browser at home URL | Fixed set of seven shortcuts in `RabbitHome.kt`; honours `showSpeedDial` | Cannot pin, reorder, edit or remove sites despite tour claim. Fixed layout. |
| Tab management | Tabs sheet | Lists tabs, opens/closes/creates | Discoverability and private-tab separation need a clearer contract. |
| Find in page | Browser overlay bar | Query field and navigation | Should be a docked transient mode with explicit close and result count. |
| 14 bottom sheets | `ActiveSheet` enum | Tabs, Shields, Proxy, History, Bookmarks, Search engine, Downloads, Sleep timer, Apps hub, Appearance, Playlist hub, Local music, Menu, Suite switcher | Too many unrelated tasks at one modal layer; inconsistent size and scan order; some tasks should be full screens. |
| Music | Suite switch / More? | Local scan, playback, timer, tabs, some state-only controls | Permission and service gaps; equalizer/shuffle/repeat/speed claims exceed verified behavior. |
| Video | Suite switch | Local/network playback through VLC, library, player controls | Aspect button only cycles labels; gestures absent; lock partial; PiP auto-state unverified. |
| Cloner / Apps hub | Suite switch / sheet | Web app shortcuts, web containers, profile flag, attempted installed-app query | Copy implies native cloning; unresolved method blocks build; profiles cannot be managed. |
| VLC workspace | Menu/suite or video flow | Separate workspace hosting VLC | Duplicates video route and creates ambiguous back/pip behavior. |
| Embedded Notes (`embedded_app`) | Apps hub / embedded route | Real local notes list with add/delete and open-in-browser | Ships developer placeholder text and is labelled "App B"; delete has no confirmation or undo. |
| Standalone PWA / standalone web app | Shortcut intent / open web app | Dedicated top bar and reduced browser bar | Legitimate focus mode, but intent handling and return path need to be explicit. |
| Home-screen widgets | Launcher | Two Glance widgets showing stats and app rows | Extras are set but never consumed; taps do not implement promised focus/private/new/open actions. |
| Notifications and services | System | Notification permission requested on startup; media download and playback services exist | Startup permission prompt lacks context; service state and visible controls are not unified. |

### 3.2 Structural observations

- **Master screen concentration.** Browser UI and many sheets live in one file, while screen state, download state, tab state, proxy state and appearance state live in one view model. This makes it hard to guarantee that every visible control is backed by real state.
- **No single settings home.** Search engine, appearance, proxy, privacy stats, controls, downloads and apps are split across multiple sheets. Users have to remember which door leads to which setting.
- **Suite switcher is treated as a menu, not navigation.** Music, Video, Cloner and Browser are peers inside the browser workspace. That creates nested shells and inconsistent bottom bars. The VLC workspace adds another frame.
- **First-run sequence is hostile to comprehension.** `MainActivity` requests notification permission around launch, while `BrowserScreen.kt:186` automatically opens a five-step tour from `rabbit_prefs` / `tour_v7_completed`. The user encounters a system prompt before context, then an overlay with claims that are not all true.
- **Appearance is only partly systemic.** `Theme.kt` defines colors and shapes, and `AppearanceStore.kt` persists presets, but many screens hard-code colors and layout values. `reduceMotion` is honoured mainly by lowering a background alpha in one place. The wallpaper background is mostly concealed by page and surface layers. "Floating" URL bar style differs mainly in shape/padding, not true scroll behavior.
- **Copy and presentation imitate finished features.** The tour describes "Brave-style" protection, a "5-band hardware equalizer", gesture-controlled VLC, verified proxy nodes and customizable profiles. These are not supported by the inspected implementation. This is the largest product risk in the app.

### 3.3 What already works and should be preserved

- GeckoView is a real browser engine; tabs, history, bookmarks, private mode, find-in-page, search-engine switching and reader-style injection have concrete code paths.
- The libVLC engine for local video is real and worth preserving behind a simpler player contract.
- yt-dlp and Android download helpers are real integrations for media extraction/download, not placeholders. Their UI needs honest states and legal/terms notice rather than replacement.
- Accent and wallpaper presets show an intent toward personalization. The data model can seed the v7 token system.
- The notes module, even though labelled as a sample, is a functional local list that can become a clean first-class utility after it stops presenting itself as developer scaffolding.
- `allowBackup="false"` is already set; retain privacy-preserving backup defaults unless a reviewed encrypted backup design is introduced.

---

## 4. Findings and Severity

| ID | Severity | Finding and evidence | User impact | v7 response |
|---|---|---|---|---|
| F-01 | Blocker | First-run tour makes false or overstated promises. `FeatureTourOverlay.kt:102-125` claims automatic fingerprint blocking, "verified proxy nodes", a 5-band hardware equalizer, gesture control, profiles and pinned favourites. | Users make privacy and purchase decisions based on nonexistent protection. | Replace tour with truthful, optional welcome; centralize statuses in a capability registry. |
| F-02 | High | Fingerprint protection is not implemented. `BrowserViewModel.toggleFingerprintProtection` stores a flag and pushes it to the extension, but the inspected extension only reads/stores `fingerprintProtection`; no spoofing or normalization exists. | Privacy toggle creates a false sense of anonymity. | Remove/hide the control and all claims until an independently tested implementation exists. |
| F-03 | High | Privacy statistics are synthetic and misleading. `StatsStore` computes estimated data saved as blocked count multiplied by a fixed number and time saved as blocked count divided by a constant. `BrowserViewModel.kt:980-988` increments HTTPS upgrades by one whenever HTTPS-only is enabled, not when an upgrade occurs. | Trust is damaged; users cannot distinguish measurements from decoration. | Rename to "Estimated"; do not count toggle events; remove unverifiable conversions or compute them explicitly. |
| F-04 | Blocker (media) | `READ_MEDIA_AUDIO`/`READ_MEDIA_VIDEO` are declared and a `PermissionManager` exists, but app entry points request only notifications. No runtime request for media is wired before local libraries scan. | Scans can be empty or permission-denied; "offline media built in" appears broken on modern Android. | Add contextual permission education plus system pickers as a fallback; test on API 26-36. |
| F-05 | Blocker | Cloner references nonexistent `loadInstalledPhoneApps` at `RabbitClonerScreen.kt:100` (available method is `queryLaunchableApps`). No reproducible Gradle wrapper is present. | Reconstructed app cannot be trusted to build; installed-app picker is not shippable. | Resolve the symbol or remove the feature; establish clean build and CI before UI release. |
| F-06 | High | Widget actions are disconnected. `RabbitQuickWidget.kt:46-48` emits `rabbit_widget_action` and `rabbit_widget_app_id`; `MainActivity` consumes only standalone-PWA extra and view intents. | Tapping a widget shortcut does not do what its label implies. | Define one intent router and route widget actions to the correct browser/tab/app flow; test cold and warm start. |
| F-07 | High | Split-screen is a toggle and label only. `BrowserViewModel.isSplitScreen` changes state, but no two-pane layout exists. | A visible toggle does nothing. | Hide the toggle; deliver split view only as a separately tested feature. |
| F-08 | High | Video player controls overpromise. `RabbitVideoScreen.kt:611-614` only cycles Fit/Fill/16:9 labels for the aspect button; no VLC scale assignment is made. Reconstructed UI lacks swipe brightness/volume controls; lock does not fully gate every overlay. Auto-PiP depends on `isMediaPlaying`, which local VLC playback does not clearly update. | Users cannot rely on playback controls or gestures described by the product; accidental exits possible. | Wire ratio/scale to VLC or hide it; implement full-screen lock; add gestures with accessible alternatives; bridge player state to PiP explicitly; qualify experimental features. |
| F-09 | High | Music presents controls without verified behavior. Equalizer offers one slider rather than five bands; speed and shuffle/repeat are not clearly wired; library tabs can display the same list; playlists may open URLs instead of queueing tracks; background playback is not connected consistently to the media service. | Buttons do not change audio; users mistrust the media hub. | Show only real controls; remove the equalizer claim; build a single player controller, queue model and service binding; gate unfinished items. |
| F-10 | High/Blocker (security) | "VPN" conflates proxy and WireGuard. Proxy settings use public HTTP/SOCKS lists (`FreeProxyFetcher`) that are not VPNs and are not audited. `ProxyConfig` stores username/password in SharedPreferences and exposes no credential fields in `ProxySheetContent`. | Users may believe traffic is encrypted/private when a free proxy can see metadata or content; credentials are at rest in clear text. | Rename to Proxy; separate WireGuard as BYO config; remove "verified" and free-node default claims; encrypt credentials at rest; expose risk and authentication controls. |
| F-11 | High | Profiles exist in stores/view model but have no management screen. Tour promises work/personal separation. | Users cannot create, switch, rename or delete promised profiles. | Build complete profile management and browser integration or hide profiles and claims until ready. |
| F-12 | High | Update path is incomplete. `AppUpdater.downloadAndInstall` exists but has no callers; update checking does not deliver install. No package/hash verification design is evident. | "Check for updates" appears to succeed but cannot update; insecure self-update risk. | Either complete a secure, signed update flow with consent and verification or remove self-update from v7. |
| F-13 | High | Broad permissions/policy footprint. Manifest declares `QUERY_ALL_PACKAGES`, `REQUEST_INSTALL_PACKAGES`, media permissions, sensors, boot and wake permissions, plus optional camera/location/mic features. No UI explains most of them. Notification permission is requested at startup. | Store-policy risk and loss of user trust; unnecessary permission prompts. | Remove unused permissions; use scoped queries and pickers; request each remaining permission contextually with a rationale. |
| F-14 | Medium | Embedded notes ships as developer scaffold: title "Embedded App Module (App B)" and instruction text telling the owner to replace it. Delete has no confirmation or undo. | Unfinished product impression. | Rename and polish as Quick Notes; add edit, undo/confirm, link detection and clear empty state. |
| F-15 | Medium | Forced on-launch tour blocks the browser first run; completion is stored as `tour_v7_completed`. | Users cannot start browsing immediately and face unverified claims before trying the app. | Make onboarding a short, skippable, truthful three-card introduction; move detailed help to an optional "How Rabbit works" route. |
| F-16 | High | No unified suite navigation. Fourteen bottom sheets and separate workspace frames produce nested bars and scattered settings. | Users lose orientation and cannot find settings; returning from media/apps is inconsistent. | Adopt the four-destination shell and route map in Section 8; keep sheets for bounded tasks only. |
| F-17 | Medium | Hard-coded home shortcuts cannot be edited, reordered or removed. Seven fixed items do not adapt to user intent. | Personalization claim is false; blank or irrelevant dials persist. | Replace with editable data-driven speed dial and real empty/recovery states. |
| F-18 | Medium | Several backend capabilities have no management UI: custom platforms, smart-playlist CRUD/export, auto-add, profile create/delete, and credential/domain proxy options. | Data model complexity is invisible or unreachable; hidden features can still surprise users. | Expose complete management surfaces, or remove dead UI/code paths from release behind flags. |
| F-19 | Medium | Widgets display simple data and launch the app but do not route actions; widget update period is 30 minutes, so live privacy counts are stale. | Confusing glanceable information, especially if labelled real-time. | Add "last updated" and "estimated" labels; treat widgets as launch surfaces and route actions correctly. |
| F-20 | Medium | Sizing and state coverage are fragile: many sheets use fixed-height containers, icon-heavy rows and persistent controls; no systematic empty/loading/offline/error/undo pattern is visible. | Clipping with large text, awkward small-screen behaviour, unexplained blank lists. | Adopt adaptive sheet rules, minimum touch targets, scrollable content, semantic type roles and a standard state kit. |
| F-21 | Unverified | PiP entry exists (`MainActivity.onUserLeaveHint`), but automatic trigger depends on media state, and foreground service/notification lifecycle for music versus browser media is not unified. | PiP/background playback may stop or fail silently on some devices. | Build an explicit playback-state contract; device-test API levels and OEM variations. |
| F-22 | Low/Unverified | Theme is only partly tokenized; reduced motion affects only limited visuals; many colors are hard-coded. "Floating" address style is not a true floating behaviour. | Inconsistent themes, poor contrast, misleading appearance labels. | Move to semantic tokens; make motion/contrast real; rename URL-bar styles to match actual behavior. |
| F-23 | Medium | Download/playlist flows lack complete lifecycle UX: import-then-bulk actions, destination and space visibility, failure explanations, cancel/pause semantics and copyright/terms notice. | Surprising downloads, storage clutter and failed tasks users cannot diagnose. | Build the Download Center and playlist import preview described in Section 9. |
| F-24 | Unverified | Blocked-request stats may receive both extension events and Gecko content-blocking events without verified deduplication; background extension and tracking-protection settings can overlap. | Counts can be inflated even before conversion to "data saved". | Deduplicate with request identity or count one authoritative source; document what "blocked" means. |
| F-25 | High | Cloner copy implies native app cloning and "permanently isolated" sessions. Actual engine maps packages to web URLs/Google fallback, and optional shared-profile login deliberately shares session state. Native engine is reflective/unavailable. | Users may expect app-level isolation or native cloned apps that are not delivered. | Rename "Clones" to "Web containers"; label shared-profile state explicitly; never call web shortcuts native apps. |
---

## 5. Truthfulness Matrix

Every user-facing capability should have exactly one status in a **Feature Status Registry** (`Stable`, `Beta`, `Experimental`, `Permission required`, `Unavailable`). The registry drives badges, onboarding copy, tour content, tests and release review. The table below is the proposed source of truth for v7 planning.

| Capability | What static evidence supports | Required user-facing status in v7 | Required action |
|---|---|---|---|
| Web browsing with GeckoView | Real engine, session and settings usage | **Stable** | Keep; test loading, search, back/forward and error pages. |
| Tabs, history, bookmarks, private tabs | Concrete store and UI paths | **Stable** after regression tests | Clarify private tab treatment in tab switcher and clear-data flow. |
| Search-engine switching | Backend list + UI | **Stable** | Make discoverable from URL field and Settings; validate custom engine handling. |
| Find in page | UI and browser calls | **Stable** | Restyle as transient docked mode with count. |
| Reader view | Extension injects reader CSS; site-dependent | **Beta** | Rename "Reader view (beta)"; explain it reformats pages and may not work on all sites. |
| Ad/tracker cleanup | Gecko tracking protection + small static `BLOCKED_HOSTS` list + cosmetic CSS | **Beta** | Remove "Brave-level" and full-blocking claims. Explain limited static rules. Never claim all ads/trackers. |
| Block Shorts | YouTube CSS injection through extension config | **Beta** | Label "Hide Shorts on YouTube (experimental)" unless broader testing proves wider support. |
| Background audio/video | Extension hooks + Gecko background-session hints | **Experimental** | Off by default or explicit opt-in; label site-dependent; test audio focus/notification. |
| HTTPS-only preference | Runtime `allowInsecureConnections` setting | **Beta** | Apply preference; never increment upgrade stats on toggle. Warn about HTTP compatibility. |
| Fingerprint protection | Flag stored/pushed; no implementation in extension | **Unavailable** | Hide control, tour claim and permission/copy. Reintroduce only with independent validation. |
| Estimated privacy statistics | Counter storage plus fixed-multiplier estimates | **Estimated only** | Prefix summary with "Est."; label method; remove invented time/data claims where not measurable. |
| Tracking count | Extension and Gecko events | **Stable count, unverified dedup** | Choose one authoritative source or deduplicate. Label "requests blocked". |
| HTTP/HTTPS/SOCKS proxy | Config, extension and free node fetcher | **Experimental (advanced)** | Rename Proxy; expose type/host/port/auth; warn that proxy is not a VPN; do not call public nodes verified. |
| WireGuard VPN | Manager and backend classes exist; no general UI flow proven | **Unavailable until wired** or **Beta (BYO config)** | Separate from proxy. If shipped, use a deliberate import/connect flow and status contract. |
| Public/free proxy recommendations | Fetcher pulls public lists | **Do not recommend by default** | Advanced import only, with explicit unverified-infrastructure warning and no credential reuse. |
| Media downloads | yt-dlp and download helpers | **Beta** | Keep; show format/destination, pause/retry/cancel, failure reason, and terms/copyright notice. |
| Playlist import and batch download | yt-dlp flat playlist import + worker | **Beta** | Add preview, selection, per-item status, storage estimate and legal notice. |
| Playlist rendering to media | Playlist tracks are URLs opened in browser in places | **Beta, clarify action** | Label action "Open link"; add a real queue only when playback queue is implemented. |
| Smart playlists and custom platforms | View-model/store CRUD exists; management UI not found | **Unavailable in UI** | Hide claims; ship management UI only with full test coverage. |
| Local music scanning/playback | Local permission declarations, MediaStore/player code | **Blocked until permissions/service verified** | Request permission on first Library/Music use; provide picker fallback; test OEM storage. Then **Beta**. |
| Equalizer | One UI slider; no 5-band implementation verified | **Unavailable** | Remove "5-band hardware equalizer" from all copy. Hide until implemented against real audio session. |
| Shuffle, repeat, speed (music) | Visual state only or unverified wiring | **Unavailable unless wired** | Hide/disable controls; add only after persistence and player tests. |
| Sleep timer | Timer state in music UI | **Beta** | Show remaining countdown, cancel, handle service teardown. |
| Favourite music tracks | Session-only state found | **Beta only if labelled temporary**, or hide | Persist favourite IDs if the UI promises favourites; otherwise use "Liked this session". |
| Local/network video via VLC | libVLC engine and player flow | **Beta** | Test local and network URLs; handle errors, buffer, audio track, subtitles and release. |
| Video aspect ratio | Cycles label only at `RabbitVideoScreen.kt:611-614` | **Unavailable** | Bind to VLC ratio/scale or hide. |
| Player lock | Partially hides controls | **Beta only when full-screen lock verified** | Lock all chrome and system gesture areas as permitted; show explicit unlock affordance. |
| Player swipe gestures | Not in reconstructed screen | **Unavailable** | Either implement brightness/volume/seek with alternatives or remove claims. |
| PiP | Manual/manifest code exists; auto connection unverified | **Beta (manual PiP)** | Surface manual PiP in player menu; test automatic only after state contract is proven. |
| Web app / shortcut creation | Stores URL/name and standalone launch | **Beta** | Call it "Web app shortcut" or "Open as app"; explicitly state it is not an installed native app. |
| Website web containers / account isolation | Gecko contexts and isolated engine mapping exist | **Beta** | Call them "Web containers"; say "separate cookies/storage for this website within Rabbit", not hardened OS sandbox. |
| Installed phone-app picker | Unresolved method call; package-to-web mapping fallback | **Build blocker** | Fix or remove. Any future feature must say "Find web versions of installed apps", not clone apps. |
| Profiles | Stores/view model exist; no management UI | **Unavailable in UI** | Either ship full create/switch/delete/clear UI or hide profiles and claims. |
| Split screen | Boolean visual state only | **Unavailable** | Remove toggle. |
| Editable speed dial / pinned favourites | Fixed list; no edit UI | **Unavailable** | Implement editable pinned dials or stop claiming pinning. |
| Quick Notes | Functional local notes list in `embedded_app` | **Beta after de-scaffolding** | Rename, remove developer copy, add edit/undo, then expose under More. |
| Widgets: glance content | Glance widgets show stats/apps | **Beta** | Label estimates with age; make visual hierarchy compact. |
| Widget actions | Extras emitted but no handler | **Unavailable** | Implement intent router before retaining action labels. |
| Auto update / install | Helper exists but no callers; install proof absent | **Unavailable** | Remove update UI until secure signed updater exists or mark "Check releases" as link-only. |

---

## 6. v7 Principles and Voice

### 6.1 Product principles

1. **Honest first, impressive second.** Status chips and plain language are part of the product, not an apology. A disabled control with an explanation is better than a switch that changes nothing.
2. **One suite, one place for each job.** Browse is for web pages. Library is for owned/downloaded media and playlists. Apps is for shortcuts and website containers. More is for network, notes and settings. No feature should require learning two shells.
3. **Browser content stays primary.** Chrome should collapse, respect safe areas and hands, and never cover page content without a clear dismiss path. Sheets should have one job and a visible close affordance.
4. **Actions tell the truth before and after.** Buttons name the concrete outcome ("Add shortcut", "Open link", "Clear browsing data"), not vague verbs ("Sync", "Boost", "DL All").
5. **Progress is visible and reversible where appropriate.** Downloads, playlist imports and permission requests show state and recovery. Destructive actions show scope, confirmation and a post-action message.
6. **Personalization with guardrails.** Themes and wallpapers must preserve contrast in every surface. Motion and glass effects respect reduced-motion and low-end devices.
7. **Calm density.** Show the task first; move rare options under "Advanced". Use progressive disclosure instead of a 14-sheet menu.

### 6.2 Voice and copy rules

- Sentence case everywhere. No hyperbolic all-caps badges or exclamation marks.
- Say what Rabbit can do, not what competitors do. Retire "Brave-level", "military-grade", "unlimited", "verified" and "permanent" unless a real process proves it.
- Use one consistent terminology set:

| Old label | v7 label | Why |
|---|---|---|
| Live VPN / Free VPN servers | Proxy (experimental) / WireGuard VPN (when implemented) | Proxy is not a VPN; trust depends on infrastructure. |
| Brave-style protection | Tracking protection / Ad cleanup (beta) | Name the actual mechanism. |
| App cloner / native clone | Web containers / Web app shortcuts | No native app cloning exists. |
| Installed phone apps clone | Find web versions of installed apps | Honest description of package-to-URL mapping if retained. |
| 5-band hardware equalizer | (Remove) Equalizer (beta) only after implementation | Hardware claim is unsupported. |
| Data saved / Time saved | Estimated data saved / Estimated time saved | Only when a documented method exists. |
| Pin favorite sites | Speed dial (editable) / Add to home | Pin/edit must actually exist. |
| Universal Suite switcher | Bottom navigation: Browse, Library, Apps, More | Direct destinations replace nested switcher. |
| Rabbit App B / Embedded App Module | Quick Notes | Remove developer scaffolding. |

Before/after examples:

| Context | Before | After |
|---|---|---|
| First-run privacy card | "Trackers, ads, and fingerprinting are blocked automatically." | "Turn on tracking protection and an experimental ad cleanup list. Rabbit shows what it blocked on your device. Some sites may still track you." |
| Proxy status | "VPN connected - verified nodes." | "Proxy on: SOCKS5, 1.2.3.4:1080. Traffic is routed through this server. This is not a VPN and the server is not audited by Rabbit." |
| Empty music library | "No songs" with disabled controls still visible | "No audio found. Allow audio access or pick a folder." Buttons: "Allow access", "Pick files". |
| Video aspect control | Cycles Fit/Fill/16:9 labels | "Aspect ratio: Fit / Fill / 16:9" only if it changes rendering; otherwise omitted. |
| Cloner hub | "Clone any app with native BlackBox." | "Web containers keep separate cookies and site storage for the same website in Rabbit." |

---

## 7. Design System v7

### 7.1 Direction: "Quiet Burrow"

The visual language should feel warm, calm and precise: an ink-and-paper base, one carrot-orange brand accent and restrained semantic colors. Avoid a neon gamer aesthetic across productivity surfaces; reserve a darker immersive treatment for full-screen video and standalone web apps. Glass/blur should be a small accent, not a default background for every layer.

### 7.2 Color tokens

Define semantic tokens, not raw per-screen colors. Every component consumes roles; accent presets remap the brand and container roles while keeping contrast.

| Token group | Light example | Dark example | Usage |
|---|---|---|---|
| `bg.canvas` | `#F7F4EE` warm paper | `#0E1113` ink | Root background |
| `bg.surface` | `#FFFDF9` | `#171B1E` | Cards, sheets, bars |
| `bg.elevated` | `#FFFFFF` | `#20262A` | Menus, focused fields |
| `bg.muted` | `#EEEAE2` | `#1B2124` | Secondary wells |
| `text.primary` | `#1A1D1F` | `#ECEFEA` | Headings, primary content |
| `text.secondary` | `#566067` | `#B6C0BD` | Supporting text |
| `text.disabled` | `#899297` | `#75807D` | Disabled labels |
| `border.subtle` | `#DAD5CB` | `#2D3539` | Dividers, outlines |
| `brand.primary` | Carrot `#C4511B` | `#FF8A4C` | Primary accent, selected icon |
| `brand.container` | `#FFE6D6` | `#482416` | Selected chips, tonal fills |
| `brand.onContainer` | `#5B2108` | `#FFD8C3` | Text on brand tint |
| `semantic.success` | Verified >=4.5:1 pair | Dark equivalent | Completed, protected-preference status |
| `semantic.warning` | Verified >=4.5:1 pair | Dark equivalent | Beta/estimated/attention |
| `semantic.error` | Verified >=4.5:1 pair | Dark equivalent | Failed downloads, destructive actions |
| `semantic.info` | Verified >=4.5:1 pair | Dark equivalent | Neutral help, tips |
| `state.scrim` | 32-48% black | 56-64% black | Modal background, legibility over video |
| `state.private` | Distinct violet/ink tint | Distinct violet tint | Private mode marker; never color alone |

Rules:

- Default to system Light/Dark with an explicit override in Settings.
- Offer an optional AMOLED black palette as a variant of dark, not a second design language.
- Keep brand accents distinct from semantic error/success so a theme change never makes warnings look like brand selections.
- All body and control text pairs must pass WCAG 2.1 AA: 4.5:1 normal text, 3:1 large text and graphical controls. Generate `onBrand` automatically or choose black/white for each preset and verify it.
- Wallpapers are decorative. The content card behind text must use an opaque surface or a contrast-protected scrim; never place body text directly on an unconstrained gradient.
- Glass treatment is limited to transient URL bar/search overlays and compact pills. Use a solid fallback with at least 90% opacity where blur is unavailable or reduced motion is requested.

### 7.3 Typography

Use the platform sans-serif family initially to avoid adding an unlicensed font dependency. Define a small type scale with explicit line heights:

| Role | Size/line (sp) | Weight | Use |
|---|---|---|---|
| Display | 30/36 | 700 | Empty-state hero only |
| Headline | 24/30 | 650 | Top-level page title |
| Title | 18/24 | 600 | Section, sheet header |
| Body | 15/22 | 400 | Primary reading and descriptions |
| Body small | 13/18 | 400 | Card metadata, helper text |
| Label | 13/16 | 600 | Tabs, chips, button labels |
| Caption | 12/16 | 500 | Timestamps, counts; never the sole label for a primary action |

- Support system font scaling up to 200% without truncating primary actions. Use `maxLines` only after testing enlarged text and provide alternate wrapping where needed.
- Use tabular/monospace figures for megabytes, percentages, timers and download speeds.
- Section labels are sentence case; no letter-spacing-heavy all-caps headings except optional micro-labels in dense data tables (avoid if screen readers read letters).

### 7.4 Spacing, shape and elevation

| Token | Value | Notes |
|---|---|---|
| Spacing scale | 4, 8, 12, 16, 24, 32, 40dp | 4dp grid, 8dp default rhythm |
| Compact screen gutter | 16dp | Phone portrait |
| Expanded gutter | 24dp | Tablets/foldables |
| Min touch target | 48dp x 48dp | All icon buttons, chips with actions, list rows |
| Control gap | >=8dp | Prevent accidental taps |
| Radius small / medium / large | 8 / 14 / 24dp | Chips, cards, full sheets |
| Sheet top radius | 28dp when floating; 0dp full-screen | Full-screen used for pickers, forms, libraries |
| Bottom nav height | 64-72dp plus inset | Labels always visible |
| Elevation | level 0 canvas; level 1 card; level 2 sticky bar/menu; level 3 modal | Use tonal surface first, shadow second |

- No nested cards inside cards more than one level. Use dividers and tonal wells instead.
- Avoid fixed pixel heights for text-bearing sheets. Use `fillMaxHeight` fractions, `wrapContentHeight` constrained by screen, and scrollable content with sticky actions.
- Use edge-to-edge properly: root background fills the window; scrollable content applies status/navigation insets and `imePadding`. Bars never draw content under cutouts without a scrim.

### 7.5 Iconography, illustration and motion

- One icon family (Material Symbols Rounded or the project's chosen equivalent), 24dp default, 20dp inline, 28dp in navigation. Filled style only for selected nav items. No emoji in product chrome or settings.
- Every standalone icon button must have a content description. Decorative icons use `null`; branded illustrations have empty alt semantics.
- Empty states use small, purposeful line illustrations or a single icon; avoid large decorative art that pushes the recovery action below the fold.
- Motion tokens: micro feedback 100-160ms, state transitions 180-240ms, sheet enter 240-300ms, exit 180-220ms. Prefer fade-through and slight vertical translate; avoid continuous decorative loops.
- `reduceMotion`/system animator scale must shorten or remove parallax, pulsing, animated gradient movement and sheet slides. Critical state changes still need a non-motion cue.
- Haptic feedback only for primary confirmations and unlock actions; add a Settings toggle in Accessibility.

### 7.6 Core components

| Component | Contract |
|---|---|
| `RabbitTopBar` (destination) | Title, optional back, 1-2 icon actions. Used only at destination roots and detail screens. It does not duplicate browser URL chrome. |
| `Omnibox` | Leading security/site marker, editable title/URL, trailing reload/stop and voice/paste affordances if supported. Clear focus state with pill shape when "floating" style is active. Search vs URL suggestions labelled. |
| `BrowserTopRow` | Back/forward, omnibox, tab count and overflow on Browse. The global four-destination bottom navigation is the only persistent bottom bar while browsing. |
| `ActionSheet` | Drag handle, title, optional supporting line, content scroll area, sticky footer, close button, drag-to-dismiss disabled for destructive actions. Max 92% height. |
| `FullScreenTask` | Used for forms with keyboards, library pickers, profiles and tab grid. Top bar with close/back and clear primary action. |
| `PrimaryButton` | Filled brand; one per view. Minimum height 48dp. Label names outcome. |
| `SecondaryButton` / `TextButton` | Outlined/tonal and low-emphasis actions respectively. |
| `StatusBadge` | Text + optional dot/icon: Stable, Beta, Experimental, Estimated, Permission needed. Never icon-only. |
| `ExplanationRow` | Setting with title, one-line consequence, optional badge, trailing switch/chevron. The whole row toggles only if the target is not a separate info control. |
| `ConfirmDialog` | Title, consequence text, cancel and destructive/primary action. For delete data, list exactly what is removed. Optional checkbox only when genuinely independent. |
| `ProgressRow` | Task name, state, linear/circular progress with accessible value, speed/ETA only when available, overflow actions. |
| `EmptyState` | Icon/illustration, title, one-sentence reason, one primary recovery action, optional secondary. |
| `Error Banner` | Inline summary with specific cause and next action; expand for technical detail in debug builds only. No raw exception dumps in production. |
| `Snackbar` | Post-action message plus Undo only for reversible actions. Destructive data deletion uses confirm, not undo alone. |

### 7.7 Theme and personalization specification

- Themes: System, Light, Dark, AMOLED (dark variant). The current system-only dark theme becomes user-selectable.
- Accent presets apply to brand roles only and are validated against both backgrounds. Keep the existing six-preset concept, but recompute container/on-container colors.
- Wallpaper presets are available as Home and empty-state backgrounds. They must not reduce readability elsewhere or force expensive rendering during media playback.
- URL bar layout: rename current styles to accurate "Docked" and "Floating pill". Floating pill may overlay the top of the page and collapse on scroll; if that behavior is not built in a phase, label the option "Shape: Rounded / Pill" instead.
- On Home, show an editable speed-dial grid with add/edit/reorder/remove. Provide a reset-to-default option. If no sites are pinned, show a compact "Add a site" tile rather than fake shortcuts.
- Every appearance change previews immediately; provide "Reset appearance" but do not reset privacy or data.

---

## 8. Information Architecture and Navigation

### 8.1 Destination map

| Bottom destination | Purpose | Top-level tabs / sections | Routes out |
|---|---|---|---|
| **Browse** | Web browsing and page-scoped tools | Home/New tab, active web page, tab grid, find bar | Shield sheet, page menu, share, Downloads shortcut into Library, Search engine picker, Profile picker (when available) |
| **Library** | Owned/downloaded media and playlists | Music, Video, Downloads, Playlists | Full-screen music player, full-screen video player, playlist detail, download detail |
| **Apps** | Web-oriented shortcuts and containers | Web apps, Web containers, Phone apps (only if legally/technically allowed) | Standalone web-app mode, container detail, create/edit flows |
| **More** | Network tools, notes, settings, about | Network, Notes, Settings, About & updates | Proxy form, WireGuard import (later), settings subpages, diagnostics (debug builds only) |

- Bottom navigation uses icon + visible label, four items, and is hidden in immersive routes: full-screen player, standalone web app/PWA, full-screen forms/keyboard if needed. The system back gesture always returns from those routes to the originating destination.
- The old `SuiteSwitcherSheetContent` and `ActiveSheet.SUITE_SWITCHER` are retired. Direct links to Music/Video open Library with the right segment selected.
- Settings is promoted to a primary row on **More**, with a gear shortcut from Browse's overflow menu only if it does not duplicate the bottom destination. Prefer one canonical location: More > Settings.
- A persistent "What is happening?" status model: global blocking status appears in Browse, proxy status in More and as a compact chip in Browse menu, and active downloads in Library badge. Do not show VPN/proxy chips in unrelated media screens.

### 8.2 Detailed route model

The names are conceptual; the implementation may use Compose Navigation or an equivalent typed navigation graph. Routes should be stable, argument-safe identifiers, not enum-only overlays that lose state.

```
Root
|- Browse (tab = Browse)
|  |- Home
|  |- Page(tabId)
|  |- TabGrid
|  |- FindInPage(tabId)            [transient mode]
|  |- ShieldSheet(site)            [modal]
|  |- PageMenuSheet(tab)           [modal]
|  |- SearchEnginePicker           [modal]
|  `- ProfilePicker                [only when Profiles is Stable/Beta]
|- Library (default segment = Music)
|  |- Music
|  |  |- NowPlaying(trackId)       [full-screen]
|  |  `- QueueSheet                [modal]
|  |- Video
|  |  |- Player(uri, origin)       [full-screen / PiP]
|  |- Downloads
|  |  `- DownloadDetail(taskId)    [optional detail]
|  |- Playlists
|     `- PlaylistDetail(id)
|- Apps (default segment = Web apps)
|  |- WebApps
|  |  `- EditWebApp(id?)
|  |- WebContainers
|  |  `- ContainerDetail(id)
|  `- PhoneApps                   [only if capability enabled]
|- More (default = overview)
|  |- Network
|  |  `- ProxySettings
|  |  `- WireGuardSettings         [only if capability enabled]
|  |- Notes
|  |- Settings
|  |  |- Appearance
|  |  |- Privacy & data
|  |  |- Search
|  |  |- Downloads & storage
|  |  |- Profiles                [only when capability enabled]
|  |  `- Permissions & transparency
|  |- About & updates
`- StandaloneWebApp(uri, title)   [root overlay route, hides suite nav]
```

### 8.3 Navigation and back rules

1. Back from a sheet closes the sheet and returns focus to the control that opened it. Swipe-down dismissal is disabled while a form has unsaved changes or a destructive confirmation is open.
2. Back in Browse first navigates the active tab's web history. If at the first page entry, it returns to Home or a tab overview, then to the previous top-level destination, then exits the app.
3. Switching top-level destinations preserves each destination's inner stack and the Gecko page state. Do not destroy/recreate a tab just because the user visited Music.
4. Back from a full-screen player, standalone web app or white-screen settings form returns to its exact origin. If the origin is gone (for example, a deleted playlist), fall back to Library > Playlists with a message.
5. A download or sleep timer that continues in the background shows a small status indicator; it does not force the user to stay on the task.
6. Only one modal layer is allowed at a time. Replace conflicting sheets instead of stacking. System permission dialogs are requested from a clearly labelled in-app explanation, and the app resumes the same task on return.
7. Confirm exit? Only when a media download needs background permission or an unsaved form exists. Never add generic "Are you sure you want to exit?" prompts.

### 8.4 State restoration and deep links

- Persist selected destination, segment, playlist/media IDs, open sheet route and browser tab selection across configuration changes and process recreation where the underlying resource still exists.
- Validate IDs on restore. If a media item or task disappeared, show a short notice and navigate to the parent list rather than crashing or showing a blank screen.
- Widget shortcuts and launcher shortcuts route into explicit destinations: new private tab, focused omnibox, open URL, app shortcut. They do not dump users on Home with orphaned extras.
- Standalone web apps receive their own back stack; closing the last standalone page returns to the launcher or originating Rabbit route according to launch mode.

### 8.5 Navigation anti-patterns to retire

- No separate `BrowserViewModel`-owned sheet enum with 14 unrelated states. Navigation owns screen identity; feature view models own data/state.
- No duplicated Music/Video/Cloner entry buttons inside the browser menu. A single "Library" and "Apps" destination is enough.
- No alternate VLC workspace shell. Use the player route from Video and from any "Open in player" action.
- No hidden only-reachable-by-accident features. Every released backend capability must have a discoverable entry point or be switched off.
---

## 9. Screen and Flow Specifications

### 9.0 Shared screen rules

- Every screen identifies its current destination in the title or navigation state. Detail screens have a back/close icon with content description.
- The top row is reserved for destination title/navigation and at most two high-frequency actions. Move rare actions into overflow.
- Primary content starts below the status bar inset; scrollable content extends behind the transparent system bars only when a scrim guarantees legibility.
- Sheets have a maximum width of 640dp on tablets/foldables and align to the start/end or centre rather than stretching edge-to-edge. On phones they span width with 16dp horizontal content padding.
- Global bottom navigation remains visible on the four destination roots (and in Browse while browsing) but hides in immersive players, standalone web apps, full-screen editors, permission rationale screens and whenever the software keyboard is open.
- When a user opens a context sheet, the sheet remembers the originating control for focus restoration. Screen-reader focus moves to the sheet title on open and back to the origin on close.
- Every list screen implements four explicit states: loading (skeleton or progress), empty (reason + recovery), populated, and error (plain-language cause + retry). Partial failures show per-item errors where possible.
- Permission requests never appear before the user initiates a feature that needs them. The rationale explains what is accessed, why, whether it stays on-device and what happens if denied.

### 9.1 First run, onboarding and "How Rabbit works"

**Goal:** introduce the product in under 30 seconds without blocking returning users or overstating capabilities.

**Entry:** fresh install or cleared app data. A full-screen route, not an overlay over an already-created browser page. No runtime permission dialog is shown before or during these cards.

**Proposed structure (three cards, optional fourth only for a genuine major release note):**

1. **Browse**
   - Headline: "A browser that stays out of the way."
   - Body: "Search or enter an address. Open tabs, private tabs, history and bookmarks from the browser controls."
   - Action: "Next" or "Skip".
2. **Library**
   - Headline: "Your media, one place."
   - Body: "Play local music and video, save downloads, and keep playlists together. Access is requested only when you open a library."
   - Action: "Next" or "Skip".
3. **Honest status**
   - Headline: "See what actually works."
   - Body: "Rabbit labels beta, experimental and estimated features. Privacy stats remain on this device. Proxy servers are not treated as a VPN."
   - Action: "Start browsing".
- Persistent "Skip" until the final card. "Start browsing" opens Home. Completion is stored separately for each onboarding version so rewritten copy can be shown once to existing users via an optional "What's new" surface, never as a mandatory modal over their current tab.
- Do **not** include Profiles, fingerprint blocking, equalizer, gesture video, pinned favourites or verified nodes until those features pass release gates and are registered in the capability registry.
- "How Rabbit works" in More > About opens a help article list that explains proxy vs VPN, web containers, reader view, beta labels and estimated stats. This replaces the old forced `FeatureTourOverlay` run. The overlay file is retired or reduced to an explicitly invoked walkthrough.
- First-run acceptance: user can reach Home in one tap from any onboarding card; no notification/media/location prompt appears; no claim fails the Truthfulness Matrix.

### 9.2 Browse: Home, omnibox and page shell

**Layout**

```
[status bar inset]
[back] [omnibox: icon | title or address | reload/stop] [tabs 3] [overflow]
[private-mode strip when private]
[page content / GeckoView]
...
[Browse] [Library] [Apps] [More]   <- global bottom navigation + nav inset
```

The single browser top row replaces the old stack of optional top bars. Back/forward are inline icon buttons that disable when unavailable. The omnibox shows a concise page title when unfocused and the full editable URL when focused. A small site-control icon at the leading edge opens the site/privacy sheet and doubles as the security-status marker. It must be a 48dp touch target even if the visual mark is smaller.

**Home / new tab**

- Top greeting is optional and minimal. Prefer a clear "Search or enter address" field in the same omnibox component rather than a second decorative search box.
- Private new tab displays a compact banner: "Private tab. History and cookies from this tab are not saved after you close it." Do not call it anonymous or incognito-proof.
- Speed-dial grid: adaptive 4 columns on typical phones, 3 when font scale is large or width is narrow. Each tile: 40dp site mark, one or two-line label, 48dp minimum hit area, long-press or overflow for Edit/Remove. Last tile is "Add site". Drag-to-reorder is optional; always provide a Move up/down alternative in edit mode.
- Empty speed dial shows a single "Add a site" card with explanation. No hard-coded unrelated sites.
- Optional slim privacy summary: "Shields on - 12 requests blocked on this device" with a "View" action. If no honest count exists, show only "Shields on" and a link to settings. Never show estimated data/time here unless prefixed "Est."
- Background/wallpaper appears only on Home and empty states; first page content and cards remain readable.

**Omnibox focused state**

- Selecting the omnibox shows a full-width suggestions panel that replaces Home content or overlays the page. It contains: selected search engine chip, current query field with clear button, "Search for …" action, recent history suggestions (not shown in private mode), and direct URL/open action when input looks like a URL.
- Search-engine picker opens as a short sheet; search suggestions must not be sent to a provider unless that behavior is implemented and disclosed. Do not claim private suggestions.
- Paste-and-go is explicit. Do not read clipboard silently. Offer a visible paste affordance if needed.
- Keyboard: "Go" maps to search/open, suggestions update without blocking typing, IME insets do not hide the active row. Back dismisses the keyboard first, then the suggestions panel.
- Invalid input shows a short inline hint, not a modal error.

**Browsing chrome behavior**

- Loading progress is a 2-3dp determinate/indeterminate line under the omnibox. Stop replaces reload while loading. Failed loads show an in-page error state with Retry, Go to Home and technical details hidden behind an expander. Do not dump stack traces.
- Safe-area and cutout handling: top row stays within status-bar/cutout insets; page extends below it. Bottom nav sits above the gesture bar.
- Scroll behaviour: the omnibox may compact vertically on downward scroll, but a handle or minimal top area must always allow return. Never hide all navigation until an unexplained gesture. A setting in Appearance may allow "Always show full address bar".
- Reader Mode, desktop site, background audio and per-site settings live in the page menu or Shields sheet with live on/off indicators. Reader is shown as "Reader view (beta)".
- Page menu is a compact sheet: New tab, New private tab, Add to home / Create shortcut, Find in page, Share, Desktop site toggle, Reader view (beta), Downloads, History, Bookmarks, Settings. Destructive items such as "Close all tabs" are not mixed with common actions.

**Acceptance**

- User can search, open a typed URL, go back, reload, stop, open tabs, open menu and switch destination without two overlapping toolbars.
- At 200% font scale the omnibox and controls do not overlap or clip essential labels; tooltips/content descriptions name every icon.
- Private mode is distinguishable by text + icon, not color alone.

### 9.3 Tabs, find-in-page, history and bookmarks

**Tab overview**

- Full-screen route within Browse. Header: "Tabs" with tab count, New tab (+), New private tab and Done/back.
- Use a two-column grid on phones for regular tabs, or a compact list at large text scale. Each card shows favicon/fallback initial, title (up to two lines), domain, optional close button. Tapping opens the tab; the active tab has a visible selection indicator and is scrolled into view on open.
- Private tabs are grouped in their own labelled section with an explanatory caption, not interleaved invisibly. Closing the last private tab clears its session; make that consequence clear in the empty state.
- Overflow: Close all regular tabs (confirmation with count), Close all private tabs (confirmation), New private tab. Provide Undo for closing a single/regular set where state has not yet been destroyed; never imply Undo for irreversible site-data clearing unless implemented.
- The old separate `TabsSheetContent` is retired in favour of this route; a compact tab count in the top row opens it.

**Find in page**

- Activating Find replaces the browser top row with a find bar containing: query field, "1 of 12" count (or "No matches"), previous/next, close. Keyboard opens with focus in field.
- Searching updates highlights and count as the user types with debouncing. Closing restores the prior toolbar and scroll position.
- When there are no matches, show inline "No matches on this page" without an alarming error style.

**History and bookmarks**

- Open as full-screen routes within Browse from the page menu or from omnibox empty state. Shared layout: search/filter, grouped by date for history or folder/list for bookmarks, per-row overflow (Open in new tab, Copy link, Remove). Swipe actions are optional; every action has a visible menu alternative.
- History deletion offers individual, range-based ("Today", "Older") and Clear all with exact scope; private entries are absent. If incognito history is intentionally retained locally, state it plainly; current evidence suggests private tabs are not stored like normal history, so verify before copy.
- Bookmark editing includes title and URL; folder support ships only if actually implemented. "Bookmark this page" action changes to "Edit bookmark" when already saved.
- Empty history/bookmarks show recovery text ("Pages you visit will appear here" / "Bookmark a page from the menu") without fake sample entries.

### 9.4 Shields and privacy controls

**Entry:** site-control icon in the omnibox and More > Privacy shortcut. Use a bottom sheet for quick inspection, with a "Privacy settings" link for global defaults.

**Header:** "Privacy for [domain]" if per-site overrides are implemented and verified. Until then: "Privacy controls" with a permanent caption "These settings apply to browsing in Rabbit" so users do not assume per-site granularity that does not exist.

**Rows, in order of importance:**

1. **Tracking protection** - stable Gecko-level preference. Shows current state and whether it applies to all sites. Changing it reloads affected pages and mentions that in helper text.
2. **Ad cleanup (beta)** - static list/cosmetic rules. Helper: "Blocks a limited set of known ad hosts and page elements. Not a complete ad blocker; sites may still show ads." Badge `Beta`.
3. **Hide YouTube Shorts (beta)** - visible only if extension supports it. Helper: "Hides Shorts shelves and links on YouTube. Site layout changes may break this." Default off or clearly opt-in. Do not generalise to all short-form video.
4. **HTTPS-only** - a global preference. Helper: "Tries to use secure connections. Some sites may fail to load." Changing it never increments stats.
5. **Background audio (experimental)** - explicit opt-in, site-dependent. Helper: "May keep audio or video playing when Rabbit is in the background. Not guaranteed on every site." Off by default unless already opted-in.
6. **Open site settings / Clear site data** - only if site-specific data exists. Clear site data lists what is removed (cookies/site storage/cache for that site) and asks confirmation.

**What is not shown:** Fingerprint protection, "Brave-level blocking", total ad counts, or any unimplemented shield. If the product wants a "coming later" note, place it in About roadmap copy, not as a fake disabled switch in the privacy panel.

**Privacy statistics area**

- Compact summary: requests blocked count from one deduplicated source, plus optional estimated data/time with an "Est." prefix and an info sheet explaining calculation.
- Private-tab activity is either excluded consistently or called out; do not mix totals ambiguously.
- "Reset stats" affects only statistics, not browsing data; label and confirm separately.
- Stat updates use live regions only when the sheet is open, to avoid constant screen-reader chatter.

**Acceptance:** each switch maps to a real setting/call; labels include beta/experimental where applicable; toggling HTTPS does not create a fake upgrade; no claim says all ads/trackers or fingerprinting are blocked.

### 9.5 Library overview and Music

**Library root**

- Title "Library" with a top segmented control or scrollable tabs: **Music | Video | Downloads | Playlists**. On narrow screens use a two-line scrollable tab row with 48dp height and clear selected indicator.
- Each section retains its own scroll position. Opening Library from a download notification or "Open video" selects the relevant segment.
- A compact mini-player may sit above the global bottom navigation while audio is active. It shows title, play/pause, next (if queue exists) and opens Now Playing. Do not duplicate the global nav; the mini-player is one row and hides while keyboard is open.

#### Music

**Library screen**

- Header row: title "Music", search icon, overflow with "Rescan library" and "Sort".
- Secondary tabs: **Songs | Albums | Artists | Playlists** only for data that the scanner truly provides. If albums/artists cannot be reliably read, ship Songs and Folders/Playlists only rather than four tabs that show identical rows.
- Each song row: leading artwork/fallback note icon, title, artist/album line only when known, duration, overflow (Play now, Play next, Add to playlist, Details). Row tap plays/starts queue. Multi-select for queue/add-to-playlist is optional and needs visible selection mode.
- Empty state: no permission -> "Rabbit needs access to audio files to show your music" with "Continue" (rationale first) and "Choose files instead" using the system picker where supported. Permission denied permanently -> explanation + Open settings. Permission granted but empty -> "No audio files found" with Rescan and file picker.
- Loading uses skeleton rows, not a blocking spinner. Scan errors show a non-blocking banner with count of unreadable files.

**Now Playing full-screen route**

- Top row: close/back, title "Now playing", overflow (sleep timer, output info, file details, open in browser? only if meaningful).
- Artwork/placeholder, track title, artist/album, progress scrubber with elapsed/remaining, transport: previous, play/pause (largest), next; secondary row: shuffle, repeat and favourite only if each is implemented and persisted.
- Queue button opens a sheet listing upcoming tracks with reorder/remove if supported. If no queue exists, do not show a queue button.
- Playback speed and equalizer: omit from v7 until implemented. If a real Android audio-session equalizer is later added, label it "Equalizer (beta)" and never "5-band hardware"; only expose bands the audio engine supports.
- Sleep timer: sheet with 5, 15, 30, 45, 60 minutes and Custom; active state shows "Stops in 14:32" in Now Playing overflow and as a small chip. Cancel is one tap. Timer expiration pauses/stops according to the verified playback design, not merely hides UI.
- Favourites: if not persisted, do not show a heart. If persisted, store track identifiers and provide a Favourites playlist; otherwise show no heart at all.
- Background playback: a real media session/foreground service notification with play/pause/next and Stop. Until this is verified, do not claim background audio in Music and stop playback when the app leaves according to a clearly tested policy.
- `MediaPlaybackService` should be the single owner of active audio playback and notification state. UI reflects observed state; it does not keep a parallel `isPlaying` flag that can diverge.

**Acceptance:** permission denial never crashes or shows a permanently blank screen; every visible transport control changes real audio and survives rotation; queue/current track restored from the service; no equalizer or five-band claim appears.

### 9.6 Video library and player

**Library screen**

- Segments at top: **Local | Open URL** (or a single screen with Primary "Open local video" / "Open stream URL" buttons). Use Local as the default list, and a clearly labelled "Open network stream" button rather than a blank search bar that looks local.
- Local permission: request video access only on first visit to Local. Offer "Choose videos" via system picker as a fallback. Show list/grid toggle if both layouts are implemented; default list for scanability.
- Row/card: thumbnail if generated (cost-aware), title, duration, file size/resolution only when known, overflow (Play, Open with?, Remove from list? do not offer delete-file unless implemented). "Open in system player" only if an intent path exists.
- Stream input: modal sheet with URL field, validation, "Play" and a short note that site access may require browser cookies? Only mention if implemented. Do not claim all network streams work.
- Empty states as Music. Refresh is pull-to-refresh and explicit menu.

**Player route**

- Full-screen black canvas with content letterboxed per chosen aspect/scale. Keep system bars hidden only during active playback or after a deliberate immersive toggle; tap reveals controls.
- Top overlay (auto-hides after 3-4 seconds of no input): back, truncated title, overflow (aspect ratio if real, audio track if tracks exist, subtitles if supported, PiP, lock, keep screen on).
- Bottom overlay: current time, seek bar with 10s accessible skip buttons (tap gestures alone are insufficient), duration, play/pause, next/previous only if a playlist/queue exists. Use sliders with semantic progress.
- Lock: a single lock button hides **all** top and bottom chrome and disables accidental tap-dismiss; an explicit visible-to-screen-reader unlock gesture/button (for example a labeled lock affordance that appears on tap) restores it. Lock state must be obvious before controls disappear. Screen reader users can always unlock via an accessibility action.
- Gestures (only after implementation): horizontal swipe to seek, vertical swipe on left half for brightness, on right half for volume. Each has a clear HUD with numeric feedback and a Settings toggle; all are optional because buttons/menu alternatives remain. Do not claim gestures in onboarding until shipped and tested.
- Aspect ratio: choices are derived from what libVLC supports (for example Fit, Fill, 16:9, 4:3, Original). Both label and actual video geometry must change; if only labels exist, omit until wired.
- PiP: menu action "Play in picture-in-picture" when device supports it. Auto-PiP on Home press only after verified policy; remember whether user disabled it. On return, resume in the same position and controls. Audio continues only if the platform/engine contract says so.
- Playback failure: inline error overlay with reason summary, Retry and Back; Logcat-level detail only in debug. Network buffering shows a spinner + "Buffering" and keeps controls reachable.
- Save/resume position: if implemented, persist by stable URI/content identity and expose "Resume from 12:34 / Start over". If not implemented, do not show a resume prompt.
- The old separate `VlcPlayerWorkspace` is removed; one player composable/route is reused from Library and any future "Open in Rabbit Player" entry.

**Acceptance:** rotation/media-size changes do not leak or duplicate VLC instance; lock blocks every accidental overlay; aspect selection alters geometry; manual PiP works from player and background return; no gesture claim without gesture support.

### 9.7 Downloads and Playlist Hub

**Downloads tab**

- Top summary chips: Active, Completed, Failed (counts are real). Filter chips may double as tabs; don't display duplicates.
- Active rows: file title, source domain, progress bar, percent, speed/ETA only when provided, action buttons Pause/Resume (if supported), Cancel, overflow. Misleading percent for unknown-length tasks uses an indeterminate bar and "Downloading".
- Completed rows: title, format, size (when known), saved location summary, Open and overflow (Share if implemented, Open folder, Remove record, Delete file with confirm if implemented). MediaStore-published files live under `Download/RabbitBrowser/...`; show the user-visible location, not app-private paths.
- Failed rows: plain reason mapping (network unavailable, extraction failed, unsupported URL, storage full) plus Retry. Show expandable technical details only in debug builds.
- Notifications: creation after the first user-initiated download requires notification permission contextually. Explain "Rabbit uses notifications for download progress and completion." If denied, downloads still work and in-app status remains; do not nag on startup. Foreground data-sync service state must be correct for long tasks; test Doze/background limits.
- Destination and formats: a "Download options" sheet before first task lets the user choose Audio (MP3), Video (MP4) or original/best available only for formats the engine supports. Show an estimated size only if yt-dlp metadata provides it; otherwise omit.
- Legal/terms line in the import/download options: "Only download media you have the right to save. Some sites restrict downloads." Keep it concise and visible at the point of action, not hidden in About.
- Clear completed records has confirmation and states whether files are kept (default: keep files, remove records). Never use "Clear all" without this distinction.

**Playlists tab**

- List of playlists with name, track count, total duration only when accurately computable, source type (manual or smart if real), overflow (Open, Edit, Export if implemented, Delete). "New playlist" creates via name dialog with validation and duplicate-name handling.
- Playlist detail: cover/title, Play all (only if it can play media in sequence), Shuffle (only if implemented), overflow (Edit details, Add tracks, Export, Delete). Track rows show source/title/duration and per-row actions that reflect actual capabilities. If playback of external URLs is not available in-app, use "Open in browser" rather than implying local queue playback.
- Smart playlist editor: only expose rule types actually evaluated (for example favourites, recently added, format) with clear preview of matching tracks before saving. Do not show placeholder chips that do nothing.
- Auto-add/favourites behaviour needs a real stored trigger and a visible explanation. Otherwise hide the feature.
- Import playlist URL: opens a bottom-sheet form explaining URL support and rights. After yt-dlp metadata import, show a preview list with checkboxes, count, and "Add X items" or "Download X items" (separate actions). If start/end selection is only partially implemented, do not show range controls.
- Bulk progress appears as one grouped task with per-item states; failures can be retried individually. Avoid blocking the whole UI while yt-dlp executes.

**Acceptance:** task state survives navigation to Browse and back; pause/cancel/retry call the engine; failure messages are actionable; no silent deletion of downloaded files; all counts/ETA labels are sourced.
### 9.8 Apps: web apps, web containers, phone apps and profiles

**Apps root**

- Title "Apps" and top segments: **Web apps | Web containers | Phone apps**. Include Phone apps only if a capability exists. Profiles do not belong here; they manage browsing identities and live under Settings > Profiles and an optional Browse profile picker.
- Add a header explainer: "Web apps are shortcuts that open a site in Rabbit. Web containers keep separate cookies and site storage for the same site. Rabbit does not clone native Android apps."
- FAB or primary button "Add web app" on Web apps; "New container" on Web containers.

**Web apps**

- Grid/list of saved web apps: icon or monogram, name, domain, optional "Opens as app" label when standalone mode is chosen. Overflow: Open, Edit, Share/Open in browser (if ShareHelper works), Delete.
- Add/edit form as a full-screen task or sufficiently tall sheet: Name, URL, optional icon/colour derived from site, toggle "Open without browser controls" (standalone). Validate URL and show the normalized result. Explain "This creates a shortcut inside Rabbit. It does not install a separate app."
- Standalone mode uses the dedicated top bar (back to origin, title/domain, reload, menu, PiP not relevant). No global bottom nav. Orientation and back follow Section 8.
- Delete removes the shortcut record; if it also clears container data, state that explicitly in the confirmation. Do not do it silently.

**Web containers**

- Container card: site/service mark, container/account nickname, service domain, mode label "Separate site storage" or "Uses [profile]" when shared-profile login is enabled. Overflow: Open, Edit, Clear site data, Delete.
- Create flow: choose a service from a curated list or enter URL (only if arbitrary URL containers are supported by backend); nickname; data mode (separate storage or existing profile where profiles are available). If arbitrary URL cannot be supported with the current context map, restrict UI to supported services and say so.
- Duplicate container creates a fresh context/account container for the same web service; explain "Adds another container with its own cookies for this service." It must not copy cookies.
- Delete/clear are distinct actions. Delete container record + data requires confirmation naming the container. "Clear site data" keeps the container record. Verify Gecko context deletion in tests.
- Account-isolation wording: "Separate cookies and site storage within Rabbit." Never say "permanently isolated", "undetectable" or "hardware sandbox".

**Phone apps (conditional)**

- Ship only after resolving the unresolved method call and a device test. Label the feature "Find web versions of installed apps". Explain that Rabbit opens the service's website or a search for it when no mapping exists; it does not copy or run the native app.
- Permission design: prefer Android package visibility queries limited to launchable/browserable apps or a user-selected list. Avoid `QUERY_ALL_PACKAGES` unless policy and product need are explicitly approved. If an app has no known web service, display a search option clearly marked "Search the web for [app]".
- If this cannot be justified for the distribution channel, remove the feature and permission entirely. It is not required for a trustworthy v7.

**Profiles (conditional until complete)**

- Settings > Profiles: list cards with name, colour/initial, "Active" badge, site-data/cookie summary if measured, overflow Edit/Clear data/Delete. Primary "New profile". Switching profiles must be an explicit action with a short note about which tabs/containers use which profile.
- A profile picker in Browse is shown only if profiles can affect new tabs/sessions predictably. Changing profile must not silently recategorise existing open tabs; explain whether existing tabs stay in their original profile.
- Create: name, colour, optional "Start fresh" (always fresh). Delete: confirm, explain whether container records pointing to the profile will be blocked or reassigned; never leave orphaned references. Clearing one profile's data lists cookies/site storage/history as applicable.
- v7 gate: if create/switch/delete/clear cannot pass end-to-end tests, hide Profiles and remove all profile copy. Do not render disabled "coming soon" profile switches in the browser.

### 9.9 More: Network, Notes and Settings

#### More root

- Title "More". At top, a compact **Network status card** shows either "Proxy off" or "Proxy on - SOCKS5 - host:port" and, if implemented separately, "WireGuard VPN off/on". It never combines them into one ambiguous "VPN" status.
- Below: list rows for **Network**, **Quick Notes**, **Settings**, **About & updates**. Each row has a one-line current-state summary. No grids of tiny unrelated icons.
- Search is optional; with four rows and structured Settings, do not add a decorative search field. Settings subpages can add search later if they grow.

#### Network > Proxy

**Header copy:** "Proxy (experimental). Routes traffic through an HTTP, HTTPS or SOCKS proxy you configure. A proxy is not a VPN and may be able to see or modify traffic. Only use servers you trust."

**Proxy form:**

- Enable proxy switch (global). If enabling with incomplete config, keep disabled and show inline requirements; do not show "Connected".
- Type segmented control: HTTP / HTTPS / SOCKS5 (only types the engine supports; verify each).
- Host and port fields with validation; numeric port 1-65535. Trim whitespace.
- Authentication: optional username/password. Password is masked with show/hide; never auto-filled from other apps. Save in Keystore-backed encrypted storage, not plain SharedPreferences; do not serialise secrets to logs, analytics, exports or widget state. Provide "Clear credentials".
- Scope: optional target domain patterns only if engine applies them reliably. Explain syntax with examples and validate; otherwise omit.
- Actions: "Save"? Use explicit "Apply proxy" and "Turn off" if changes require extension reload. Prefer auto-save only for non-destructive toggles within validated fields. On Apply, show progress state and resulting status; on error, keep prior known-good config and explain.
- "Test connection" is a diagnostic only. If present, it must make a request through the configured proxy (not a direct request) and report latency/status and any limitation; do not call the result "anonymous" or "secure".
- Preset/free nodes: remove automatic "recommended/verified" lists. If an advanced import still allows a public list, require explicit acknowledgement: "Public proxies are untrusted and often unavailable. Do not send passwords or sensitive data through them." Never pre-select or auto-connect one. Existing public nodes require migration review and cannot be labelled verified.
- Privacy note: TLS protects HTTPS content end-to-end between browser and site when valid; proxy can still observe domains/metadata and unencrypted HTTP. Do not mention unverified DNS/WebRTC leak protection. If those are tested later, document actual behavior.
- Widget status: label "Proxy" and only provide a quick toggle if toggling can reliably apply the saved config and surface errors.

**WireGuard VPN (separate conditional section):**

- Offered only if a complete import, connect, disconnect, permission and status flow exists. Label "WireGuard VPN (bring your own config)" and require user-provided config or QR import. Explain VpnService permission before the Android consent dialog. Show tunnel status separately from proxy; warn about conflicts when both are enabled (do not assume they compose).
- No claim of anonymity, logging policy or "verified" nodes. A VPN provider's trust is outside Rabbit's control.

#### Quick Notes

- Title "Notes". Single primary add field or FAB "New note". Notes list with text preview and timestamp if stored. Tap opens editor or inline edit. Overflow/row menu: Edit, Copy, Open link, Delete.
- Detect URLs and offer "Open in Browser" in overflow; avoid turning all dotted text into auto-launched links. Delete offers Undo via snackbar for 5 seconds because local note content can be restored immediately; or confirmation if undo is not implemented.
- Empty state: "Keep quick links and snippets here. Notes stay on this device." Button "New note". Remove all developer scaffolding strings and "(App B)" naming.
- Storage remains app-private. Do not export automatically or sync to cloud.
- In the long term, migrate its intentional embed status into a more coherent More utility. It does not need its own app shell.

#### Settings overview

Group rows under clear headings. Each row leads to a focused subpage rather than opening another unrelated sheet.

**Appearance**
- Theme: System / Light / Dark / AMOLED.
- Accent: six named presets with live swatch preview and proper selected state.
- Wallpaper: presets with thumbnail previews, marked "Home and empty screens only" if it does not cover web pages.
- Address bar style: Docked or Floating pill (only if true overlay/collapse behaviour is implemented; otherwise call it "Rounded" vs "Pill").
- Motion & haptics: Reduce motion (defaults to system), haptic feedback toggle.
- Reset appearance, not privacy data.

**Privacy & data**
- Opens summary of Shields global defaults, Entries for privacy stats (view and reset separately), Clear browsing data, Clear site storage (if separate), and HTTPS-only preference.
- Clear data page: category toggles only for independently clearable stores: Browsing history, Cookies and site data, Cached content, Bookmarks (off by default, explicit warning), Downloads records (clarify files kept), Privacy statistics, Notes (if included; explicit warning), All data. Because the existing single `clearAllBrowsingData` path may not be truly granular, implement and test each category or present only a verified itemized combined clear. Confirmation repeats exactly what will be removed and whether downloaded files are kept. Success snackbar says "Cleared".
- Private tabs: explain exactly what is and is not saved. No "incognito" guarantee language.
- "Do not track" or Global Privacy Control toggle only when implemented; do not add symbolic switches.

**Search**
- Default search engine list from existing store, with active radio selection. Add custom engine only if validation/test coverage exists; editing/deleting should use a simple form. Allow opening engine settings link? Only if supported.
- Search suggestions toggle if a provider request is real and documented; otherwise omit.

**Downloads & storage**
- First/ongoing permission explanations, destination display and "Open downloads folder" where the OS supports it. If destination is fixed to `Downloads/RabbitBrowser`, state it; do not show a non-functional folder picker.
- Default media preferences (MP3 audio / MP4 video / best available) if supported by the engine. Clear completed records vs delete files, with distinct labels.
- Storage usage only when measured by scanning actual Rabbit directories/caches; otherwise do not show fabricated bytes.

**Profiles (conditional)**
- Full UI described in 9.8; otherwise hide the category.

**Permissions & transparency**
- A plain-language list of permissions currently requested and why (notifications, audio/video access if used, installed-app visibility if used, network, install packages if self-update exists, sensors/boot only if justified). Each row shows Granted/Not granted/Not requested and an "Open system settings" action where appropriate.
- Remove unused permissions from the manifest rather than listing them here. This page is also the place for "What stays on this device" and links to third-party/extension notices.

**About & updates**
- App name, versionName (7.0.0) and versionCode, build type, licenses, privacy/about copy and "How Rabbit works".
- If a secure update flow is not complete, provide "View releases" as an explicit browser link or remove the entry. Do not show an install button, "up to date" check based on an unverified remote file, or download/install status that is not wired.
- If implemented: check on user action only (optional periodic check can be a setting), show version notes and signature/digest verification status, require user approval for the system installer, and never install silently.

### 9.10 System surfaces: widgets, notifications and shortcuts

**Widgets**

- Both Glance widgets use the same theme tokens and compact hierarchy: identity/status line, primary data, one-line context.
- `RabbitQuickWidget`: quick actions are limited to actions that can be handled reliably from a cold start: Open/search (opens Browse omnibox focus), New private tab, and an optional saved action. Tapping a speed-dial app opens its URL or standalone shortcut. Every action's extras are consumed by a single intent/router component; verify by killing the app and tapping from launcher.
- `RabbitAppsVpnWidget`: app shortcuts, plus network state only if the backend reliably supplies it. Rename any "VPN" label to "Proxy" or "Network" to match reality; do not show a green connected state when only a config is saved.
- Privacy stats derived from estimates must show "Est." and an "Updated HH:mm" indicator. Because widget update period is 30 minutes, do not imply live blocking counts. Tapping stats opens the relevant privacy screen.
- Widgets handle no saved data ("Set up in Rabbit"), not blank rows or stale data from another profile without a label.
- Widget sizing and preview metadata match minimum sizes. Test resizing from 4x1/4x2 through tablet widths; labels must not clip at large font.

**Notifications**

- Channels: `Downloads` (progress/completed/failed, low/medium importance depending on state), `Playback` (media controls, foreground service required), optional `Sleep timer` if it must fire while app is backgrounded, optional `Updates` only if implemented. Channels are created lazily when first relevant.
- Request `POST_NOTIFICATIONS` in context right before the first download/playback/timer flow that needs it, with an in-app rationale. If denied, features still operate in foreground with in-app feedback and no repeated system prompt. Provide a Settings shortcut after permanent denial.
- Media notification exposes only actions backed by the active service (play/pause/stop/next if queue). Tapping opens Now Playing/Player with correct back stack.
- Download notification has stable IDs per task (not `title.hashCode()` collisions), grouped summary if needed, and clears on completion/removal according to user action. No raw source URLs or proxy credentials in notification text.

**App shortcuts / intents**

- Consolidate shortcut creation in a `ShortcutHelper` contract: label, URL, icon source fallback, standalone vs browser, unique ID. Pin shortcuts only through supported launcher APIs and explain if the launcher does not support them.
- Deep links validate and normalize URLs before navigation. Unknown scheme/host fails safely to Home with a brief message; never opens an arbitrary intent or exposes file URIs.
- Standalone PWA/window mode retains its own top bar, no global bottom nav, safe-area handling and a clear "Close" or Back target.

### 9.11 End-to-end key flows

| Flow | Happy path | Required failure/edge handling | Truthfulness guardrail |
|---|---|---|---|
| First launch | Onboarding cards -> Home; no permission dialog | Returning user skips onboarding; existing onboarding version does not re-block | No unimplemented feature card |
| Search/URL | Tap omnibox -> type -> suggestions -> open; page loads | Invalid input hint, offline page, SSL/error page with retry, stop | Don't call traffic private by default |
| Enable shield | Omnibox site icon -> choose control -> page reloads -> state reflects runtime | If setting fails, revert switch and show message | Beta/experimental badges and limited-rule explanation |
| Configure proxy | More > Network > Proxy -> choose type, host/port, optional auth -> Apply -> status shows active | Invalid host/port inline; connection/apply failure keeps previous state; clear credentials | "Proxy, not VPN"; server trust warning; no public-node auto-select |
| Create web app | Apps > Web apps > Add -> name/URL/standalone -> Save -> appears | Duplicate URL prompts update/open; invalid URL disabled | "Shortcut, not installed app" |
| Create web container | Apps > Web containers > New -> service/nickname/mode -> Create | Duplicate nickname handled; shared profile requires available profile; failure leaves no half-created item | "Separate cookies/site storage in Rabbit", not hardened sandbox |
| Play local audio | Library > Music -> first-time rationale -> grant or picker -> scan -> play | Denied permission route; no files; scanner failure; audio focus loss; service stop | No equalizer/5-band claim; background only if service verified |
| Play local video | Library > Video -> permission/picker -> play -> controls/PiP | Denied/empty; corrupt/unsupported file; network error; orientation/rotation; lock/unlock | Aspect/gestures/PiP only when real |
| Import playlist/download | Library > Playlists > Import URL -> preview/select -> Download -> progress | Bad URL, unsupported content, network drop, storage full, cancel/retry | Terms/rights notice; no fake ETA; distinct files vs records |
| Widget action | Cold start tap widget "New private tab" -> private tab opens | App process dead; onboarding not complete; URL invalid | Label matches tried-and-tested action |
| Update | More > About -> check -> release note -> download/verify -> installer prompt | Offline, tampered file/signature mismatch, permission denied, no update | No install action until secure updater exists |
---

## 10. Supporting Architecture

This is an implementation blueprint, not authorization to modify files now. The goal is to make the honest UI contract enforceable in code.

### 10.1 Capability registry as the source of truth

Create a single typed registry (for example under a new `core/capability` package) with one entry per feature:

```text
Capability(
  id: e.g. "shield.ad_cleanup",
  label: "Ad cleanup",
  status: Stable | Beta | Experimental | PermissionRequired | Unavailable,
  userSummary: short truthful sentence,
  limitation: optional string,
  requiredPermissions: [...],
  route: optional deep-link route,
  evidence/testIds: [...],
  enabledBuildFlags: [...]
)
```

Rules:

- Tour cards, Settings rows, badges, empty-state CTAs and widget actions read their status/labels from this registry or a shared string resource keyed by capability ID. Do not scatter separate booleans in three screens.
- `Unavailable` capabilities are not rendered as enabled switches. Where a future setting must be mentioned for continuity, it appears as plain roadmap text in Help, not in the settings control group.
- A release cannot ship a capability marked `Stable` unless its integration test ID exists and passes. This turns copy honesty into an automated release check.
- User-facing copy still lives in Android string resources. The registry supplies status and routing, not hard-coded paragraphs in logic.

### 10.2 Navigation and state ownership

- Introduce one root shell composable with typed destinations from Section 8. Feature screens receive navigation callbacks; they do not own a second suite switcher or global sheet enum.
- Remove `ActiveSheet` as the global navigation system. Keep transient dialogs only where a sheet is the correct short task. Replace History, Bookmarks, Tabs, Downloads, Playlists, Music library and Settings with full routes.
- Split `BrowserViewModel` incrementally behind a facade so existing call sites can migrate safely:

| Proposed responsibility | Owns | Must not own |
|---|---|---|
| `BrowserSessionController` / tab manager | Gecko runtime sessions, tab list, active tab, navigation commands | Proxy credentials, appearance, downloads |
| `BrowserPageState` / presenter | Omnibox text, focus mode, loading/error, page title/URL mapping for UI | Site storage internals |
| `PrivacyController` | Shield toggle state, extension config sync, HTTPS-only pref, deduplicated counts | Stats presentation math |
| `PrivacyStatsStore` | Authoritative blocked counts, labeled estimates, reset | UI badges |
| `LibraryController` | Audio/video library scanning, permission state, filters | Playback engine internals |
| `PlaybackController` | Queue, current media, transport state, timer; binds to service/engine | Library scan, download tasks |
| `DownloadRepository` / controller | Download tasks, persistence, retry/cancel, notifications | Playlist rules |
| `PlaylistRepository` | Playlists, rules, add/remove/export | Playback transport |
| `WebAppRepository` / `ContainerController` | Web app saves, standalone config, container contexts | Profiles if shared |
| `ProfileController` | Profiles, active selection, deletion/clearing rules | Secret credential storage directly |
| `NetworkController` | Proxy/WireGuard validation, connection state, secret boundary | Browsing UI state |
| `AppearanceRepository` | Theme/accent/wallpaper/motion preferences | Layout state |
| `NotesRepository` | Notes | Shell navigation |

Not every table row requires a separate class on day one, but each responsibility must have a single owner before its screen is redesigned. Do not create six view models that each duplicate permission or Gecko state.

- Use unidirectional state flow: `UiState` immutable snapshot + user intents + one-off events (navigation, snackbars, permission launchers). UI never directly mutates repository fields.
- Keep Gecko session objects in a lifecycle-aware holder outside composable recomposition. Tab switching or shell destination changes must not recreate live page sessions.
- Route arguments prefer stable IDs (`tabId`, `playlistId`, `taskId`, `profileId`) and resolve the entity in the destination controller. Never pass large objects through navigation bundles.

### 10.3 UI decomposition

Extract `BrowserScreen.kt` into small composables and files with no behavior change first, then restyle:

- `ui/shell/`: `SuiteShell`, bottom navigation, route graph, adaptive insets, destination-level state preservation.
- `ui/designsystem/`: tokens (`RabbitColors`, `RabbitTypography`, `RabbitShapes`, `RabbitMotion`), buttons, top bars, rows, badges, sheets, dialogs, states, snackbar host.
- `ui/browser/`: `BrowseRoute`, `BrowserTopRow`, `Omnibox`, `HomePage`, `SpeedDialGrid`, `PageViewport`, `TabOverview`, `FindBar`, `PageMenuSheet`, `ShieldSheet`, history/bookmark screens.
- `ui/library/`: Library root, Music, NowPlaying, Video library, Player, Downloads, Playlist screens.
- `ui/apps/`: Apps root, WebApps, WebContainers, PhoneApps (conditional), editor forms.
- `ui/more/`: More root, Network/Proxy, WireGuard (conditional), Notes, Settings pages, About.
- Move legacy sheet composables into their feature packages only when the replacement route is complete; delete dead components at phase exit rather than leaving two implementations.
- Use stable keys for lazy lists (tab ID, media ID, download ID). Avoid recomputing scan results or filter lists in composition; derive state in controllers.
- Preview composables for key states (light/dark, loading/empty/error, 200% font scale) where the project's tooling supports it.

### 10.4 Persistence and migrations

- Preserve existing bookmarks, history, open tabs on upgrade where data formats allow. Do not reset user data to force new onboarding.
- Keep JSON/SharedPreferences migrations explicit and versioned. On launch, migrate old keys into new repositories with try/catch and a non-destructive fallback.
- Plan a new onboarding key (`onboarding_v7_seen`) distinct from `tour_v7_completed`. Do not re-show a blocking tour just because the version changed.
- Migrate old appearance preferences to new tokens. Old "COMPACT/FLOATING" display names map to the v7 labels; if true floating behaviour is not implemented by the phase, rename honestly rather than faking behaviour.
- Stats migration: preserve raw counts, mark derived values as `legacy_estimate`, and display "Estimated" until replaced. Remove the toggle-incremented HTTPS count from user-visible data or annotate and reset as appropriate with clear migration rules. Never present migrated estimates as measured upgrades.
- Proxy migration: if stored credentials are found in plain SharedPreferences, move them into secure storage on next launch, then overwrite/remove old plaintext keys. If secure storage is unavailable, clear secrets and ask the user to re-enter them. Never log the old value.
- Proxy free-list behavior defaults off after migration with a warning; do not auto-connect a previously saved public node on app start.
- Profiles/containers migration must be audited before deletion semantics are introduced; deleting a container should target only the correct Gecko context, never a shared profile context.

### 10.5 Media and background contracts

- **PlaybackController** is the single observable owner of: current media ID/URI, title, duration, position, playWhenReady, buffering, error, queue, repeat/shuffle (only if implemented), audio track/subtitle selection (if implemented), playback speed (only if implemented), lock state, PiP availability and sleep timer. UI sends intents; it does not toggle local flags.
- **Playback service** owns ongoing audio/background playback and the foreground notification. If video background audio is supported in future, route through the same service with explicit engine behavior. If unsupported, pause on background unless PiP is active.
- **Audio focus / noisy broadcast**: pause or duck per platform policy; restore only when appropriate. Test phone call/headphone disconnect.
- **Media session**: metadata, play/pause/next/stop actions point to the controller. Clear notification on stop.
- **PiP**: player sends a clear `isMediaPlaying`/eligible state to the Activity. `MainActivity` should not infer media state from unrelated browser flags. Enter auto-PiP only when the active route is a player and playback is actually running; a user-entered manual PiP action is the fallback.
- **Permission state**: one permission coordinator resolves current OS state each time the relevant feature resumes (user may change it in Settings). Rationale UI is driven by that state.
- **Sleep timer**: lives in PlaybackController/service, survives rotation and, if promised, background via a scheduler. Cancel when user stops playback or explicitly cancels.

### 10.6 Downloads and playlists

- Introduce a persisted `DownloadTask` state machine (`QUEUED`, `RUNNING`, `PAUSED`, `COMPLETED`, `FAILED`, `CANCELLED`) that matches real yt-dlp capabilities. Do not show a Pause button if the process cannot truly pause; use Cancel/Retry instead.
- Store task metadata separately from download output paths. A "remove record" action must not imply file deletion, and vice versa.
- Progress updates are throttled (for example 2-4 times per second) and delivered as state, not a full-screen recomposition. Completion events are idempotent; validate output file existence before marking completed.
- Notification IDs come from stable task IDs and are unique. Group/cancel semantics are tested with multiple concurrent tasks.
- The media engine output directory contract remains within app-accessible storage plus MediaStore publishing where applicable. Do not claim arbitrary folder selection unless SAF is integrated.
- Playlist imports have their own preview entity before tasks exist. Bulk start is explicit. If some entries are duplicate/unsupported, the preview says so before downloading.

### 10.7 Network and secrets

- Split `ProxyConfig` into public settings and secret credentials. Secrets are stored via Android Keystore-backed encryption (using a maintained library/API selected by the team; avoid deprecated security-crypto APIs without review). Access is limited to the network controller.
- Do not serialise passwords into JSON, debug logs, analytics, backups, crash reports, widget state or URL query strings. Redact host credentials in logs.
- Data-in-transit clients for updater/metadata/proxy test must use TLS and validate certificates normally. Do not add a blanket "trust all certificates" or hostname-verifier bypass for proxy convenience.
- A manual proxy extension integration must be tested for HTTP, HTTPS and SOCKS5; if extension support is partial, hide unsupported types. Usage of an authenticated proxy likely requires an extension API design that does not leak credentials into page JS contexts.
- WireGuard uses Android `VpnService` with per-app/permission disclosure. Do not reuse proxy connect/disconnect UI state. If both features are configured, show a clear conflict/order warning based on real behavior, not an assumption.

### 10.8 Update and installation boundary

- Self-update is a privileged capability. Only build it if the distribution model requires it and a secure signing/update design is approved.
- Minimum requirements: HTTPS source with pinned expected package name, verify downloaded APK signature matches the installed app's trusted signature/digest, validate SHA-256 from a trusted release manifest, use FileProvider, ask user to approve system installer, handle `REQUEST_INSTALL_PACKAGES` permission contextually.
- Do not prompt for install permission until after the user selects Download/Install. Never mark an update "installed" before package manager success.
- If not implemented, remove the update action and install-package permission. "View releases" can simply open the browser to the project's release page, clearly leaving Rabbit's update UI.

### 10.9 Telemetry, logging and provenance

- No user-content logging in release builds. Debug diagnostics are opt-in and redacted (URLs may contain tokens; redact query strings in logs by default).
- If crash reporting is added, disclose it; do not send browsing history, URLs, notes or media titles. This plan otherwise assumes no new analytics SDK.
- Privacy stats are local. If extension+Gecko both count, add a dedup key based on request identity within a short window or choose one authoritative counter. Document what the number measures in a "How stats work" info screen.
- Do not use fixed per-block constants as "measured saved data". If estimates are retained, expose formula and label every rendered value as estimated.

---

## 11. Accessibility, Privacy, Security and Permissions

### 11.1 Accessibility requirements

- **Touch targets:** 48x48dp minimum; visual icons may be 24dp. Avoid adjacent controls closer than 8dp for destructive/primary pairs.
- **Labels and roles:** icon-only buttons have content descriptions that name the action and target ("Close tab: Example", "More options for [title]"). Navigation items use selected semantics. Switches expose on/off labels from their visible row title; do not duplicate verbose helper text as the switch label.
- **Focus order:** sheet/dialog traps focus until dismissed, initial focus goes to title or first field (not a background page), closing restores to origin. Avoid keyboard focus on content obscured by the global bottom nav.
- **Text scaling:** support up to 200% system font; layouts reflow, no clipped primary actions. Use scalable text units and scrollable containers. Test the tour, sheet headers, bottom nav and tabs at largest scale.
- **Contrast:** validate all accent presets in light/dark/AMOLED. Selected states use more than color (indicator/weight/check). Error/warning include icons+text.
- **Motor access:** every visible control has a non-gesture path; swipe gestures in player are additive. Video lock has an accessible unlock action. Drag-to-dismiss sheets can be closed with button/back. Switch Access/TalkBack can reach all visible controls.
- **Vision:** respect system high-contrast where possible, avoid conveying selection only by background subtlety, support RTL with mirrored back/forward/chevron icons. Do not place essential text over video/image without a solid scrim.
- **Hearing:** video player exposes subtitle/closed-caption track selection only if libVLC supports the track list; if no captions, do not invent them. Notifications never rely on sound alone.
- **Cognitive / motion:** beta/experimental badges use plain words. Reduce motion disables animated gradient motion, pulsing and ornamental transitions. Avoid auto-playing video/audio and auto-advancing slides/tours.
- **Live updates:** download progress/status in an open screen uses polite live regions at sensible intervals; do not announce every percentage tick. Errors use assertive announcement once.
- **Testing:** automated Compose accessibility checks where available plus manual TalkBack on device for each primary flow, font scale 200%, display size largest, RTL pseudo-locale, color correction/grayscale inspection.

### 11.2 Privacy requirements

- In-product privacy copy is specific: what is stored locally (tabs, history, bookmarks, notes, stats, preferences), what leaves the device (web requests, search queries to chosen engine, downloads, proxy traffic, update checks), and what stays local.
- Private tabs should not save history/bookmarks automatically or share normal cookies. Verify that session clearing and process death behave as stated. Do not claim "no logs anywhere" because websites/network operators still see requests.
- Profile data boundaries must be explained, especially shared-profile containers.
- Local stats reset must be independent from browsing-data clearing, and both must clearly list categories.
- Widget privacy: home-screen widgets show stats/titles that may be visible to others; do not display sensitive note text, full URLs with tokens or proxy passwords. Offer a setting to hide detailed titles if widgets are added.
- Permission rationale should be available in Settings at all times.

### 11.3 Permission strategy

| Permission/capability | v7 policy | User moment | Fallback |
|---|---|---|---|
| `INTERNET`, `ACCESS_NETWORK_STATE` | Required for browser/downloads; keep | No prompt | Offline messaging |
| `POST_NOTIFICATIONS` | Request only for downloads/progress/playback/sleep timer | After first task needs background visibility | In-app task status; Settings link |
| `READ_MEDIA_AUDIO` (and legacy storage where required) | Request only in Music; use Photo Picker/system document picker where possible for files | On first Music open/import, after rationale | System file picker for selected files; limited library |
| `READ_MEDIA_VIDEO` (and legacy storage) | Request only in Video; alternatively OpenDocument picker is preferred for chosen files | On first Local Video open | Picker; network URL playback remains |
| `QUERY_ALL_PACKAGES` | Avoid. Replace with narrow `<queries>` for browser/intent needs; remove phone-app listing if it requires this broad grant | If unavoidable and allowed, explain in Apps feature rationale | User-selected packages only or remove feature |
| `REQUEST_INSTALL_PACKAGES` | Remove unless secure self-update ships; contextual only | After download, before system installer prompt | Provide release page link |
| `FOREGROUND_SERVICE` / media types | Keep only for active download/playback; declare exact types needed by target SDK | System-managed; user sees notification | Foreground-only features if declined |
| `WAKE_LOCK` | Only if verified background media/download requires it; prefer service APIs that don't hold unnecessarily | No prompt | Stop/pause when background limits apply |
| `RECEIVE_BOOT_COMPLETED` | Remove unless a boot receiver is actually required (e.g., restore scheduled work); widgets update themselves | No prompt | Widget refresh on launcher demand |
| `HIGH_SAMPLING_RATE_SENSORS`, camera/mic/location features | Remove if unused. Optional `<uses-feature>` declarations for libraries may remain only after dependency review | No prompt | N/A |
| `MODIFY_AUDIO_SETTINGS` | Keep only if equalizer/audio routing actually uses it; otherwise remove | No prompt | Normal audio session |

- Audit merged manifests after dependency resolution to find where unused feature declarations/ permissions come from. Do not assume a dependency requires a permission without checking its manifest.
- Never request multiple permissions in a batch at first launch. Request sequentially in context, one permission group at a time.
- If system says "don't ask again"/denied permanently, show rationale + Open Settings; do not re-prompt in a loop.
- `usesCleartextTraffic="true"` should not be global if it applies to non-browser network stacks. Determine which libraries use Android network security config; browsers need HTTP page support with clear security warnings, but updater/proxy-test clients should require TLS. Remove cleartext for non-browser clients using network security configuration or client policy.

### 11.4 Security requirements

- Proxy credentials secured at rest and redacted in logs/notifications/state save. No accounts/passwords in plain SharedPreferences.
- Free/public proxies presented as untrusted infrastructure with explicit consent if still supported; no pre-selected or automatically connected public proxy. Remove “verified” copy unless Rabbit runs an actual verification program (not in scope).
- Update: signed-package verification as Section 10.8 or no self-update. Release builds never include debug keys, test endpoints or `usesCleartextTraffic` for updater.
- Web apps/containers: enforce URL normalization and reject unsafe schemes (`javascript:`, `file:` from external input, `intent:` unless explicitly safe routing). Standalone routes must not expose arbitrary file/content URIs.
- WebView/Gecko security: do not expose JS bridges with broad access; extension messaging validates message shape and origin; credentials/proxy settings never passed into page content scripts. Review the content-script config sync for sensitive fields.
- Intent handling: explicit components where possible; validate widget/shortcut extras and URL schemes; avoid exported components unless required. Use immutable PendingIntent flags.
- Downloads: sanitize filenames, prevent path traversal outside intended directories, avoid executing downloaded files automatically. If APK download is ever supported, warning + user action only (and likely out of scope).
- Dependency review: check yt-dlp/Ketch/VLC/Gecko versions and update policy, pinned versions, licenses and network endpoints. Record in About/licenses.
- No certificate bypasses, no "trust all" TLS, no disabled hostname verification for proxies/test connections.

### 11.5 Copy and policy review

- Review `QUERY_ALL_PACKAGES`, `REQUEST_INSTALL_PACKAGES`, notification and foreground-service use against the chosen store's current policies before submitting. Some features may need removal for Play distribution.
- Review media downloading copy and integrations for terms-of-service and copyright compliance. Keep the user-facing notice; do not encourage unauthorized downloading.
- Extension ad-blocking claims must describe actual rule limits. A marketing phrase "Brave-style" is both trademark-adjacent and technically misleading; retire it.

---

## 12. Performance Budgets

These are target budgets to measure after baseline, not measured results from the static audit.

| Area | Budget / target | Verification |
|---|---|---|
| Cold start to first usable Browse frame | <= 2.5s p50 / <= 3.0s p90 on a defined mid-range reference device, excluding OS setup screens; no permission/tour blocking | Macrobenchmark or equivalent instrumentation; compare against current baseline |
| Destination switch (Browse -> Library -> Browse) | Visual response <= 150ms; Gecko tab is not reloaded; no duplicate scan if data is fresh | Frame timing + log/instrumentation test |
| Sheet open/close | <= 200ms response; no full-page recomposition; first frame shows title | Macrobenchmark/Compose tooling |
| Lists | Smooth scrolling with 200+ items, lazy composition, stable keys; no jank spikes from image decode or scan on main thread | Baseline profile + device profiling |
| Browser memory/session lifecycle | No unbounded Gecko session duplication across tab/destination changes; closed tabs release sessions | LeakCanary/manual heap review |
| Video/audio lifecycle | VLC player releases on route exit; no duplicate players after 20 open/close cycles; audio focus behaves | Device tests + memory/log checks |
| Media scanning | Runs off main thread; cached results invalidated on explicit Rescan or observed changes; no scan at every recomposition | Profiler, API tests |
| Animations/background | No continuous heavy blur/animation under normal scrolling; reduce motion disables decorative loops; gradient decoration not drawn over hidden pages | Profiler |
| Battery/background | No periodic polling beyond justified widget refresh and active tasks; downloads/playback only foreground service as needed; process survives Doze per feature contract | Battery Historian/Doze tests |
| Stats updates | Throttled/aggregated updates; widget writes not per blocked request; no wakeups for stats | Code review + battery trace |
| APK footprint | Track size delta per phase; avoid adding unused icon packs/fonts/large media assets; report in release notes | Build size diff |

Implementation tactics: lazy route/controller initialization, no permission prompts or scans on startup, cached data with explicit refresh, reduce recomposition by state slicing, pre-size placeholders for empty states, load favicons/thumbnails with bounded caches, avoid expensive blur on low-end devices, and keep debug logging behind a flag. Do not sacrifice truthfulness for micro-optimizations (for example, removing reload-needed feedback).
---

## 13. Delivery Roadmap

Phases are ordered by risk and dependency, not by calendar time. Phase 0 is non-negotiable before any beta. Optional items marked conditional are hidden behind the capability registry until their exit criteria are met; the release does not wait for every conditional feature.

### Phase 0 - Truth, build and security gate

**Purpose:** make the baseline buildable and stop the product from making false promises.

Work:

1. Add a reproducible Gradle wrapper and a clean build/CI command set. Resolve `RabbitClonerScreen.kt:100` (`loadInstalledPhoneApps` vs available `queryLaunchableApps`) or remove that screen path. Confirm `assembleDebug` produces an installable APK from a clean checkout.
2. Create the capability registry skeleton and inventory every feature/toggle against the Truthfulness Matrix. Add a release check that flags `Stable` entries without linked verification.
3. Immediately remove or hide misleading claims/controls: fingerprint protection, split-screen, 5-band equalizer, unverified gesture/aspect claims, "verified VPN nodes", "permanently isolated", forced profile/pinning promises in first-run copy.
4. Make stats honest: label estimated values, remove toggle-based HTTPS increments, and decide dedup source for blocked counts. Do not present numeric data/time saved without a documented estimate label.
5. Foreground security/privacy hygiene: stop requesting notification permission on startup; remove unused broad permissions where safe (sensitive package query, install packages until updater exists, unused sensors/boot); encrypt or clear stored proxy credentials. Disable default/public proxy recommendations unless explicitly accepted with warning.
6. Replace blocking first-run tour with truthful, optional onboarding. Retain legacy completed-tour state; introduce a new onboarding version key.

Exit criteria:

- Clean `assembleDebug` succeeds on CI with wrapper committed; lint completes with no new blockers; baseline unit tests run.
- No first-run permission prompt and no false feature claim in any visible string.
- Clear-text proxy credentials are migrated/removed; public proxy nodes are not auto-connected or labelled verified.
- The capability registry is consumed by onboarding/tour and at least the hide/disable states for unsupported features.
- Product review signs a one-page truth ledger matching Section 5.

### Phase 1 - Design system, shell and onboarding

**Purpose:** replace fragmented shells with a stable four-destination experience and a real component language.

Work:

- Implement semantic color/type/shape/motion tokens, light/dark/AMOLED and accent presets; retokenize shared components rather than styling each screen separately.
- Build the suite shell: Browse, Library, Apps, More destinations, bottom navigation, typed routes, adaptive insets, route state preservation, and back rules from Section 8.
- Build core components: top row, omnibox shell, sheet container, buttons, rows, badges, dialogs, progress, empty/loading/error states, snackbar host.
- Retire the old suite switcher and duplicate VLC workspace entry. Decide the final route for Quick Notes and de-scaffold it into More > Notes.
- Implement truthful onboarding and Help > How Rabbit works. Add appearance/accessibility settings groundwork (theme, motion) with live preview.
- Incrementally extract `BrowserScreen` pieces (even if not all redesigned yet) and establish controller boundaries so later phases do not expand the monolith.

Exit criteria:

- User can switch among all four destinations without recreating the browser tab or losing selected destination state.
- Navigation tests cover back behavior from a sheet, tab, player/standalone route, and root destinations. Process recreation restores destination/route IDs or falls back safely.
- Component gallery/previews or screenshot tests cover tokens in light/dark and large text. No hard-coded one-off primary colors in new code.
- Onboarding contains only capabilities present in the registry; no auto-tour overlays a tab.

### Phase 2 - Browse, tabs and privacy

**Purpose:** deliver the primary browsing loop and honest privacy controls.

Work:

- New Home with editable speed dial (data model + add/edit/reorder/remove/reset), private-mode banner, real empty state, wallpaper only where legible.
- New BrowserTopRow/Omnibox, focus/suggestions/search-engine switch, loading/stop/reload, error page actions, scroll compact behavior if implemented.
- Full-screen tab overview with private grouping and confirm/undo rules; find-in-page bar; History and Bookmarks routes with search and delete scopes.
- Page menu and limited Privacy sheet. Bind each switch to real state. Label Reader/Ad cleanup/Hide Shorts as beta and background play experimental. Remove fingerprint.
- Stats source cleanup: deduplicate or choose one source; explain estimate; separate reset stats from clear browsing data. Add per-site granularity only if actually implemented.
- Implement a verified data-clear service for each category offered; if categories cannot be separated, present one clearly itemized combined clear rather than fake checkboxes.
- Decide URL-bar style naming/behavior: either implement true overlay floating pill or call it Rounded/Pill.

Exit criteria:

- Automated UI tests cover search/URL open, tab create/switch/close, find, reader toggle, shield toggle, history/bookmark, and clear data.
- Manual device tests pass on API 26 and target API for omnibox keyboard, insets, orientation and error page.
- No privacy control claims beyond registry; blocked count has one defined source; HTTPS toggle changes zero stats.
- Screen reader and 200% font checks pass for Browse root, tab overview and privacy sheet.

### Phase 3 - Library: media, playback, downloads and playlists

**Purpose:** make music, video and saved media truthful, permission-aware and end-to-end usable.

Work:

- Build permission coordinator UI for audio/video; add contextual rationale, picker fallback, permanent-denial Settings route and re-check on resume. Remove any scan dependence on undeclared permissions.
- Music: library states, real tabs based on available metadata, stable queue/player controller, media session/foreground service, notification actions, sleep timer countdown. Hide equalizer/speed/shuffle/repeat/favourite unless implemented and persisted. Replace `isPlaying` duplication with observed playback state.
- Video: local list + Open URL, libVLC player contract, real aspect ratios, full lock/unlock, accessible seek, buffering/error states, manual PiP and verified auto-PiP. Implement gestures only if they can be made accessible and device-tested; otherwise remove from copy. Remove old VLC workspace.
- Downloads: persistent task state machine, progress rows, real pause/resume availability, retry/cancel/remove contracts, permissions, notifications and completion handling. Clarify record vs file deletion.
- Playlists: CRUD UI, import preview and bulk selection; smart rules and auto-add only if fully evaluated/explained; open-link versus play semantics. Provide YouTube terms/copyright notice.
- Integrate notification channels and task IDs; test background/Doze and process death.

Exit criteria:

- First-time Music/Video access never crashes on denial; permission grant, denial and permanent denial all have tests.
- Audio playback survives screen rotation and (if claimed) backgrounding via the service; notification controls work; timer stops playback as specified.
- Video aspect, lock, PiP and listed gestures each have a passing device test or are hidden. VLC instance count returns to zero after exit.
- Downloads persist across destination switches and app restart where promised; cancel/retry map to real engine behavior. Playlist import preview accurately reflects selected items.
- No equalizer, five-band, fake speed/time or gesture copy remains unless backed by tests.

### Phase 4 - Apps, Profiles, Network, Updates and Widgets

**Purpose:** finish the surrounding suite features and external entry points, with optional capabilities gated.

Workstream A - Network:

- Rename UI to Proxy; implement validated type/host/port/options, encrypted credentials, apply/error states and test-through-proxy diagnostic. Remove auto-selected public nodes; warning on advanced import.
- Separate WireGuard card/flow only if import + VpnService + notification/status tests are approved. Otherwise hide all WireGuard UI/claims; keep backend behind flag.
- Widget network state uses real controller state and correct label.

Workstream B - Apps and Profiles:

- Web apps CRUD + standalone mode + truthful "shortcut" explanation and deploy-tested intent handling.
- Web containers CRUD with separate context deletion and truthful labelling. Do not claim native cloning.
- Phone-app listing: resolve compilation and permission/policy decision. Prefer removing `QUERY_ALL_PACKAGES` feature and label. If retained, implement narrow query/permission UX and "find web version".
- Profiles only if full create/switch/delete/clear and session behavior pass; otherwise no profile UI in v7.0 and remove profile claims. This is a release gate, not an optional half-screen.
- Custom platform and smart-playlist capability: only expose if the management flows from Section 9 exist and pass; otherwise hide and keep code internal.

Workstream C - Updates and system surfaces:

- Implement secure updater only if distribution requires; otherwise provide release-page link or remove. Remove install permission if no updater.
- Widget intent router for focus/new private/open app; cold/warm launch tests. Widget labels/stats estimate/update age corrected. Network widget uses real state or launches Network.
- Shortcut creation/standalone intents validated (safe URLs, deep link failures). Notes edit/undo polish.
- Notifications: lazy channels, contextual permission, stable IDs, foreground service types. No secrets/URLs with tokens.

Exit criteria:

- Proxy credentials are not found in plaintext prefs/logs/state exports; proxy form handles failure without losing last known good config.
- Web app, container, shortcut and widget actions pass cold-start tests. Container deletion clears only its own context (verified with two containers and a shared profile scenario).
- Profiles across all promises are either complete and tested or absent from UI/tour.
- Update action installs only a verified signed package or is absent.
- No feature on the Truthfulness Matrix contradicts its status label.

### Phase 5 - Hardening, beta and release

**Purpose:** validate accessibility, security, performance and content across the matrix.

Work:

- Run automated test suites, lint, dependency/manifest audit, screenshot/semantics checks, macrobenchmarks on reference devices.
- Perform manual device/OEM matrix, permission-denial flows, Doze/background, rotation, process death, PiP, external intents, file picker edge cases, fullscreen gestures and large-font/RTL.
- Security review: credentials, extension messaging, intent exposure, updater, TLS/cleartext config, exported components, WebApp URL validation, backups, logs/crash output.
- Accessibility audit with TalkBack and Switch Access; fix focus order, content descriptions, contrast, target sizes and live region noise. Test all accent presets in Light/Dark/AMOLED.
- Copy audit: every badge/status/estimate and onboarding line checked against registry. Review store privacy disclosures and permissions.
- Internal dogfood/beta with feedback focused on trust, navigation recovery and failures; triage before stable.

Exit criteria (release gates):

- Every gate in Section 15 passes or has a signed, limited-scope exception that hides the affected capability.
- No Blocker finding remains open. High findings either resolved or their feature absent from release UI.
- Go/no-go review signs the truth ledger, accessibility checklist, security checklist, and store-policy review.

### Release packaging

The v7.0 target is deliberately honest rather than feature-maximal:

- **Stable candidate:** Browse shell, tabs, history, bookmarks, find, private tabs, search switching, appearance basics, Quick Notes after polish.
- **Beta candidate:** shields (static list + Gecko protection), reader view, downloads, local music/video, web apps/containers, sleep timer, widgets without unimplemented actions.
- **Experimental:** proxy, background media only if wired, block Shorts/background play (if retained).
- **Conditional:** Profiles, WireGuard VPN, phone-app web lookup, updater, self-update, split-screen, equalizer, video gestures, auto-PiP (manual PiP remains beta if verified).
- **Removed claims:** fingerprint protection, native app cloning, verified free VPN nodes, five-band hardware equalizer, pinned sites without editable speed dial.

Roadmap ownership: one accountable product/UX owner for copy and registry, one Android lead for navigation/state refactor, feature owners for media/network/apps, one QA owner for matrix automation, and a security reviewer for Phase 0/4/5 gates. Avoid parallel feature restyling in `BrowserScreen.kt` unless changes are isolated to extracted components.
---

## 14. File-Level Work Map

Paths below are relative to the project root. "Proposed" paths are targets, not current files. This table supports implementation planning only; no edits are part of this document.

| Current area/files | Planned change | Phase |
|---|---|---|
| `gradlew`, `gradlew.bat`, `gradle/wrapper/...` (missing) | Commit Gradle wrapper, reproducible toolchain, CI build/lint/test commands. | 0 |
| `app/src/main/java/.../ui/cloner/RabbitClonerScreen.kt` | Resolve `loadInstalledPhoneApps`; redesign as Web apps/Web containers. Remove native-clone phrasing. | 0, 4 |
| `app/src/main/java/.../ui/tour/FeatureTourOverlay.kt` | Retire forced overlay or turn into optional walkthrough; all copy from registry. | 0, 1 |
| `app/src/main/java/.../ui/BrowserScreen.kt` | Extract paths to routes/components; remove 14-sheet enumeration; progressively delete old sheet code after replacement. | 1-3 |
| `app/src/main/java/.../browser/BrowserViewModel.kt` | Split tab/privacy/library/download concerns behind facade; remove UI/state overlap; correct HTTPS/stat/proxy toggles. | 0-4 |
| `app/src/main/java/.../MainActivity.kt` | Remove startup notification prompt; add intent/widget router; connect PiP eligibility to real playback state. | 0, 3, 4 |
| `app/src/main/java/.../ui/RabbitHome.kt` | Data-driven editable speed dial, new empty states, legibility over wallpaper; no fixed sites. | 2 |
| `app/src/main/java/.../ui/theme/Theme.kt` and `.../data/AppearanceStore.kt` | Expand to semantic tokens/themes/AMOLED/motion; accurate URL bar naming; preview/reset; preserve prefs. | 1 |
| Proposed `ui/designsystem/` | Token definitions and reusable components listed in Section 7. | 1 |
| Proposed `ui/shell/` and route/navigation files | Suite shell, four destinations, bottom nav, back rules, route state preservation. | 1 |
| Proposed `ui/browser/` | Home, omnibox/top row, page viewport, tabs, find, history/bookmarks, privacy sheet/menu. | 1-2 |
| Proposed `ui/library/` | Library root, Music, player, Video, Downloads, Playlists. | 3 |
| Proposed `ui/apps/` and `ui/more/` | Apps destination; Network/Proxy, Notes, Settings pages, About. | 1, 4 |
| Proposed `core/capability/` | Capability registry, status types, release truth checks. | 0 |
| `.../ui/music/RabbitMusicScreen.kt`, `.../media/MediaPlaybackService.kt` | Single playback controller/service binding, permission UX, real controls, timer, media notification; strip fake equalizer/speed/claims. | 3 |
| `.../ui/video/RabbitVideoScreen.kt`, VLC engine/workspace code | One player route, real aspect/scale, lock, gestures (optional), PiP state, errors, remove separate VLC shell. | 1, 3 |
| `.../util/MediaDownloadEngine.kt`, `YouTubeStreamExtractor.kt`, `RabbitStorage.kt`, `DownloadHelper.kt`, `KetchDownloadBridge.kt` | Persistent task state/IDs, real pause/cancel/retry, progress throttling, completion verification, playlist preview, legal notice, output path clarity. | 3 |
| Playlist store/view-model paths (`Playlist...`) | Full CRUD/rules UI only if implemented; import preview, queue/play semantics, storage model. | 3-4 |
| `.../data/StatsStore.kt` and privacy toggle code in browser VM/extension | Dedup source, remove toggle increment, mark legacy estimates, reset separation, formula explanation. | 0, 2 |
| `app/src/main/assets/extensions/universal_shield/background.js`, `content.js` | Read-only truth audit; ensure only config flags actually implemented are exposed. Sync no secrets. Label limitations. No fake fingerprint UI. | 0, 2 |
| `.../core/vpn/RabbitVpnManager.kt`, `.../data/ProxyConfig.kt`, `FreeProxyFetcher.kt`, proxy store | Separate proxy/WireGuard presentation and state; encrypt credentials; host/port/auth validation; disable unvetted lists default; secret redaction. | 0, 4 |
| `.../util/AppUpdater.kt` and update UI | Secure signed updater or remove install/update status UI and `REQUEST_INSTALL_PACKAGES`. | 0, 4 |
| `.../widget/RabbitQuickWidget.kt`, other widget receiver/state files | Intent router, accurate labels/estimate/age, no secrets, cold-start tests. | 4 |
| `.../util/ShortcutHelper.kt` and standalone/PWA intent paths | Validate extras/URLs, explicit standalone route, default back stack, safe shortcuts. | 2, 4 |
| `.../core/permissions/PermissionManager.kt` and new permission rationale UI | Contextual permissions, picker fallbacks, settings deep link, media access before scans, notification on task need. | 0, 3 |
| `embedded_app/src/main/java/.../EmbeddedAppEntry.kt` (or moved to app feature) | Rename Quick Notes, remove scaffold copy, add edit/undo, route under More. | 1 |
| `app/src/main/AndroidManifest.xml` | Minimize permissions/components; configure services/types; remove cleartext for non-browser clients after review; intent/filter validation. | 0, 4 |
| `app/src/main/res/values/strings.xml` (and new locales as scoped) | Centralize user copy, retire false phrases, content descriptions, grammatical placeholders; no hard-coded text in composables for new work. | 0-5 |
| `RECOVERY_NOTES.md` | Update only if implementation status changes; keep provenance clear for future audits. | Post-implementation |
| New `app/src/test/...`, `app/src/androidTest/...` | Unit, state-machine, UI navigation, semantics, screenshot, permission-denial, security and regression tests mapped to F-IDs. | 0-5 |

Dependency note: adding navigation, encryption or benchmarking libraries is an implementation decision requiring version compatibility with Kotlin 2.3/AGP 8.9.1 and review. Prefer platform/Compose capabilities when sufficient; avoid duplicate navigation or storage frameworks.

---

## 15. QA and Release Gates

### 15.1 Test layers

| Layer | What it proves | Examples |
|---|---|---|
| Unit / reducer tests | State machines, validation, copy registry and calculations are correct | Download transitions; URL/proxy validation; no stats increment on toggle; registry hides Unavailable; unknown route fallback |
| Integration / controller tests | Real store/engine calls align with UI intent | Clear data removes only selected categories; profile/container deletion scopes; notification ID uniqueness; secure credential migration |
| Compose UI tests | User can complete flows and accessibility semantics exist | Onboarding skip; Add speed dial; omnibox search; tab overflow; privacy sheet; permission rationale; download retry; widget router if hosted |
| Instrumentation / device tests | OS boundaries work | Runtime permissions API 26-36; file picker; Gecko page; VLC audio/video; PiP; foreground service; process death; standalone/PWA intent |
| Screenshot / visual regression | Themes and layouts remain stable | Every destination, settings page, key sheet/dialog, empty/error/loading, light/dark/AMOLED, each accent, 200% font, RTL pseudo-locale |
| Manual exploratory and accessibility | Human usability and assistive tech quality | TalkBack, Switch Access, D-pad/keyboard, gestures, contrast, touch targets, focus order |
| Security / policy review | No secret/log exposure and store compliance | Plaintext scan, redaction, exported components, updater signature tests, permissions manifest diff, dependency/license check |

### 15.2 Required test cases mapped to risks

- **Truth:** test/contract asserts every `Unavailable` feature is absent; every Beta/Experimental badge appears wherever copy references it; no banned phrases ("Brave-level", "verified proxy nodes", "hardware equalizer", "fingerprint blocked") exist in release strings/help/onboarding unless the feature was promoted with evidence.
- **Stats:** blocked requests counted from one source; extension+Gecko duplicate event does not double count; toggling HTTPS-only adds zero; estimates carry visible label; reset stats leaves history/cookies intact.
- **Permissions:** deny notification -> download continues in-app and prompt does not repeat on startup; deny media -> empty state with rationale/settings; grant after denial -> list refreshes on resume; Android 13+ audio/video permissions vs older storage permissions.
- **Proxy:** invalid host/port blocked; Apply failure preserves last good config; password absent from prefs dump/logcat/widget state/state bundles; public proxy not enabled/labelled verified; proxy test uses proxy; WireGuard UI absent when gated.
- **Tabs/navigation:** deep history back; process death restore; tab state survives destination switch; sheet close returns focus; standalone route hides suite nav and returns correctly; invalid shortcut URL fails safely.
- **Cloner/containers:** two containers for same service do not share cookies; shared-profile container follows profile; deleting one container leaves the other/profile intact; labels state separate storage/shared login accurately.
- **Media:** scan with permission denied, empty library, many files, non-ASCII/long filenames; audio focus interruption/headphone unplug; rotation during playback; service notification actions; sleep timer expiry; video local/network/corrupt file/buffering; aspect changes geometry; lock covers all overlays; manual PiP and return; no leaked player after 20 cycles.
- **Downloads/playlists:** concurrent tasks have distinct notification IDs; cancel actually cancels process; retry recovers; output missing is not marked completed; record removal keeps file; file deletion requires confirmation; playlist preview excludes/deselects items correctly; rights notice present.
- **Settings/data:** each clear category removes exactly its store and confirms scope; appearance reset does not clear privacy data; theme persists; clearing data does not delete downloads unless stated; migration from legacy prefs preserves bookmarks/history.
- **Widgets/shortcuts:** action completes from killed process and warm process; "new private" opens private tab not normal; widget network state reflects off/on/error; stale stats show age/estimate.
- **Update:** if present, tampered file/hash/signature mismatch aborts with clear error; cancel/no permission path works; if absent, no update/install UI or permission.
- **Input safety:** malicious URLs, `javascript:`/`file:`/`intent:` inputs, path traversal in filenames, overly long proxy host, Unicode control chars in names/notes handled safely.
- **RTL/large text:** primary tasks do not clip; directional icons mirror; numeric timer/progress reads sensibly.
- **Performance:** cold start, destination switch, open large library, download list updates, video lifecycle budgets from Section 12.
### 15.3 Device and environment matrix

| Dimension | Minimum coverage |
|---|---|
| Android API | 26 (minSdk), 28/29 (storage transition), 33 (notification/media permissions), 35/36 (edge-to-edge, foreground-service rules) |
| Skin/OEM | At least one Google/Pixel-like reference plus one OEM with aggressive background/storage behavior (e.g., Samsung or Xiaomi) if available |
| Form factor | Phone portrait/landscape, small-height phone, tablet/foldable width if targeting them; multi-window/split-screen OS behavior for browser |
| Input | Touch, TalkBack, Switch Access, hardware keyboard/D-pad where feasible, RTL pseudo-locale, 200% font |
| Network | Offline, slow/high-latency, captive-portal-like failures, proxy unavailable, stream interrupted |
| Storage | Fresh install, upgrade from 6.1 data, low storage, permission denied/permanently denied, files removed externally |
| Lifecycle | Rotation, background/foreground, process death/recreation, PiP enter/exit, notification action launch, widget cold launch |

### 15.4 Automated checks and CI gates

- Clean build (`assembleDebug`/release candidate), `lintDebug`/lint release, unit tests, instrumentation tests on emulator API(s), screenshot verification, dependency/license report, manifest permission diff, string/truth-lint script, secret grep (no passwords/tokens in logs or source).
- Add a CI artifact containing test results and built APK checksums. A failing blocker truth test stops the release branch.
- Version-control baseline screenshots after Phase 1 to detect unintended visual regression; update intentionally with review.

### 15.5 Release gate checklist

1. **Build:** clean checkout builds reproducibly with wrapper; no compile errors; CI green on designated branches.
2. **Blocker findings:** all closed; High findings resolved or feature hidden with registry status `Unavailable`.
3. **Truth ledger:** every visible claim, badge and setting mapped to a tested capability; no banned wording; estimates labelled.
4. **Permissions:** manifest diff reviewed; rationale/settings flows tested; startup has no surprise prompt; broad permissions removed or approved.
5. **Security:** proxy secrets encrypted/redacted; update verified or removed; intent/exported components reviewed; cleartext scope reviewed; extension messaging no secret leakage.
6. **Privacy/data:** clear categories accurate; private-mode copy matches behavior; no unannounced telemetry; backup policy maintained.
7. **Media/downloads:** permission denial, errors, rotation, service/notification, cancellation/retry and PiP/lock tests pass.
8. **Navigation:** four-destination flow, nav selected states, deep links, shortcuts/widgets, back/process death pass.
9. **Accessibility:** TalkBack/Switch Access walkthrough of primary flows; 200% text; contrast across presets; reduced motion; 48dp targets; content descriptions.
10. **Performance:** budgets measured and recorded; no regression beyond agreed threshold; no memory/session leaks in repeated flows.
11. **Store/policy:** permissions, media downloading and user-data disclosures reviewed for chosen distribution channel; licenses included in About.
12. **Go/no-go:** signed by product/UX, Android lead, QA and security reviewer. Conditional features failing gates are disabled at build time, not shipped as fake toggles.

---

## 16. Risks, Assumptions and Open Decisions

### 16.1 Risks and mitigations

| Risk | Likelihood/impact | Mitigation |
|---|---|---|
| Refactoring monolith breaks Gecko tab/PiP behavior | Medium / High | Extract UI/components first with characterization tests; keep session holder stable; migrate one route at a time; no big-bang rewrite. |
| Removing overclaims disappoints existing users | Medium / Medium | Explain "what changed in v7" truthfully in optional What's new/Help; preserve real functionality; status badges frame beta honestly. |
| Permission simplification breaks local media availability | High / Medium | Test scoped storage on API 26-36; offer picker fallback; never rely on undeclared runtime permissions; adjust copy if library is picker-based. |
| Public proxies create legal/security exposure | High / High | Default off, explicit risk warning, no auto-connect/credit reuse, preferably remove public list recommendations; encrypted credentials; clear scope. |
| Self-update introduces supply-chain risk | Medium / High | Signed/hash-verified updater or remove; no `REQUEST_INSTALL_PACKAGES` otherwise. |
| Profiles/containers cause data leakage or orphaned contexts | Medium / High | Complete lifecycle tests; scoped deletion; no profiles UI until complete; explicit shared-profile labels. |
| Store policy rejects package enumeration/install permissions | Medium / High | Choose distribution channel early; remove phone-app listing and self-update on Play; minimize manifest; review merged manifest. |
| Media downloading raises site-terms/copyright concerns | Medium / Medium | Preserve rights notice, do not market as bypassing protections, review integrations/terms, no DRM circumvention. |
| Deadlines push teams to leave misleading stubs visible | High / High | Capability registry and release gates; unsupported features hidden by default; phase exit criteria non-negotiable. |
| Widgets/intents regress on cold start | Medium / Medium | Single intent router, explicit extras validation, cold/warm launch tests. |
| Large text/theme combinations break layouts | Medium / Medium | Build components with adaptive height/insets; screenshot + manual 200% tests before release. |
| Third-party dependencies update unexpectedly | Medium / Medium | Pin versions, lockfiles/dependency verification, license report, deliberate update cadence. |

### 16.2 Assumptions

- v7 remains an Android app with the existing GeckoView/libVLC/yt-dlp/Ketch backends; this plan does not replace them.
- The project will be made reproducibly buildable before feature UI work is accepted.
- No remote services are being launched as part of this plan; all claims concern on-device behavior.
- Calendar estimates and team sizes are intentionally not asserted; sequencing follows dependencies and gates.
- Any new dependency requires compatibility and security review; the design system can use existing Compose/Material foundations.

### 16.3 Open decisions to confirm before or at Phase 0 kickoff

| Decision | Recommended default | Why it matters |
|---|---|---|
| Distribution channel(s): Google Play, direct APK, both? | Decide before Phase 4; if Play, remove broad package/install permissions and rely on store updates or a simple release link. | Drives permission strategy, update architecture and policy review. |
| Keep phone-app scanning? | Remove for v7.0 unless a narrow, policy-compliant user-selected flow is approved. | Resolves compile blocker and `QUERY_ALL_PACKAGES` risk; feature was never true native cloning. |
| Are Profiles required for v7.0? | Only ship complete end-to-end Profiles; otherwise hide UI and claims. Treat as conditional, not half-shipped. | Large data-boundary surface; tour currently overpromises. |
| Is WireGuard in v7.0? | Keep hidden unless complete import/connect/status/permission flow passes testing; proxy remains experimental. | Avoids VPN/proxy confusion and security claims. |
| Self-update? | Prefer store updates or release-page link for v7.0; build signed updater only if direct distribution requires. | High-risk privileged feature requiring dedicated design/testing. |
| Media permissions approach | Contextual `READ_MEDIA_AUDIO`/`READ_MEDIA_VIDEO` with rationale plus document picker fallback; evaluate Photo Picker where applicable. | Required for "offline media built in" to function on modern Android. |
| Background music / auto-PiP in v7.0? | Only after service/state contract and tests pass; otherwise label limited beta or omit claims. | Current UI/reality mismatch; OS restrictions matter. |
| Video gestures and equalizer in v7.0? | Defer to post-v7 or opt-in beta after accessible implementation and device tests. | Unsupported claims are a trust blocker; gestures need alternatives. |
| Brand direction "Quiet Burrow" / exact color values | Treat as starting direction; validate brand preference and contrast before tokens are frozen. | Token details are cheap to change before broad restyling, costly after. |
| Keep Notes as embedded module or move into app? | Keep functional behavior but present as More > Quick Notes; move into app module when convenient. | Avoids scaffold shell and redundant navigation. |
| Clear-data granularity and stats migration | Implement only categories independently verifiable; mark legacy estimates and remove toggle-derived upgrades. | Prevents user data loss and false privacy reporting. |

If no further clarification is provided, implementation should follow the recommended defaults above, with any undecided conditional feature disabled and absent from user-facing copy until its release gate passes.