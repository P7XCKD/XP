# ✅ Finalized 16-Week Roadmap: Secure LAN-Based File Transfer & Chat System (with Early Gunicorn & Server Optimization)

| **Phase**               | **Week(s)**  | **Module**                                                                  | **Difficulty** | **Changes / Notes**                                             |
|-------------------------|--------------|------------------------------------------------------------------------------|----------------|------------------------------------------------------------------|
| **Phase 1** (Core System) | **Week 1**    | Flask app init, upload/download single file (basic UI)                       | 5/10           | Use `flask run` for basic local testing                          |
|                         | **Week 2**    | ⚙️ Switch to Gunicorn (PC only) + server optimization (threading, MIME, size) | 6/10           | ✅ Real production stack + large file support, thread tuning     |
|                         | **Week 3**    | Clipboard sharing via HTTP POST (LAN copy-paste)                             | 5.5/10         | Gunicorn continues (PC only)                                     |
|                         | **Week 4**    | QR Code connect (IP:Port share with `qrcode`)                                | 6/10           |                                                                  |
|                         | **Week 5**    | ⚡ Add HTTPS (self-signed certs) + final UI polish                            | 6.5/10         | ✅ Gunicorn + SSL for PC deployment                              |
| **Phase 2** (Mobile & Automation) | **Week 6**    | Responsive mobile UI                                                         | 5.5/10         |                                                                  |
|                         | **Week 7–8**  | Run server on Android (Termux) + MacroDroid shortcut                         | 6.5/10         | 🛑 No Gunicorn on Android; use `flask run` only                  |
|                         | **Week 9**    | PC ↔ PC LAN transfer + QR scan via browser                                   | 5.5/10         | ✅ Gunicorn used for desktop ↔ desktop production simulation     |
|                         | **Week 10**   | Android shortcut auto-launch via URI + QR auto-scan                          | 6/10           |                                                                  |
| **Phase 3** (Advanced Features) | **Week 11**   | WebSocket-based LAN chat                                                     | 7/10           | Doesn't interfere with file transfer server                      |
|                         | **Week 12**   | Multi-file upload/download + UI progress                                     | 7.5/10         | Frontend only, server already optimized                          |
|                         | **Week 13**   | Smart QR with metadata (hostname, file size, etc.)                           | 8/10           |                                                                  |
|                         | **Week 14**   | AES-256 encryption (files & chat)                                            | 8/10           | Isolated crypto module, won’t affect file logic                  |
| **Phase 4** (Polishing & Docs) | **Week 15**   | Final testing, cleanup, security QA                                          | 4/10           | ✅ Use Gunicorn stack for final cross-device test                |
|                         | **Week 16**   | Packaging, docs, screenshots, demo, viva prep                                | 3/10           |                                                                  |

## 🔧 Backend Optimization (Done in Week 2–3)

- ✅ Gunicorn as WSGI server (production-ready)
- ✅ Increased file size limit (via `MAX_CONTENT_LENGTH`)
- ✅ Optimized download handling (`send_file`, `as_attachment`, correct MIME types)
- ✅ Concurrent connections (threaded worker setup)
- ✅ Faster response headers and file streaming

## 📌 Summary of Server Strategy

- From **Week 2**, all development on PC uses Gunicorn.
- **Termux/Android** sticks to `flask run` (