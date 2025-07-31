

---

### 🔥 **Pre-Phase: Flask Development & Evaluation (13 Jul – 24 Jul)**

*(Retired version; replaced with FastAPI)*

1. **Initial Flask Setup** — 13–14 Jul *(Basic Flask routing and UI shell)*
2. **File Transfer Logic** — 15 Jul *(Simple file upload and download routes)*
3. **Chunking Attempt** — 16–18 Jul *(Chunk upload logic with session progress)*
4. **Performance Testing** — 19–21 Jul *(Transfer capped at 50 MB/s – unacceptable)*
5. **Migration Decision** — 22–24 Jul *(Flask scrapped, FastAPI plan finalized)*

---

### ✅ **Phase 1: FastAPI Setup & Bug Fixes (25 Jul – 16 Aug)**

*(Rewriting backend with async support, HTTPS, and base fixes)*

6. **FastAPI Bootstrapping** — 25–27 Jul *(Async backend, routing, error handling)*
7. **Resume Upload Fix** — 28–29 Jul *(Resumable uploads: stateful fix)*
8. **HTTPS Setup** — 30 Jul – 1 Aug *(Cert setup, self-signed fallback support)*
9. **Upload Queue Patch** — 2–3 Aug *(Clear/cancel logic for queue fixed)*
10. **Advanced Logging** — 4–5 Aug *(Cancel/error logs, structured per session)*
11. **Bandwidth Limiting** — 6–7 Aug *(Throttle speed per file/user)*
12. **Graceful Shutdown** — 8–10 Aug *(Signal handling, cleanup workers)*
13. **Termux Prep** — 11–16 Aug *(Auto venv, shell check for mobile deploy)*

---

### ⚙️ **Phase 2: Optimization + AES Security (17 Aug – 20 Sep)**

*(Resumable transfers, encryption, hashing, threading)*

14. **Chunk Resume Engine** — 17–20 Aug *(Resume failed uploads using meta-index)*
15. **Threaded Downloads** — 21–24 Aug *(Parallel file segment download boost)*
16. **Partial Stream Serve** — 25–28 Aug *(Range-based serving for large files)*
17. **Adaptive Chunking** — 29 Aug – 2 Sep *(Network-aware chunk size tuning)*
18. **AES Stream Encrypt** — 3–6 Sep *(Chunk-based in-memory AES-256 encryption)*
19. **Key Generation + Meta** — 7–9 Sep *(Secure IV/key + encrypt session meta)*
20. **SHA-256 Hashing** — 10–13 Sep *(Verify file integrity before finalizing)*
21. **Concurrent Transfer Tuning** — 14–20 Sep *(Thread limits, buffer optimization)*

---

### 💬 **Phase 3: WebSocket + Guest Control (21 Sep – 18 Oct)**

*(Live updates, chat, clipboard, access approvals)*

22. **WebSocket Base Layer** — 21–23 Sep *(Connect/disconnect, messaging infra)*
23. **Live File Sync** — 24–26 Sep *(Auto-refresh when host adds/removes files)*
24. **Guest Join Approval** — 27–29 Sep *(Pop-up approval before guest joins)*
25. **Guest Control Panel** — 30 Sep – 2 Oct *(Permissions & connected guests view)*
26. **Chat with E2E** — 3–6 Oct *(Private + public chat with encryption)*
27. **Clipboard Sharing** — 7–9 Oct *(Sync clipboard between devices via socket)*
28. **Intrusion Defense** — 10–13 Oct *(Rate-limit, IP blocking, detection rules)*
29. **Audit & Timeout System** — 14–18 Oct *(Log sessions + auto-expiry control)*

---

### 🏁 **Phase 4: UI, Admin Panel, Submission (19 Oct – 1 Nov)**

*(Final polish, dashboards, RBAC, submission)*

30. **Dark UI Revamp** — 19–20 Oct *(Mobile-first responsive dark interface)*
31. **Host Dashboard** — 21–22 Oct *(Monitor devices, transfers, activity)*
32. **Guest Roles (RBAC)** — 23–24 Oct *(Role-based control: guest, restricted, host)*
33. **Emergency Lockdown** — 25–26 Oct *(Instant shutdown + global disable switch)*
34. **Admin Activity Logs** — 27–29 Oct *(Monitor usage patterns, export logs)*
35. **Final Submission** — 30 Oct – 1 Nov *(Docs, video demo, testing & packaging)*

---

### 📦 **Activity Count by Phase**

| Phase Title                              | No. of Tasks |
| ---------------------------------------- | ------------ |
| 🔥 Pre-Phase: Flask Dev (Discarded)      | 5            |
| ✅ Phase 1: FastAPI Setup & Fixes         | 8            |
| ⚙️ Phase 2: Optimizations & Security     | 8            |
| 💬 Phase 3: Real-Time & Guest Management | 8            |
| 🏁 Phase 4: UI, Admin & Final Submission | 6            |
| **Total Activities**                     | **35**       |

---

Let me know if you’d like:

* Export as a table/CSV/PDF
* Progress tracking (Done/Planned)
* Priority classification
* Or a clean printable poster version for review or team sharing
