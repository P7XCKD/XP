# ✅ Updated 16-Week Roadmap: Secure LAN-Based File Transfer & Chat System (Hybrid Gunicorn + Waitress Strategy)

| **Phase** | **Week(s)** | **Module**                                                                 | **Difficulty** | **Changes / Notes**                                             |
|-----------|-------------|-----------------------------------------------------------------------------|----------------|------------------------------------------------------------------|
| **Phase 1** (Core System) | **Week 1**     | Flask app initialization, folder structure, basic UI setup          | 5/10           | Shared backend across PC and Android (Flask base app)           |
|           | **Week 2**   | ✅ File upload/download module with basic UI & routing                     | 5.5/10         | 📌 Introduce **Gunicorn (PC)** & **Waitress (Android)** here     |
|           | **Week 3**   | 🚀 Server performance tuning: download speed, large file limits            | 6.5/10         | Includes chunked response, file size limits, timeout tweaks     |
|           | **Week 4**   | Clipboard sharing via HTTP POST                                            | 6/10           | Simple JSON clipboard API and UI buttons                        |
|           | **Week 5**   | QR Code connect (IP:Port sharing using `qrcode` lib)                       | 6/10           | Helpful for cross-device pairing                                |
|           | **Week 6**   | ⚡ HTTPS + unified production launcher (Gunicorn/Waitress) script           | 6.5/10         | PC: Gunicorn with certs, Android: Waitress with fallback HTTP   |

| **Phase 2** (Mobile & Automation) | **Week 7**   | Mobile-first UI design & responsive layout for phones                   | 5.5/10         | Focus on Android screen fit, dark mode optional                  |
|           | **Week 8**   | Run Flask server in Termux + MacroDroid/Shortcut automation                | 6.5/10         | Android-specific Waitress launch (via script/alias)             |
|           | **Week 9**   | PC ↔ PC LAN support + QR scan via browser                                 | 5.5/10         | Add hostname/IP fallback handling                               |
|           | **Week 10**  | Auto-launch via intent URI, port, & QR integration                         | 6/10           | Uses MacroDroid/Shortcut Creator                                |

| **Phase 3** (Advanced Features) | **Week 11**  | WebSocket-based LAN chat system                                        | 7/10           | Separate Socket thread, integrated into main UI                 |
|           | **Week 12**  | Multi-file upload/download with UI progress bars                           | 7.5/10         | Drag/drop UI, multiple file form handling                       |
|           | **Week 13**  | Smart QR codes with metadata (hostname, file size, file type)              | 8/10           | Helpful in bulk or large file scenarios                         |
|           | **Week 14**  | AES-256 encryption (files + chat messages)                                 | 8/10           | Backend encryption layer, UI key prompt                        |

| **Phase 4** (Polishing & Docs) | **Week 15**  | Final testing, cleanup, security QA                                    | 4/10           | Stress test Gunicorn/Waitress, validate HTTPS fallback          |
|           | **Week 16**  | Packaging, docs, screenshots, video demo, viva prep                        | 3/10           | Include Gunicorn/Waitress usage instructions                    |

---

## 🔀 Server Strategy Summary (Hybrid Mode)

| Platform  | Server       | Start Use From | Reason                                          |
|-----------|--------------|----------------|--------------------------------------------------|
| PC (Linux/macOS/WSL) | ✅ Gunicorn   | Week 2        | Industry standard, performant, supports HTTPS    |
| Android (Termux)     | ✅ Waitress   | Week 2        | Lightweight, stable on Android, better than flask run |

- ✅ Unified backend — same codebase, different runtime per device
- ✅ Start optimizing early for file size, chunking, timeout, etc.
- 🔐 Wait until Week 14 for encryption (optional, modular backend)

---