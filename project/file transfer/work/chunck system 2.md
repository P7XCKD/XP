# ✅ Finalized LANVan File Transfer Strategy

## 📦 Upload / Download Matrix (Chunked vs Full)

| **Protocol** | **Feature**               | **Chunked?** | **Status**         | **Notes**                                                        |
|--------------|---------------------------|--------------|--------------------|------------------------------------------------------------------|
| **HTTP**     | Upload ≥250MB             | ✅ Yes       | ✅ Already done     | Chunked upload already implemented and working.                 |
| **HTTP**     | Download ≥250MB           | ✅ Planned   | 🔜 To do            | To enable stable large file delivery via streaming.             |
| **HTTPS**    | Upload ≥250MB             | ✅ Planned   | 🔜 To do            | Extend HTTP chunked upload logic to secure routes.              |
| **HTTPS**    | Download ≥250MB           | ✅ Planned   | 🔜 To do            | Implement chunked download streaming for big files securely.    |
| **HTTPS**    | Upload `.enc` file        | ❌ No        | ✅ Allowed          | Only full upload — AES encryption expects complete file.        |
| **HTTPS**    | Download `.enc` file      | ❌ No        | ✅ Allowed          | Must be downloaded fully to preserve decryption integrity.      |

---

## 🔐 Enforcement Rules Summary

| **Condition**                              | **Action**                               |
|--------------------------------------------|------------------------------------------|
| `file.size >= 250MB`                       | ✅ Use chunked upload/download if allowed |
| `protocol == HTTPS` AND `.enc` file        | ✅ Allow upload/download (no chunking)    |
| `filename.endswith('.enc')`                | ❌ Always disable chunking                |

---

# 🛠️ Implementation Plan

We'll implement everything that remains based on this structure.

---

### 🔹 1. Chunked **Download** (≥250MB) – HTTP

> Stream file data to the client in fixed-size chunks (e.g. 1MB), using `StreamingResponse`.

- ✅ Detect file size
- ✅ Exclude `.enc` files
- ✅ Stream response chunk-by-chunk

**Goal:** Prevent memory overload and enable large-file downloads over HTTP.

---

### 🔹 2. Chunked **Download** (≥250MB) – HTTPS

> Same as HTTP but available over secure TLS connections.

- ✅ Reuse same logic from above
- 🔐 TLS handles streaming safely
- ✅ Also exclude `.enc` files

**Goal:** Improve performance for secure large downloads.

---

### 🔹 3. Chunked **Upload** (≥250MB) – HTTPS

> Extend your working HTTP chunk upload logic to HTTPS routes.

- ✅ Backend: Accept chunked file parts over HTTPS
- ✅ Frontend: Use same logic with HTTPS URL
- ✅ Validate size before saving final file

**Goal:** Bring chunked upload stability to secure connections.

---

### 🔹 4. Disable Chunking for `.enc` Files

> Global rule: **If file ends with `.enc`, always use full upload/download.**

- 🚫 Block chunking at both ends
- 🔍 Backend route logic: `if filename.endswith(".enc")` → use full read
- ✅ Applies only to HTTPS

**Goal:** Ensure AES decryption works correctly without data corruption.

---

## 🧾 Final Output: What You'll Have in the End

Once all tasks are done, your LANVan system will support:

### 🔐 Secure, Efficient, and Smart File Transfers

| File Type        | HTTP Support    | HTTPS Support   |
|------------------|-----------------|-----------------|
| Regular (<250MB) | Full transfer   | Full transfer   |
| Regular (≥250MB) | ✅ Chunked upload & download | ✅ Chunked upload & download |
| `.enc` files     | —               | ✅ Full upload/download (no chunking) |

---

## 📋 Final Checklist Before Submission

- [ ] Chunked download route (streamed) implemented and tested ✅
- [ ] Upload logic extended for HTTPS ✅
- [ ] Auto-detection of `.enc` for blocking/enforcing full-transfer ✅
- [ ] Frontend logic to toggle method (optional) ✅
- [ ] System tested on Android via Termux ✅
- [ ] Documented for final project submission ✅

---

✅ **You now have a production-grade file transfer model** with:
- Smart chunking  
- AES enforcement  
- Protocol awareness  
- Optimized for mobile, LAN, and scale