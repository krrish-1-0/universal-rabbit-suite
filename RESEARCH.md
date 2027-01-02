# Universal Rabbit Suite — Phase 2 Research (`RESEARCH.md`)

## 1. Best-in-Class Comparable Android Privacy & Utility Browsers
- **Brave, Vivaldi, Firefox (Fenix), Cromite, Soul Browser** consistently lead Android browser comparisons for combining built-in content blocking, ergonomic bottom toolbars, media/background playback, and customizable speed dials:
  - Reddit `r/androidapps` (2025 mobile browser consensus): https://www.reddit.com/r/androidapps/comments/1oiecbd/what_mobile_browser_are_you_using_in_2025/
  - Reddit `r/browsers` (best Android browser): https://www.reddit.com/r/browsers/comments/1tp0eqw/best_android_browser/
  - Reddit `r/AndroidQuestions` (mobile browser preferences): https://www.reddit.com/r/AndroidQuestions/comments/1oieb5z/what_mobile_browser_are_you_using_in_2025/
  - Reddit `r/browsers` (mobile browser trade-offs): https://www.reddit.com/r/browsers/comments/1ijo1md/so_far_what_has_been_the_best_mobile_browser/
  - Reddit `r/androidapps` (2026 mobile browser discussion): https://www.reddit.com/r/androidapps/comments/1u1dtos/what_mobile_browser_are_you_using_in_2026/

## 2. Recurring User Complaints to Avoid
- **Cramped bottom-bar icons:** Users frequently complain when back/forward/reload/shield/menu buttons in mobile browser toolbars are too small to tap reliably one-handed.
- **Broken Light Mode contrast:** Dark-first privacy browsers often leave badges, inactive indicators, and CTA text unreadable when switched to Light Mode.
- **Poor screen-reader navigation:** Custom pill navbars and section headers without `Role.Tab`, `selected`, and `heading()` semantics force TalkBack users to swipe through every control blindly.

## 3. Android Design & Accessibility Guidelines Applied
- **Material 3 Toolbars & Navigation Guidelines:** Minimum `48dp × 48dp` interactive touch targets (`minimumInteractiveComponentSize` / `sizeIn(minWidth = 48.dp, minHeight = 48.dp)`), clear active-state indicators, and semantic roles (`Role.Tab`, `Role.Button`): https://m3.material.io/components/toolbars/guidelines
- **Web-App-Builder-Skills (`accessibility-checklist.md` & `ui-ux-pro-max`):**
  - Every interactive control must meet `>= 48dp` touch target on Android.
  - Every section header must expose `heading()` semantics for TalkBack quick-jump navigation.
  - Both Light and Dark color schemes must maintain WCAG AA contrast (`>= 4.5:1` for text, `>= 3:1` for UI components) using semantic `MaterialTheme.colorScheme` tokens rather than hardcoded hex colors.
- **Google Play / Distribution Rules:** Preserve existing package name (`com.universalbrowser.app`), signing, and permissions; verify APK integrity via SHA-256 on self-hosted GitHub Releases (`version.json`).
