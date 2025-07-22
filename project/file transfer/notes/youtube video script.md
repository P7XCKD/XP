# 🎬 Lanvan Project Video Script (Rough Sketch)

## ✅~~~~ Scene 1: Problem Statement – “Why LANVan?”
**⏱ Duration:** ~45 sec

**🎙️ Script:**
> Sharing files over a local network should be simple — but it’s not.  
> Without internet, most tools stop working.  
> Cloud platforms need logins and data.  
> Bluetooth is too slow.  
> And USB transfer? It’s device-limited and inconvenient.  
> We wanted a solution that works across platforms, without internet or cloud — so we built one.

**📌 Visuals:**
- Bluetooth/cloud/USB icons crossed out  
- No internet Wi-Fi symbol  
- Frustrated user clip  
- Question: *“Isn’t there a better way?”*

---

## ✅ Scene 2: Our Solution – “Introducing LANVan”
**⏱ Duration:** ~40 sec

**🎙️ Script:**
> LANVan is a browser-based file and clipboard sharing tool that works completely offline over local LAN or hotspot.  
> It runs on both PCs and Android, connects in seconds using QR codes, and doesn’t rely on cloud or external apps.  
> It’s secure, responsive, and lightweight — just launch and share.

**📌 Visuals:**
- Phone scanning QR code on PC screen  
- Uploading and downloading flow  
- Devices communicating over LAN  
- Clean UI animations

---

## ✅ Scene 3: App Mechanics – “How It Works”
**⏱ Duration:** ~65–70 sec

**🎙️ Script:**
> LANVan is built using **FastAPI** for the backend and a responsive HTML/JS frontend.  
> On Android, we use a customized Termux-based setup, launched automatically using MacroDroid.  
> Key features include:  
> - File uploads and downloads with live progress  
> - Clipboard sharing  
> - AES-256 encryption toggle  
> - QR-based device connect  
> - Multi-file handling  
> - IP and PIN-based access control  
> The Android setup takes around **600 MB** post-install and runs fully within the browser.

**📌 Visuals:**
- Feature icons: AES, QR, upload, download, clipboard  
- MacroDroid flow → browser view  
- Android ↔ PC sharing clip

---

## ✅ Scene 4: Our Story – “How We Built It”
**⏱ Duration:** ~100–110 sec

**🎙️ Script:**
> The first version of LANVan was far from perfect.  
> We faced:  
> - **Broken downloads**  
> - **Encryption failures** corrupting files  
> - **UI bugs** on small screens  
> - **Slow transfers and high load times**  
> - **Files that only downloaded once**  
> Even our early encryption (ChaCha20) failed in real-world use.  
> We debugged route by route, rebuilt the file handler logic, switched to AES-256-CBC, and refined the entire UI.  
> The app became stable only after multiple rebuilds.  
> From a paper sketch to multiple failed prototypes — we kept going, and finally LANVan became what it is today.

**📌 Visuals:**
- Sketchbook + V1 buggy UI  
- Console logs with errors  
- AES toggle switch and working download  
- Timeline from sketch → prototype → final UI

---

## ✅ Scene 5: Future Scope – “What’s Next?”
**⏱ Duration:** ~20 sec

**🎙️ Script:**
> LANVan today is feature-rich, stable, and fully offline.  
> But we have one major upgrade planned:  
> A **native Android app** to replace the Termux setup.  
> It’ll reduce install size, improve UX, and offer faster startup — making LANVan even more seamless.

**📌 Visuals:**
- Mockup of native Android app icon/splash  
- Arrow from terminal ➝ app icon  
- Animated “Coming Soon” tag

---

## ✅ Scene 6: Team Credits
**⏱ Duration:** ~10 sec

**🎙️ Script:**
> Developed by our team:  
> - **PROBZ** – Core Developer, API Design, UI Logic  
> - *[Add other teammates here]*  
> Thank you for watching — this is LANVan.

**📌 Visuals:**
- Team photo or avatars  
- Soft background music  
- Fade-out with LANVan logo

---

## 🧭 Total Duration Summary

| Scene | Title               | Duration     |
|-------|---------------------|--------------|
| 1     | Problem Statement   | ~45 sec      |
| 2     | Our Solution        | ~40 sec      |
| 3     | App Mechanics       | ~65–70 sec   |
| 4     | Our Story           | ~100–110 sec |
| 5     | Future Scope        | ~20 sec      |
| 6     | Team Credits        | ~10 sec      |
|       | **Total**           | **~5m 55s**  |

---