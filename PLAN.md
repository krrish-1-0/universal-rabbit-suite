# Universal Rabbit Suite — Phase 3 Redesign Plan (`PLAN.md`)

**Target Release:** `v9.3.0` (`versionCode = 18`) on branch `redesign/v9.3-polish`  
**Constraint:** Zero feature loss, zero new permissions, zero package/database breaking changes.

## Ranked Improvements (Highest User Benefit First)

1. **Enforce `>= 48dp` Touch Targets Across Browser Toolbar, Mini-Player & Music Controls (Priority 1 — Usability & Accessibility)**
   - Upgrade all 10 sub-48dp `IconButton` controls in `BrowserScreen.kt` (back, forward, reload/stop, shields, menu, close), `RabbitHome.kt` (mini-player play/pause, next), and `RabbitMusicScreen.kt` (previous, next) to `48.dp` (`size(48.dp)` or `sizeIn(minWidth = 48.dp, minHeight = 48.dp)`).
   - Enforce `heightIn(min = 48.dp)` on `SuiteBottomNavBar` destinations in `SuiteDestination.kt`.

2. **Add TalkBack Semantics (`Role.Tab`, `Role.Button`, `heading()`, `selected`) Across Shared Design System & Shell (Priority 2 — Screen Reader Support)**
   - `SuiteDestination.kt`: Add `role = Role.Tab` and `semantics { selected = isSelected }` to each bottom dock item.
   - `RabbitComponents.kt`: Add `role = Role.Button` and `semantics { selected = selected }` to `RabbitPressCard`, and `semantics { heading() }` to `RabbitSectionHeader` and modal/empty-state titles.

3. **Fix Light Mode Contrast & Hardcoded Color Leaks in Shared Components (Priority 3 — Light/Dark Fidelity)**
   - `RabbitComponents.kt`:
     - Replace `StatusLedDot` inactive `Color.White.copy(alpha = 0.20f)` with `MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.30f)`.
     - Make `CapabilityStatus.EXPERIMENTAL` badge Light/Dark-aware (`isDark` dark amber pill vs. light amber container with dark text).
     - Replace hardcoded `contentColor = Color(0xFF140904)` in primary CTA button with `MaterialTheme.colorScheme.onPrimary`.

4. **Bump Version & Publish Verified GitHub Release Auto-Update (Priority 4 — Distribution)**
   - Bump `app/build.gradle.kts` to `versionCode = 18`, `versionName = "9.3.0"`.
   - Run `:app:testDebugUnitTest :app:assembleDebug` and verify 0 errors & all unit tests passing.
   - Publish GitHub Release `v9.3.0` with `UniversalRabbitSuite-v9.3.0-arm64-v8a-debug.apk` and update `version.json` with exact SHA-256 and byte length so in-app `AppUpdater` auto-updates seamlessly.
