# 🐞 LANVan App – Findings, Bugs & Suggestions

This document lists current observations, bugs, and feature statuses for the LANVan project, along with suggestions for improvement.

---

## ❗ Bugs / Issues Identified

### 1. 🔁 **File Upload Cancellation Not Logged**
- **Issue**: When file upload is cancelled after completion (or near completion), there is **no log entry** indicating that the upload was cancelled.
- **Expected**: A log entry should be created with a status like `Upload Cancelled by User`.
- **Possible Cause**: Log may only be written on successful completion; cancellation path is missing or skipped due to timing.

---

## 🛡️ Security Suggestions

### 2. 🧠 **Phishing & DNS Protection**
- **Objective**: Implement an internal system for:
  - **HTTP phishing protection**
  - **DNS blocklist filtering**
- **Suggestions**:
  - Use **blocklists** (PhishTank, OpenPhish) or **DNS-over-HTTPS with known secure resolvers** (Quad9, Cloudflare 1.1.1.2).
  - Add domain reputation check before allowing upload/download if external URLs are involved.
  - Optionally integrate a **DNS resolver filter** or **intercept requests in frontend**.

---

## 📱 Android App Hosting (WebView Suggestion)

### 3. 📦 **Using WebView to Host App on Android**
- **Observation**: Idea proposed to use WebView for Android app packaging.
- **Status**: Currently using **Termux** to run backend.
- **Clarification**:
  - WebView is used **inside a native Android app** (not directly from Termux).
  - Suggestion: Package the app using **Kivy + WebView + Buildozer** to host it **locally on device**, without needing Termux.

---

## ✅ Functional Sections Working Properly

| Feature                        | Status   | Notes |
|-------------------------------|----------|-------|
| General working               | ✅       | Core operations run as expected |
| Logs                          | ✅       | Logging system works for most actions |
| Download logs                 | ✅       | Logs can be saved locally |
| Clear logs                    | ✅       | Log cleanup functions properly |
| Clear all                     | ✅       | App data reset function works |
| Cancel all                    | ✅       | Bulk cancel of ongoing actions is functional |
| Clear history                 | ✅       | History cleanup operates correctly |
| Download all (separate/zip)  | ✅       | Files can be downloaded individually or zipped |

---

## 💡 Improvement Suggestions

| Area            | Recommendation |
|-----------------|----------------|
| Cancel Logging  | Ensure "cancelled" uploads are also logged clearly |
| Security        | Add phishing detection and DNS filtering to prevent unsafe usage |
| WebView Hosting | Package as a full Android APK using WebView + FastAPI combo |
| UX Enhancements | Add confirmation dialogs for destructive actions like clear all, cancel all, etc. |
| Offline Control | Ensure all frontend assets are local for offline use |

---

## 🧠 Final Notes

- WebView integration is meant for when building a **real APK**, not just accessing through Termux.
- If you're using **Python (FastAPI) + HTML/JS frontend**, the app can be made **fully self-contained** using tools like Kivy and Buildozer.
- Logs and security handling need refinement for a production-ready app.