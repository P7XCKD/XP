## 🛡️ lanvan



### 🚧 Threat Model: What If a Malicious Agent Attacks?

### 1. IP Spoofing / PIN Brute-force

**🧨 Risk:** Attacker guesses or brute-forces the session PIN, impersonating a legitimate user.

- **Weak Point:** No rate limiting or lockout for repeated wrong attempts.
- **Mitigation:**
  - ✅ Implement **IP-based rate limiting**.
  - ✅ Add **lockout** after 3–5 failed PIN attempts.
  - ✅ Track IP and attempt logs in memory or local JSON.
  - ✅ Delay future attempts (cooldown logic).
  - ✅ Optional CAPTCHA-like mini-challenge.

---

### 2. Direct API Abuse (Bypassing Frontend UI)

**🧨 Risk:** Attacker sends crafted HTTP requests to `/upload`, `/delete`, etc.

- **Weak Point:** APIs are open to LAN clients without session check.
- **Mitigation:**
  - ✅ Add a **signed session token** after successful PIN or IP validation.
  - ✅ Store token in browser cookie or localStorage.
  - ✅ Add **middleware** to validate token for all protected routes.
  - ✅ Check `Referer` and `User-Agent` headers.

---

### 3. File Flooding (Denial of Service)

**🧨 Risk:** Attacker uploads large/many files to crash or fill storage.

- **Weak Point:** No enforced size/quota limits.
- **Mitigation:**
  - ✅ Enforce **upload size limit** (e.g. 100MB).
  - ✅ Limit total disk usage per session.
  - ✅ Add **auto-delete timer** (e.g., 1 hour/file).
  - ✅ Admin panel for clearing all/individual files.

---

### 4. Serving Malicious Files

**🧨 Risk:** Attacker uploads malware disguised as `.pdf`, `.doc`, etc.

- **Weak Point:** No validation or warning.
- **Mitigation:**
  - ✅ Show **SHA256 hash** of files.
  - ✅ Tag files with **uploader IP/device info**.
  - ✅ Warn if file type is `.exe`, `.sh`, etc.
  - ✅ Allow admin to **flag, quarantine or delete** suspicious files.

---

### 5. MITM via HTTP (Unencrypted Traffic)

**🧨 Risk:** Attacker sniffs data (files, clipboard) using packet capture.

- **Weak Point:** HTTP = plaintext traffic.
- **Mitigation:**
  - ✅ Always serve via **HTTPS** using **self-signed OpenSSL certs**.
  - ✅ Enforce HTTPS in QR link (`https://`).
  - ✅ Frontend warning if page is loaded over `http`.

---

### 6. WebSocket Hijacking (LAN Chat Abuse)

**🧨 Risk:** Attacker connects to `/ws/chat` and sends spam or intercepts messages.

- **Weak Point:** Unauthenticated WebSocket endpoint.
- **Mitigation:**
  - ✅ Require a **valid token in WS URL**: `/ws/chat?token=abc123`.
  - ✅ Validate IP and session token before upgrade.
  - ✅ Rate-limit messages per socket.
  - ✅ Show connected users to admin.

---

### 7. AES Key Exposure (Encrypted File Handling)

**🧨 Risk:** If AES key is exposed in frontend JS, attacker can decrypt files.

- **Weak Point:** Hardcoded/shared keys in frontend.
- **Mitigation:**
  - ✅ Keep AES key **server-side only**.
  - ✅ Alternatively, **ask user for passphrase** at decrypt time.
  - ✅ Store `.enc` files separately; only decrypt after re-authentication.

---

## 🔐 Basic Access Control Model

| Feature | Access Logic |
|--------|--------------|
| Web UI Access | ✅ IP + Optional PIN validation on first visit |
| API Access | ✅ Token-based validation (set after PIN/IP check) |
| File Upload | ✅ Only after valid session |
| File Download | ✅ Token required + File existence check |
| Chat/Clipboard | ✅ WebSocket token handshake |
| Admin Actions (delete all, logs) | ✅ Admin PIN or session cookie check |

---

## 📁 PIN-Protected File Access (Optional Feature)

**🧨 Scenario:** Sensitive file should be protected even after upload.

- **Solution Design:**
  - ✅ Allow uploader to set a 4–8 digit **file PIN**.
  - ✅ Encrypt file on upload using AES-256 + that PIN.
  - ✅ Store encrypted file as `filename.enc`.
  - ✅ Require PIN on download; decrypt on-the-fly server-side.
  - ✅ Wrong PIN → return HTTP `401` with error message.

- **Security Notes:**
  - 🔐 AES key should be derived using PBKDF2 or similar from file PIN.
  - 🔐 Store no plaintext PIN on server.

---

## 🧠 Extra Hardening Tips

- ✅ Use `slowapi` or FastAPI middleware for **rate limiting**.
- ✅ Limit `request line` and `headers` using Uvicorn/Gunicorn flags.
- ✅ Store **access logs** in a JSON file (`logs/access_log.json`).
- ✅ Add admin route to view logs, block IPs, manage settings.

---

### ✅ Final Verdict (Current Implementation Status)

| Category                | Status         | Notes                                                             |
|------------------------|----------------|-------------------------------------------------------------------|
| Basic Access Control   | ❌ Not implemented | No IP restriction, session, or PIN validation yet                 |
| Encryption (AES-256)   | ✅ Implemented  | Optional via frontend toggle; hardcoded key/IV currently used     |
| WebSocket Security     | ❌ Not started  | Chat feature and WS token auth not yet added                      |
| DoS Mitigation         | ❌ Not implemented | No upload size limit or rate limiting configured                  |
| Admin Interface        | ❌ Not implemented | No dashboard or logs for clearing files or tracking access        |
| HTTPS (Self-Signed)    | ✅ Implemented  | HTTPS supported via OpenSSL for both PC and Termux               |
| File PIN Protection    | ❌ Not implemented | No per-file PIN encryption logic exists yet                       |


***
# 🛡️ LANVan Security Strategies – Feasibility vs Effort Matrix

## ✅ Current Implementation Status

| Security Feature                 | 🧠 Difficulty | ⏱️ Effort | 💬 Comment |
|----------------------------------|---------------|-----------|------------|
| **1. HTTPS via OpenSSL**         | ✅ Already Done | ✅ Done   | Running smoothly via self-signed certs on both PC and Termux |
| **2. AES-256 encryption toggle** | ✅ Already Done | ✅ Done   | Implemented with toggle, hardcoded key/IV — works well |

---

## 🔐 Planned Security Strategies

| Security Feature                        | 🧠 Difficulty | ⏱️ Effort | 💬 Comment |
|----------------------------------------|---------------|-----------|------------|
| **3. File size limit (DoS control)**   | 🟡 Easy        | 🟡 Low    | Just set `UploadFile` size limits in FastAPI and browser validation |
| **4. Rate limiting per IP**            | 🟡 Medium      | 🟡 Medium | Use `slowapi` middleware or simple IP/session tracking manually |
| **5. Session/token after PIN/IP check**| 🟠 Medium-Hard | 🟠 Medium | Requires login route, token generation, route protection logic |
| **6. Admin panel (logs, delete all)**  | 🟡 Medium      | 🟠 Medium | Needs 1–2 HTML pages + admin-only route + local JSON log handling |
| **7. WebSocket token auth**            | 🔴 Hard        | 🔴 High   | Need token check during WebSocket handshake + session storage |
| **8. File hash + upload tagging**      | 🟡 Easy        | 🟡 Low    | Use `hashlib.sha256()` and tag uploads with client IP/device ID |
| **9. File PIN protection (AES passphrase)** | 🟠 Medium-Hard | 🟠 Medium | Use PBKDF2 for key-from-PIN, encrypt/decrypt per download |
| **10. Auto file cleanup / expiry**     | 🟡 Easy        | 🟡 Low    | Run async background task or cron job to delete old files |

---

## 🎯 Difficulty Scale Key

- ✅ **Done** = Already implemented  
- 🟡 **Easy** = You can do it in 1–2 hours with little effort  
- 🟠 **Medium** = Will take some planning + 3–6 hours  
- 🔴 **Hard** = Advanced logic, async/state management, 1–2 days+  

---

## 🧩 Suggested Implementation Order (Effort vs Impact)

| Priority | Feature                          | Why First? |
|----------|----------------------------------|------------|
| 1️⃣       | File size limit + hash display   | Easy and immediately useful for DoS + malware warning |
| 2️⃣       | IP rate limiting (`slowapi`)     | Prevent brute force + abuse early on |
| 3️⃣       | File PIN encryption (PBKDF2)     | High impact, adds real-world security |
| 4️⃣       | Session token after PIN login    | Foundational for protecting routes/UI |
| 5️⃣       | Admin dashboard + logs           | Helps you control and debug system    |
| 6️⃣       | WebSocket token auth             | Delay until you finish LAN chat logic |
| 7️⃣       | Auto-delete old files            | Cleanup/maintenance layer for stability |

---

## 🧠 Final Verdict

> **Yes**, implementing all strategies is 100% **doable within your project timeline**.  
> Most are **medium difficulty** with **high value**.  
> Focus first on **access control**, **rate limiting**, and **file PIN encryption** — those are the **core pillars** to secure LANVan.