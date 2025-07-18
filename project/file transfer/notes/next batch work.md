# ✅ LANVan Project Plan – Status + Next Steps

---

## ✅ 1. Default to HTTP Server Only (High Performance)

### 🔧 Implementation Plan:
- `python run.py` → Runs HTTP server (e.g., port 8000)
- `python run.py https` → Runs HTTPS server (e.g., port 8443 with certs)
- AES encryption toggle will be **disabled when using HTTP**
  - ⚠️ No need to disable encryption logic—just hide/disable the toggle button in UI when `location.protocol === 'http:'`

### ✅ Final Verdict:
- ✔ Performance optimized  
- ✔ Compatibility ensured  
- ✔ Fully agreed and locked in

---

## ✅ 2. Global AES Behavior & UX

### 🔒 New Rules:
- Any file uploaded with AES (on any device) is encrypted
- All other clients (even if AES toggle is OFF) will:
  - Detect the file is encrypted via filename or metadata
  - Automatically decrypt during download (AES key is hardcoded)
- No need for global AES state
  - AES is now **file-specific**, not **device-wide**

### 💡 UI Display Enhancements:
- Encrypted files:
  - Show a **🔒 lock icon**
  - Use a **green-themed color** (e.g., green background, border, or filename highlight)
- File should support **multiple downloads**, not get deleted after first download

### ✅ Final Verdict:
- ✔ Logical  
- ✔ Clean UX  
- ✔ No confusion across devices  
- ✔ AES toggle is now upload-only decision

---

## ⚠️ 3. Download Resume Support

### 🔍 Current Problem:
- Browser "Save As..." or download fails if interrupted
- User can’t resume partially downloaded files
- Frustrating for large files over hotspot

### 🛠️ What’s Needed:
- Enable `Range` header handling in FastAPI download route:
  ```python
  range_header = request.headers.get('range')
  ```
- Respond with:
  - `206 Partial Content`
  - Proper `Content-Range` headers
- Stream only the requested byte range
- 🔧 Will require rework of current file streaming logic

### ⏭ Flagged as:
- 🟡 Next major improvement (after current fixes)

---

## 🧩 Summary: LANVan Status Alignment

| Task                                           | Status       |
|------------------------------------------------|--------------|
| HTTP default with no AES toggle                | ✅ Done       |
| HTTPS optional via `python run.py https`       | ✅ Done       |
| AES is file-specific                           | ✅ Done       |
| Multi-download support for encrypted files     | 🔄 To do      |
| UI icon + color for AES files                  | 🔄 To do      |
| Auto-detect encrypted files & decrypt          | ✅ Done       |
| Resume download support                        | ⏭️ Planned    |

---

## ✅ Let Me Know If You Want:
- Updated `run.py` logic for HTTP/HTTPS control
- Updated `routes.py` logic to support repeat downloads
- Updated frontend JS + CSS to display AES lock icon with green theme
- Partial content (`Range`) support template for resume downloads

**Just say the word and we roll!**