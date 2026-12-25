let proxyConfig = {
  enabled: false,
  type: "direct",
  host: "",
  port: 8080,
  username: "",
  password: "",
  domains: [],
  failoverNodes: []
};

let nativePort = null;
let reconnectTimer = null;
let reconnectAttempts = 0;
let consecutiveProxyErrors = 0;
let activeNodeIndex = 0;

const MAX_RECONNECT_ATTEMPTS = 8;
const MAX_CONSECUTIVE_ERRORS_BEFORE_FAILOVER = 3;

function normalizeGeckoProxyType(rawType) {
  const t = String(rawType || "direct").trim().toLowerCase();
  if (t === "socks5" || t === "socks5h" || t === "socks") return "socks";
  if (t === "socks4" || t === "socks4a") return "socks4";
  if (t === "https") return "https";
  if (t === "http") return "http";
  return "direct";
}

function parseDomains(domainsVal, targetDomainsStr) {
  if (Array.isArray(domainsVal) && domainsVal.length > 0) {
    return domainsVal
      .map((d) => String(d || "").trim().toLowerCase())
      .filter(Boolean);
  }
  if (typeof targetDomainsStr === "string" && targetDomainsStr.trim().length > 0) {
    return targetDomainsStr
      .split(",")
      .map((d) => d.trim().toLowerCase())
      .filter(Boolean);
  }
  return [];
}

function isLocalOrInternalUrl(urlStr) {
  if (!urlStr) return true;
  try {
    const u = new URL(urlStr);
    if (u.protocol !== "http:" && u.protocol !== "https:" && u.protocol !== "ws:" && u.protocol !== "wss:") {
      return true;
    }
    const h = u.hostname.toLowerCase();
    if (
      h === "localhost" ||
      h === "127.0.0.1" ||
      h === "::1" ||
      h === "[::1]" ||
      h.endsWith(".local")
    ) {
      return true;
    }
    return false;
  } catch (_) {
    return true;
  }
}

function buildProxyInfo(node) {
  const type = normalizeGeckoProxyType(node.type);
  const host = String(node.host || "").trim();
  const port = Number(node.port);
  if (type === "direct" || !host || !Number.isInteger(port) || port <= 0 || port > 65535) {
    return null;
  }

  const info = {
    type,
    host,
    port,
    failoverTimeout: 5
  };

  if (type === "socks" || type === "socks4") {
    info.proxyDNS = true;
    if (type === "socks" && node.username) {
      info.username = String(node.username);
      info.password = String(node.password || "");
    }
  } else if ((type === "http" || type === "https") && node.username) {
    try {
      info.proxyAuthorizationHeader = "Basic " + btoa(`${node.username}:${node.password || ""}`);
    } catch (_) {}
  }

  return info;
}

function getAllConfiguredNodes() {
  const list = [];
  if (proxyConfig.enabled && proxyConfig.host) {
    list.push({
      type: proxyConfig.type,
      host: proxyConfig.host,
      port: proxyConfig.port,
      username: proxyConfig.username,
      password: proxyConfig.password
    });
  }
  if (Array.isArray(proxyConfig.failoverNodes)) {
    for (const fn of proxyConfig.failoverNodes) {
      if (fn && fn.host && fn.port) {
        list.push(fn);
      }
    }
  }
  return list;
}

function postNativeEvent(payload) {
  if (!nativePort) return;
  try {
    nativePort.postMessage(payload);
  } catch (_) {}
}

function applyIncomingConfig(msg) {
  if (!msg || typeof msg !== "object") return;
  const host = String(msg.host || "").trim();
  const port = Number(msg.port) || 8080;
  const type = normalizeGeckoProxyType(msg.type);
  const enabled = Boolean(msg.enabled) && Boolean(host) && port > 0 && port <= 65535 && type !== "direct";

  proxyConfig = {
    enabled,
    type: enabled ? type : "direct",
    host,
    port,
    username: String(msg.username || ""),
    password: String(msg.password || ""),
    domains: parseDomains(msg.domains, msg.targetDomains),
    failoverNodes: Array.isArray(msg.failoverNodes) ? msg.failoverNodes : []
  };
  consecutiveProxyErrors = 0;
  activeNodeIndex = 0;
}

function scheduleReconnect() {
  if (reconnectTimer || reconnectAttempts >= MAX_RECONNECT_ATTEMPTS) return;
  const delayMs = Math.min(8000, 500 * Math.pow(2, reconnectAttempts));
  reconnectAttempts++;
  reconnectTimer = setTimeout(() => {
    reconnectTimer = null;
    connectNativePort();
  }, delayMs);
}

function connectNativePort() {
  try {
    const port = browser.runtime.connectNative("rabbitProxy");
    nativePort = port;
    reconnectAttempts = 0;

    port.onMessage.addListener((msg) => {
      applyIncomingConfig(msg);
    });

    port.onDisconnect.addListener(() => {
      if (nativePort === port) {
        nativePort = null;
      }
      scheduleReconnect();
    });

    postNativeEvent({ type: "proxy_extension_ready" });
  } catch (_) {
    nativePort = null;
    scheduleReconnect();
  }
}

connectNativePort();

if (browser.proxy && browser.proxy.onRequest) {
  browser.proxy.onRequest.addListener(
    (details) => {
      if (!proxyConfig.enabled || !proxyConfig.host) {
        return { type: "direct" };
      }
      if (isLocalOrInternalUrl(details.url)) {
        return { type: "direct" };
      }

      if (proxyConfig.domains && proxyConfig.domains.length > 0) {
        try {
          const host = new URL(details.url).hostname.toLowerCase();
          if (!proxyConfig.domains.some((d) => host === d || host.endsWith("." + d))) {
            return { type: "direct" };
          }
        } catch (_) {
          return { type: "direct" };
        }
      }

      const nodes = getAllConfiguredNodes();
      if (nodes.length === 0) {
        return { type: "direct" };
      }

      const chain = [];
      for (let i = activeNodeIndex; i < nodes.length; i++) {
        const info = buildProxyInfo(nodes[i]);
        if (info) chain.push(info);
      }

      if (chain.length === 0) {
        return { type: "direct" };
      }
      // Return ordered failover chain; Gecko tries next entry if failoverTimeout expires
      return chain.length === 1 ? chain[0] : chain;
    },
    { urls: ["<all_urls>"] }
  );
}

if (browser.proxy && browser.proxy.onError) {
  browser.proxy.onError.addListener((error) => {
    if (!proxyConfig.enabled) return;
    consecutiveProxyErrors++;
    const message = (error && error.message) ? String(error.message) : "Proxy routing error";
    postNativeEvent({ type: "proxy_error", message, count: consecutiveProxyErrors });

    if (consecutiveProxyErrors >= MAX_CONSECUTIVE_ERRORS_BEFORE_FAILOVER) {
      const nodes = getAllConfiguredNodes();
      if (activeNodeIndex + 1 < nodes.length) {
        activeNodeIndex++;
        consecutiveProxyErrors = 0;
        const nextNode = nodes[activeNodeIndex];
        postNativeEvent({
          type: "proxy_failover",
          host: nextNode.host,
          port: nextNode.port,
          proxyType: normalizeGeckoProxyType(nextNode.type)
        });
      } else {
        // Clean fallback to direct so browsing is never bricked by a dead proxy
        proxyConfig.enabled = false;
        proxyConfig.type = "direct";
        consecutiveProxyErrors = 0;
        postNativeEvent({ type: "proxy_disabled_on_error", message });
      }
    }
  });
}

if (browser.webRequest && browser.webRequest.onAuthRequired) {
  browser.webRequest.onAuthRequired.addListener(
    (details) => {
      if (details.isProxy && proxyConfig.enabled && proxyConfig.username) {
        return {
          authCredentials: {
            username: proxyConfig.username,
            password: proxyConfig.password || ""
          }
        };
      }
      return {};
    },
    { urls: ["<all_urls>"] },
    ["blocking"]
  );
}
