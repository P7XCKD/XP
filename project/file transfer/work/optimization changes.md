# ✅ Updated 16-Week Roadmap: Secure LAN-Based File Transfer & Chat System (with Gunicorn Support)

| **Phase** | **Week(s)** | **Module**                                                                 | **Difficulty** | **Changes / Notes**                                   |
|-----------|-------------|-----------------------------------------------------------------------------|----------------|--------------------------------------------------------|
| **Phase 1** (Core System) | **Week 1–2** | Flask app initialization, basic UI, single file transfer (upload/download) | 5/10           | Gunicorn not needed yet – local testing only          |
|           | **Week 3**   | Clipboard sharing via HTTP POST (LAN-based copy-paste)                     | 5.5/10         |                                                        |
|           | **Week 4**   | QR Code connect (IP:Port sharing using `qrcode` lib)                       | 6/10           |                                                        |
|           | **Week 5**   | ⚡ Add HTTPS support + UI polishing                                         | 6.5/10         | 🔧 Use **Gunicorn** for production server + HTTPS      |
| **Phase 2** (Mobile & Automation) | **Week 6**   | Mobile-first UI design & responsive layout for phones                   | 5.5/10         |                                                        |
|           | **Week 7–8** | Run Flask server in Termux (Android) + MacroDroid/Shortcut automation      | 6.5/10         | Gunicorn not used on Android                           |
|           | **Week 9**   | PC ↔ PC LAN transfer support + QR scan via browser                         | 5.5/10         | Enable Gunicorn on PC for realistic production test    |
|           | **Week 10**  | Auto-launch Flask via shortcut + intent URI with port + QR                 | 6/10           |                                                        |
| **Phase 3** (Advanced Features) | **Week 11**  | WebSocket-based LAN chat system                                        | 7/10           |                                                        |
|           | **Week 12**  | Multi-file upload/download with UI progress bars                           | 7.5/10         |                                                        |
|           | **Week 13**  | Smart QR codes with metadata (hostname, file size, etc.)                   | 8/10           |                                                        |
|           | **Week 14**  | AES-256 encryption (files + chat messages)                                 | 8/10           |                                                        |
| **Phase 4** (Polishing & Docs) | **Week 15**  | Final testing, cleanup, security QA                                    | 4/10           | Use Gunicorn in final cross-device test                |
|           | **Week 16**  | Packaging, docs, screenshots, video demo, viva prep                        | 3/10           |                                                        |

## 🛠️ Gunicorn Integration Summary

- **Start using from Week 5 onward (PC/server environments only).**
- Improves HTTPS deployment, WSGI handling, and production realism.
- Not required on Termux/Android — use `flask run` there.