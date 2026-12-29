// Static ad/tracker host filter (beta), YouTube response cleaner, media sniffer & proxy router
let shieldEnabled = true;
let fingerprintProtection = true;
let backgroundPlayEnabled = true;
let blockShorts = true;
let proxyConfig = {
  enabled: false,
  type: "http",
  host: "",
  port: 8080,
  username: "",
  password: "",
  targetDomains: ""
};

const port = browser.runtime.connectNative("universal_shield_bridge");
port.onMessage.addListener((msg) => {
  if (!msg || typeof msg !== "object") return;
  if (typeof msg.shieldEnabled === "boolean") shieldEnabled = msg.shieldEnabled;
  if (typeof msg.fingerprintProtection === "boolean") fingerprintProtection = msg.fingerprintProtection;
  if (typeof msg.backgroundPlayEnabled === "boolean") backgroundPlayEnabled = msg.backgroundPlayEnabled;
  if (typeof msg.blockShorts === "boolean") blockShorts = msg.blockShorts;

  if (msg.type === "media_control") {
    broadcastToActiveTabs({ type: "media_control", playbackRate: msg.playbackRate, loop: msg.loop });
    return;
  }
  if (msg.type === "toggle_reader_mode") {
    broadcastToActiveTabs({ type: "toggle_reader_mode", enabled: msg.enabled });
    return;
  }

  if (msg.proxy && typeof msg.proxy === "object") {
    proxyConfig = {
      enabled: Boolean(msg.proxy.enabled),
      type: msg.proxy.type || "http",
      host: String(msg.proxy.host || "").trim(),
      port: Number(msg.proxy.port) || 8080,
      username: String(msg.proxy.username || ""),
      password: String(msg.proxy.password || ""),
      targetDomains: String(msg.proxy.targetDomains || "").trim()
    };
  }
});

function broadcastToActiveTabs(payload) {
  if (!browser.tabs || !browser.tabs.query) return;
  browser.tabs.query({}).then((tabs) => {
    tabs.forEach((t) => browser.tabs.sendMessage(t.id, payload).catch(() => {}));
  }).catch(() => {});
}

browser.runtime.onMessage.addListener((msg) => {
  if (msg && msg.type === "media_detected" && msg.url) {
    try {
      port.postMessage({
        type: "media_detected",
        url: msg.url,
        mimeType: msg.mimeType || "video/mp4",
        title: msg.title || ""
      });
    } catch (_) {}
  } else if (msg && msg.type === "query_config") {
    return Promise.resolve({ backgroundPlayEnabled, blockShorts, shieldEnabled });
  } else if (msg && msg.type === "query_bg_play") {
    return Promise.resolve({ backgroundPlayEnabled });
  }
});

// 1. Static finite ad/tracker domain blocklist (beta - not a full EasyList/AdGuard subscription)
const BLOCKED_HOSTS = [
  "doubleclick.net", "googlesyndication.com", "googleadservices.com", "adservice.google.com",
  "pagead2.googlesyndication.com", "tpc.googlesyndication.com", "google-analytics.com",
  "googletagmanager.com", "googletagservices.com", "ssl.google-analytics.com",
  "adnxs.com", "adsrvr.org", "amazon-adsystem.com", "aax.amazon-adsystem.com",
  "taboola.com", "outbrain.com", "criteo.com", "criteo.net", "pubmatic.com",
  "rubiconproject.com", "openx.net", "scorecardresearch.com", "moatads.com",
  "popads.net", "popcash.net", "propellerads.com", "exoclick.com", "juicyads.com",
  "trafficjunky.net", "hotjar.com", "mixpanel.com", "segment.io", "segment.com",
  "fullstory.com", "amplitude.com", "branch.io", "appsflyer.com", "adjust.com",
  "kochava.com", "quantserve.com", "chartbeat.com", "newrelic.com", "nr-data.net",
  "sentry.io", "bugsnag.com", "coinhive.com", "coin-hive.com", "cryptoloot.pro",
  "clarity.ms", "bat.bing.com", "connect.facebook.net", "pixel.facebook.com",
  "an.facebook.com", "ads-twitter.com", "analytics.twitter.com", "analytics.tiktok.com",
  "byteoversea.com", "casalemedia.com", "indexexchange.com", "smartadserver.com",
  "bidswitch.net", "33across.com", "sharethrough.com", "triplelift.com", "media.net",
  "zedo.com", "adroll.com", "rlcdn.com", "demdex.net", "omtrdc.net", "krxd.net",
  "bluekai.com", "addthis.com", "sharethis.com", "adform.net", "advertising.com",
  "appnexus.com", "bounceexchange.com", "buysellads.com", "carbonads.com",
  "clickadu.com", "connatix.com", "contextweb.com", "conversantmedia.com",
  "exponential.com", "eyeota.net", "fastclick.net", "flashtalking.com",
  "gumgum.com", "hilltopads.net", "imrworldwide.com", "inmobi.com", "inner-active.mobi",
  "innovid.com", "intentiq.com", "kargo.com", "lijit.com", "lkqd.net",
  "mathtag.com", "mediavine.com", "mgid.com", "mintegral.com", "mobfox.com",
  "monetate.net", "mopub.com", "myads.telkomsel.com", "nanigans.com", "narrativ.com",
  "nativo.com", "nexage.com", "onesignal.com", "onetrust.com", "cookielaw.org",
  "optinmonster.com", "optimizely.com", "pangle.io", "parsely.com", "permutive.com",
  "postrelease.com", "pushcrew.com", "revcontent.com",
  "rhythmone.com", "richrelevance.com", "sape.ru", "serving-sys.com", "skimresources.com",
  "smaato.net", "snapads.com", "sonobi.com", "spotxchange.com", "springserve.com",
  "stackadapt.com", "statcounter.com", "stickyadstv.com", "teads.tv", "tidaltv.com",
  "tremorhub.com", "tribalfusion.com", "turn.com", "undertone.com", "unityads.unity3d.com",
  "vungle.com", "yieldmo.com", "zemanta.com", "adcolony.com", "applovin.com"
];

const BLOCKED_SET = new Set(BLOCKED_HOSTS);
const AD_PATH_RE = /(\/pagead\/|\/ptracking|\/api\/stats\/ads|\/adserver|\/ads\/js|\/gtag\/js|\/fbevents\.js|\/analytics\.js|\/adframe|\/popunder|\/get_midroll_info)/i;
const TRACKING_PARAMS = [
  "utm_source", "utm_medium", "utm_campaign", "utm_term", "utm_content",
  "fbclid", "gclid", "dclid", "msclkid", "mc_eid", "igshid", "yclid", "_hsenc"
];

function matchBlockedDomain(urlStr) {
  try {
    const u = new URL(urlStr);
    const host = u.hostname.toLowerCase();
    if (BLOCKED_SET.has(host)) return host;
    const parts = host.split(".");
    for (let i = 1; i < parts.length - 1; i++) {
      const suffix = parts.slice(i).join(".");
      if (BLOCKED_SET.has(suffix)) return suffix;
    }
    if (AD_PATH_RE.test(u.pathname)) return host;
    return null;
  } catch (e) {
    return null;
  }
}

// Network-level YouTube JSON ad-stripper (bypasses page CSP!)
function attachYouTubeFilter(requestId) {
  if (!browser.webRequest || !browser.webRequest.filterResponseData) return;
  try {
    const filter = browser.webRequest.filterResponseData(requestId);
    const decoder = new TextDecoder("utf-8");
    const encoder = new TextEncoder();
    const chunks = [];

    filter.ondata = (event) => {
      chunks.push(decoder.decode(event.data, { stream: true }));
    };

    filter.onstop = () => {
      let text = chunks.join("") + decoder.decode();
      try {
        const data = JSON.parse(text);
        if (data && typeof data === "object") {
          if (data.adPlacements) delete data.adPlacements;
          if (data.playerAds) delete data.playerAds;
          if (data.adSlots) delete data.adSlots;
          if (data.playerResponse && typeof data.playerResponse === "object") {
            delete data.playerResponse.adPlacements;
            delete data.playerResponse.playerAds;
            delete data.playerResponse.adSlots;
          }
          text = JSON.stringify(data);
        }
      } catch (_) {}
      filter.write(encoder.encode(text));
      filter.disconnect();
    };
  } catch (_) {}
}

browser.webRequest.onBeforeRequest.addListener(
  (details) => {
    if (!shieldEnabled) return {};
    const matched = matchBlockedDomain(details.url);
    if (matched) {
      try { port.postMessage({ type: "blocked", host: matched }); } catch (_) {}
      return { cancel: true };
    }

    // Strip YouTube ads at the network response layer (CSP-proof)
    if (
      details.url.includes("youtube.com/youtubei/v1/player") ||
      details.url.includes("youtube.com/youtubei/v1/next")
    ) {
      attachYouTubeFilter(details.requestId);
    }

    // Strip tracking parameters on main_frame
    if (details.type === "main_frame") {
      try {
        const u = new URL(details.url);
        let changed = false;
        for (const p of TRACKING_PARAMS) {
          if (u.searchParams.has(p)) {
            u.searchParams.delete(p);
            changed = true;
          }
        }
        if (changed) {
          return { redirectUrl: u.toString() };
        }
      } catch (_) {}
    }
    return {};
  },
  { urls: ["<all_urls>"] },
  ["blocking"]
);

// 2. Network media sniffer
const MEDIA_EXT_RE = /\.(mp4|mp3|m4a|webm|ogg|wav|aac|flac|pdf|zip)(\?|$)/i;
browser.webRequest.onResponseStarted.addListener(
  (details) => {
    if (!details.url || details.url.startsWith("blob:")) return;
    const ctHeader = (details.responseHeaders || []).find(
      (h) => h.name && h.name.toLowerCase() === "content-type"
    );
    const mime = ctHeader ? String(ctHeader.value || "").split(";")[0].trim().toLowerCase() : "";
    const isMediaMime =
      mime.startsWith("video/") ||
      mime.startsWith("audio/") ||
      mime === "application/pdf";
    if (isMediaMime || MEDIA_EXT_RE.test(details.url)) {
      try {
        port.postMessage({
          type: "media_detected",
          url: details.url,
          mimeType: mime || "application/octet-stream",
          title: ""
        });
      } catch (_) {}
    }
  },
  { urls: ["<all_urls>"] },
  ["responseHeaders"]
);

// 3. Per-Site & Global In-App HTTP / HTTPS / SOCKS5 Proxy routing
function hostMatchesTargetList(urlStr, targetCsv) {
  if (!targetCsv || !targetCsv.trim()) return true;
  try {
    const host = new URL(urlStr).hostname.toLowerCase();
    const list = targetCsv.split(",").map((d) => d.trim().toLowerCase()).filter(Boolean);
    if (!list.length) return true;
    return list.some((d) => host === d || host.endsWith("." + d));
  } catch (_) {
    return true;
  }
}

// Proxy routing and proxy auth are owned exclusively by the dedicated rabbit_proxy WebExtension
// to avoid competing browser.proxy.onRequest listeners in GeckoView.
