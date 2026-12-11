// LINA 10 000 - service worker
// A CHAQUE MISE A JOUR : changer VERSION (et APP_VERSION dans index.html)
const VERSION = "1.4.9";
const CACHE = "lina10000-" + VERSION;
const FILES = ["./", "./index.html", "./manifest.webmanifest", "./icone-192.png", "./icone-512.png",
               "./icone-maskable-512.png", "./apple-touch-icon.png"];

self.addEventListener("install", e => {
  e.waitUntil(caches.open(CACHE).then(c => c.addAll(FILES.map(u => new Request(u, { cache: "reload" })))));
});

self.addEventListener("activate", e => {
  e.waitUntil(
    caches.keys()
      .then(keys => Promise.all(keys.filter(k => k.startsWith("lina10000-") && k !== CACHE).map(k => caches.delete(k))))
      .then(() => self.clients.claim())
  );
});

self.addEventListener("message", e => {
  if (e.data === "skip") self.skipWaiting();
});

// Hors ligne : on sert le cache. Les nouveautés arrivent via un nouveau VERSION.
self.addEventListener("fetch", e => {
  if (e.request.method !== "GET") return;
  e.respondWith(caches.match(e.request, { ignoreSearch: true }).then(r => r || fetch(e.request)));
});
