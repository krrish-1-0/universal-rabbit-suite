// Cosmetic ad/shorts cleanup (beta), background play helper (experimental) & media scanner
(function () {
  "use strict";

  let bgPlayActive = true;
  let blockShortsActive = true;
  let shieldEnabled = true;
  let readerModeActive = false;

  // Apply GeckoView wrappedJSObject overrides (bypasses YouTube CSP completely!)
  function applyWrappedBackgroundPlay() {
    try {
      const w = window.wrappedJSObject || window;
      const doc = w.document || document;
      if (typeof exportFunction === "function" && window.wrappedJSObject) {
        try {
          Object.defineProperty(doc, "hidden", {
            configurable: true,
            get: exportFunction(() => (bgPlayActive ? false : false), window)
          });
          Object.defineProperty(doc, "visibilityState", {
            configurable: true,
            get: exportFunction(() => "visible", window)
          });
          doc.hasFocus = exportFunction(() => true, window);
        } catch (_) {}
      }
    } catch (_) {}
  }

  applyWrappedBackgroundPlay();

  // Capture-phase event blocker + auto-resume guard for background play
  let lastBgEvent = 0;
  const blockBgPause = (e) => {
    if (!bgPlayActive) return;
    lastBgEvent = Date.now();
    e.stopImmediatePropagation();
  };
  ["visibilitychange", "webkitvisibilitychange", "pagehide", "blur", "freeze"].forEach((evt) => {
    window.addEventListener(evt, blockBgPause, true);
    document.addEventListener(evt, blockBgPause, true);
  });

  document.addEventListener("pause", (ev) => {
    if (!bgPlayActive) return;
    const el = ev.target;
    if (el && typeof el.play === "function" && Date.now() - lastBgEvent < 1500) {
      setTimeout(() => { el.play().catch(() => {}); }, 80);
    }
  }, true);

  // Sync live config from background.js
  try {
    browser.runtime.sendMessage({ type: "query_config" }).then((res) => {
      if (res && typeof res === "object") {
        if (typeof res.shieldEnabled === "boolean") shieldEnabled = res.shieldEnabled;
        if (typeof res.backgroundPlayEnabled === "boolean") bgPlayActive = res.backgroundPlayEnabled;
        if (typeof res.blockShorts === "boolean") {
          blockShortsActive = res.blockShorts;
          syncShortsCss();
        }
      }
    }).catch(() => {});
  } catch (_) {}

  // Cosmetic Ad & Cookie Banner CSS
  const STYLE_ID = "universal-browser-shield-css";
  function injectCosmeticCss() {
    if (document.getElementById(STYLE_ID)) return;
    const style = document.createElement("style");
    style.id = STYLE_ID;
    style.textContent = `
      ins.adsbygoogle,
      iframe[id^="google_ads_iframe"],
      iframe[src*="doubleclick.net"],
      iframe[src*="googlesyndication.com"],
      div[id^="div-gpt-ad"],
      div[id^="taboola-"],
      div[class*="taboola"],
      div[id^="outbrain_widget"],
      .OUTBRAIN,
      .ad-banner,
      .ad-container,
      .ad-wrapper,
      .sponsored-content,
      .sponsored-post,
      [aria-label="Advertisement"],
      [data-ad-slot],
      ytd-promoted-sparkles-web-renderer,
      ytd-display-ad-renderer,
      ytd-ad-slot-renderer,
      ytd-in-feed-ad-layout-renderer,
      ytm-promoted-sparkles-web-renderer,
      ytm-companion-slot-renderer,
      #player-ads,
      .ytp-ad-module,
      .ytp-ad-overlay-container,
      ytd-banner-promo-renderer,
      ytd-statement-banner-renderer,
      ytd-enforcement-message-view-model,
      tp-yt-paper-dialog:has(ytd-enforcement-message-view-model),
      #onetrust-banner-sdk,
      .cc-window,
      .fc-consent-root,
      ytm-mobile-topbar-renderer .open-app-button,
      .smart-app-banner,
      #smart-app-banner,
      [class*="open-in-app"],
      [class*="OpenInApp"],
      [data-testid="app-banner"],
      [aria-label*="Open in app" i] {
        display: none !important;
      }
      html, body {
        overscroll-behavior-y: contain !important;
        -webkit-tap-highlight-color: transparent !important;
      }
    `;
    (document.head || document.documentElement).appendChild(style);
  }

  const SHORTS_STYLE_ID = "universal-browser-shorts-css";
  function syncShortsCss() {
    const existing = document.getElementById(SHORTS_STYLE_ID);
    if (!blockShortsActive) {
      if (existing) existing.remove();
      return;
    }
    if (existing) return;
    const style = document.createElement("style");
    style.id = SHORTS_STYLE_ID;
    style.textContent = `
      ytd-reel-shelf-renderer,
      ytm-reel-shelf-renderer,
      ytm-pivot-bar-item-renderer:has(a[href*="/shorts"]),
      ytd-rich-section-renderer:has(a[href*="/shorts/"]),
      a[href*="/shorts/"] {
        display: none !important;
      }
    `;
    (document.head || document.documentElement).appendChild(style);
  }

  const READER_STYLE_ID = "universal-browser-reader-css";
  function applyReaderMode(enabled) {
    readerModeActive = enabled;
    const existing = document.getElementById(READER_STYLE_ID);
    if (!enabled) {
      if (existing) existing.remove();
      return;
    }
    if (existing) return;
    const style = document.createElement("style");
    style.id = READER_STYLE_ID;
    style.textContent = `
      html, body {
        background: #0F1117 !important;
        color: #E8EAED !important;
        max-width: 720px !important;
        margin: 0 auto !important;
        padding: 16px !important;
        font-size: 17px !important;
        line-height: 1.65 !important;
      }
      nav, header, footer, aside, .sidebar, [role="banner"], [role="navigation"], [role="complementary"] {
        display: none !important;
      }
      img, video { max-width: 100% !important; height: auto !important; border-radius: 10px !important; }
      a { color: #FF8A3D !important; }
    `;
    (document.head || document.documentElement).appendChild(style);
  }

  if (document.documentElement) {
    injectCosmeticCss();
    syncShortsCss();
  } else {
    document.addEventListener("DOMContentLoaded", () => {
      injectCosmeticCss();
      syncShortsCss();
    }, { once: true });
  }

  // Lightweight YouTube Ad-Skipper & InitialPlayerResponse Stripper (scoped to #movie_player)
  if (location.hostname.includes("youtube.com")) {
    const cleanInitialPlayer = () => {
      if (!shieldEnabled) return;
      try {
        const w = window.wrappedJSObject || window;
        const pr = w.ytInitialPlayerResponse;
        if (pr && typeof pr === "object") {
          delete pr.adPlacements;
          delete pr.playerAds;
          delete pr.adSlots;
        }
      } catch (_) {}
    };

    const handlePlayerAds = () => {
      if (!shieldEnabled) return;
      const skipBtns = document.querySelectorAll(
        ".ytp-ad-skip-button, .ytp-skip-ad-button, .ytp-ad-skip-button-modern, .ytp-ad-overlay-close-button"
      );
      skipBtns.forEach((b) => b.click());
      const adShowing = document.querySelector(".ad-showing, .ad-interrupting");
      if (adShowing) {
        const vid = document.querySelector("#movie_player video, video");
        if (vid) {
          vid.muted = true;
          if (isFinite(vid.duration) && vid.duration > 0) {
            vid.currentTime = vid.duration;
          }
        }
      }
    };

    let playerObserver = null;
    let adDebounce = 0;
    const attachPlayerObserver = () => {
      cleanInitialPlayer();
      const player = document.getElementById("movie_player") || document.querySelector(".video-ads");
      if (!player || player.dataset.ubObserved === "1") return;
      player.dataset.ubObserved = "1";
      if (playerObserver) playerObserver.disconnect();
      playerObserver = new MutationObserver(() => {
        if (adDebounce) return;
        adDebounce = setTimeout(() => {
          adDebounce = 0;
          handlePlayerAds();
        }, 120);
      });
      playerObserver.observe(player, { childList: true, subtree: true, attributes: true, attributeFilter: ["class"] });
      handlePlayerAds();
    };

    cleanInitialPlayer();
    if (document.readyState === "loading") {
      document.addEventListener("DOMContentLoaded", attachPlayerObserver, { once: true });
    } else {
      attachPlayerObserver();
    }
    window.addEventListener("yt-navigate-finish", attachPlayerObserver);
  }

  // Listen for live commands from background.js
  browser.runtime.onMessage.addListener((msg) => {
    if (!msg || typeof msg !== "object") return;
    if (msg.type === "media_control") {
      document.querySelectorAll("video, audio").forEach((el) => {
        if (typeof msg.playbackRate === "number") el.playbackRate = msg.playbackRate;
        if (typeof msg.loop === "boolean") el.loop = msg.loop;
      });
    } else if (msg.type === "toggle_reader_mode") {
      applyReaderMode(Boolean(msg.enabled));
    }
  });

  // In App Mode, remove "Open in app / Get the app" interstitials so the converted
  // website behaves like a clean native app surface. Never touches OAuth providers.
  (function installAppBannerHider() {
    const STYLE_ID = "universal-rabbit-app-mode-cleanup";
    if (document.getElementById(STYLE_ID)) return;
    const style = document.createElement("style");
    style.id = STYLE_ID;
    style.textContent = `
      [class*="smart-banner"], [id*="smart-banner"],
      [class*="smartbanner"], [id*="smartbanner"],
      [class*="app-banner"], [id*="app-banner"],
      [class*="open-in-app"], [class*="openInApp"],
      [data-testid*="app-install"], [data-testid*="smart-banner"],
      .branch-banner, #branch-banner, #branch-banner-iframe,
      #onesignal-slidedown-container, .mobile-app-banner,
      [aria-label*="Open in app" i], [aria-label*="Get the app" i] {
        display: none !important;
        visibility: hidden !important;
        height: 0 !important;
        min-height: 0 !important;
      }
      html, body { overscroll-behavior-y: contain; }
    `;
    (document.head || document.documentElement).appendChild(style);
  })();

  // Scan <video> and <audio> tags for direct downloadable media
  const reported = new Set();
  function scanDomMedia() {
    const nodes = document.querySelectorAll("video, audio, source");
    nodes.forEach((el) => {
      const src = el.currentSrc || el.src;
      if (!src || src.startsWith("blob:") || reported.has(src)) return;
      reported.add(src);
      const isAudio = el.tagName === "AUDIO" || /\.(mp3|m4a|aac|ogg|wav)(\?|$)/i.test(src);
      try {
        browser.runtime.sendMessage({
          type: "media_detected",
          url: src,
          mimeType: isAudio ? "audio/mpeg" : "video/mp4",
          title: document.title || ""
        });
      } catch (_) {}
    });
  }

  setTimeout(scanDomMedia, 1500);
  setTimeout(scanDomMedia, 4500);
})();
