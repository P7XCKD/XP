# ✅ Updated 16-Week Roadmap: Secure LAN-Based File Transfer & Chat System  
**(With Hybrid Gunicorn + Waitress Server Optimization from Early Phase)**

---

## 🔹 Phase 1: Core System (Weeks 1–6)

| **Week** | **Module**                                                              | **Difficulty** | **Notes**                                                                 |
|----------|--------------------------------------------------------------------------|----------------|---------------------------------------------------------------------------|
| Week 1   | Flask app initialization, folder structure, base HTML/CSS               | 5/10           | Shared backend for PC and Android (Flask base app)                        |
| Week 2   | ✅ Single file upload/download + basic UI routing                        | 5.5/10         | 📌 Introduce **Gunicorn (PC)** & **Waitress (Android)** for production use |
| Week 3   | 🚀 Server optimization (download speed, large file limits, etc.)        | 6.5/10         | Chunked transfer, timeout, memory buffer configs                         |
| Week 4   | Clipboard sharing via HTTP POST (text-based)                            | 6/10           | Add basic JSON route & UI for pasteboard                                 |
| Week 5   | QR Code connect (IP:Port sharing via `qrcode`)                          | 6/10           | Dynamic IP detection and QR generation                                   |
| Week 6   | ⚡ Add HTTPS + launcher scripts (Gunicorn/Waitress per platform)         | 6.5/10         | PC: Gunicorn with SSL, Android: Waitress with fallback HTTP              |

---

## 🔹 Phase 2: Mobile Integration & Automation (Weeks 7–10)

| **Week** | **Module**                                                              | **Difficulty** | **Notes**                                                                 |
|----------|--------------------------------------------------------------------------|----------------|---------------------------------------------------------------------------|
| Week 7   | Mobile-first UI design & responsive layout for small screens             | 5.5/10         | Optimize layout, touch areas, and dark mode (optional)                    |
| Week 8   | Run Flask in Termux + automation with MacroDroid/Shortcut Creator        | 6.5/10         | Waitress run via shortcut + port configuration                           |
| Week 9   | PC ↔ PC transfer support + QR scan via browser                           | 5.5/10         | Add PC support for scanning and generating QR                             |
| Week 10  | Auto-launch via port intent + smart QR sharing                           | 6/10           | Integration with Android URI schemes and deep linking                    |

---

## 🔹 Phase 3: Advanced Features (Weeks 11–14)

| **Week** | **Module**                                                              | **Difficulty** | **Notes**                                                                 |
|----------|--------------------------------------------------------------------------|----------------|---------------------------------------------------------------------------|
| Week 11  | LAN Chat system using WebSocket (basic messaging)                        | 7/10           | Use `flask-socketio` or native `websockets` with JS chat UI               |
| Week 12  | Multi-file upload/download + drag-drop UI                               | 7.5/10         | Form update for multiple files + JS progress bar                         |
| Week 13  | Smart QR codes (metadata: hostname, file size/type, compression)         | 8/10           | Encode extra data into QR for smart pairing                              |
| Week 14  | AES-256 encryption for files + chat (optional modular backend)           | 8/10           | Backend encryption/decryption + optional UI toggle                       |

---

## 🔹 Phase 4: Finalization (Weeks 15–16)

| **Week** | **Module**                                                              | **Difficulty** | **Notes**                                                                 |
|----------|--------------------------------------------------------------------------|----------------|---------------------------------------------------------------------------|
| Week 15  | Final system testing + security QA (cross-device + stress tests)         | 4/10           | Gunicorn/Waitress comparison + fallback check                            |
| Week 16  | Packaging, documentation, screenshots, demo video, viva prep             | 3/10           | Usage guide: how to start Gunicorn/Waitress with QR / shortcut etc.      |

---

## ⚙️ Hybrid Server Summary

| **Platform** | **Server Used** | **Introduced In** | **Why**                                                             |
|--------------|------------------|-------------------|----------------------------------------------------------------------|
| PC           | ✅ Gunicorn       | Week 2            | Production-ready WSGI server with SSL, multiprocessing               |
| Android      | ✅ Waitress       | Week 2            | Lightweight, stable alternative to Flask run in Termux               |

> 🧠 Backend stays identical — only startup and performance layer differ per platform.
>  
> 💡 By optimizing server early (Week 3), encryption (Week 14) and chat (Week 11) become smoother, without re-tuning file backend later.