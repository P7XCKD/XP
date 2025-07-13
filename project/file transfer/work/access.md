# 🔐 Admin Access Control – Rough Work (Tabular KW Plan)

## ✅ Feature Overview

| Feature                            | Description                                                                 |
|------------------------------------|-----------------------------------------------------------------------------|
| Admin PIN Access                   | Secure access to advanced settings via 4–6 digit PIN                        |
| IP Whitelisting / Blacklisting     | Restrict LAN access by allowed device IPs                                  |
| Feature Toggles                    | Enable/disable features like chat, clipboard via UI                        |
| Session Timeout                    | Auto-lock admin panel after idle period                                    |
| Client Entry PIN (optional)        | Prompt users to enter a PIN before using the web app                       |
| Admin Log Panel (optional)         | View recent IPs, file transfer history, or chat events (if enabled)        |

## 🔑 Keywords / Concepts

| Area                 | Keywords                                                                 |
|----------------------|--------------------------------------------------------------------------|
| Auth Basics          | `flask admin login`, `flask session pin`, `flask no-db auth`             |
| IP Filtering         | `flask block ip`, `flask allowlist`, `flask request.remote_addr`         |
| Config Management    | `flask toggle features`, `json config runtime`, `session-based flags`    |
| UI Control           | `html hide/show div with js`, `input unlock`, `js form gate`             |
| Client PIN Login     | `localStorage auth`, `flask frontend token`, `?auth=pin`                 |
| Security Enhancements| `session timeout flask`, `flask csrf offline`, `qrcode auth metadata`    |

## 💡 Implementation Design

| Component              | Approach                                                                 |
|------------------------|--------------------------------------------------------------------------|
| PIN Verification       | Stored in `.env` or config.json; validate via form                      |
| IP Check               | JSON/IP list checked in `@app.before_request()`                         |
| Feature Toggles        | Use config dict, stored in JSON or Flask `g` / `session`                |
| UI Display Control     | JS to show/hide sections based on session status or token               |
| Session Expiry         | Set timeout key; check difference on each request                       |
| Config Storage         | `config.json` or dict in memory; reload on PIN unlock                   |
| Admin Lock Button      | Toggle session back to `admin=False` and hide settings                  |

## 📦 Storage Choices

| Data                | Storage Method                | Notes                             |
|---------------------|-------------------------------|------------------------------------|
| Admin PIN           | `.env`, hardcoded, or config  | Secured on server side only        |
| Allowed IPs         | `config.json` or memory list  | Editable via Admin UI              |
| Feature Toggles     | `config.json` or session dict | Affects feature availability       |
| Auth Status         | `session['admin'] = True`     | Flask session                      |
| Client Auth Token   | `localStorage`, cookie, param | For non-admin access control       |

## 📅 Suggested Integration Plan

| Phase    | Week | Task                                  | Notes                               | Difficulty |
|----------|------|----------------------------------------|--------------------------------------|------------|
| Phase 1  | 4    | Admin PIN Unlock UI + Session Flag     | Protect Advanced Settings            | 6/10       |
| Phase 3  | 13   | IP Filtering System                    | Allow only known IPs (LAN clients)  | 7.5/10     |
| Phase 3  | 13   | Toggle Features via Admin Panel        | Enable/Disable Chat, Clipboard, etc. | 7/10       |
| Phase 4  | 15   | Session Timeout & Lock Mechanism       | Optional polish                      | 5.5/10     |

## 🧪 Testing Checklist

| Test Case                     | Description                                         | Status |
|-------------------------------|-----------------------------------------------------|--------|
| Admin PIN unlock              | Verify incorrect & correct PIN handling            | ☐      |
| Unauthorized access           | Block advanced features without session auth       | ☐      |
| IP whitelisting               | Test with multiple LAN devices                     | ☐      |
| Feature toggles               | Ensure toggle disables features live               | ☐      |
| Timeout enforcement           | Simulate idle session + auto-lock                  | ☐      |
| UI lock/unlock flow           | Hide/show admin settings using JS + session check  | ☐      |