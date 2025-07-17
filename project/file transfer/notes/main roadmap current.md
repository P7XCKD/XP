

## ✅ PROJECT OVERVIEW (FastAPI Version)

***

-   **Title**: Secure LAN-Based File Transfer & Chat System
    
-   **Type**: Offline Local Network (No Internet)
    
-   **Backend**: FastAPI (Python, HTTPS optional, runs on PC or Android via Termux)
    
-   **Frontend**: HTML/CSS/JavaScript + Jinja2 (served by FastAPI using `Jinja2Templates`)
    
-   **Mobile Runtime**: Termux with headless FastAPI server + browser-based UI
    
-   **Connection**: Over LAN (Wi-Fi or hotspot) via HTTP or HTTPS
    
-   **Automation (Android)**: Via MacroDroid, Termux Widget, or Shortcut Creator
    
-   **Cross-device Support**: Android ↔ Android / PC ↔ Android / PC ↔ PC using browser
    
-   **No Flutter app**, no cloud — purely local, cross-platform web app
    
-   **Extras**:
    
    -   ✅ QR Code support (LAN info + metadata)
        
    -   ✅ AES encryption (optional)
        
    -   ✅ WebSocket LAN chat (optional)
        
    -   ✅ Mobile-first UI + clipboard sharing
        

***

## 🗓️ UPDATED 16-WEEK ROADMAP (FASTAPI EDITION)

### 🟩 PHASE 1: Core FastAPI Web App – Weeks 1 to 5

#### Week 1: FastAPI Setup & File Routing

-   Project structure: `/routes.py`, `/static`, `/templates`, `/uploads`, `/scripts`
    
-   Setup Uvicorn + HTTPS via OpenSSL (optional)
    
-   Implement core endpoints: `/`, `/upload`, `/download/{filename}`, `/clear`, `/delete/{filename}`
    
-   ✅ Testing: PC ↔ Android file access
    

#### Week 2: Clipboard + QR + Home UI

-   Clipboard sharing via `/clipboard` (`GET` & `POST`)
    
-   QR code endpoint with server IP + port (`/connect`)
    
-   ✅ Mobile-friendly homepage (Jinja2 template)
    
-   ✅ Testing: Clipboard sync, QR connect
    

#### Week 3: Responsive Web UI + Error Handling

-   Add mobile-first layout + JS interactivity
    
-   Show IP, port, encryption toggle, clipboard tools
    
-   Handle upload errors, invalid QR, expired links
    
-   ✅ Testing: UI polish on Chrome, Firefox
    

#### Week 4: Download Stream + Upload Limits

-   Implement streaming response for download
    
-   Add file size limit, type validation
    
-   JS: Upload progress bar, success toast
    
-   ✅ Testing: Speed, bulk file stability
    

#### Week 5: Cleanup + Feature Toggle Config

-   Create `config.py` (enable/disable encryption, chat)
    
-   Finalize HTTPS toggle and QR content structure
    
-   ✅ Testing: QR+Clipboard+Upload flow fully
    

***

### 🟪 PHASE 2: Termux Automation & Mobile Hosting – Weeks 6 to 10

#### Week 6: Android FastAPI Setup

-   Install Python, Uvicorn, Termux dependencies
    
-   Generate certs with OpenSSL (self-signed)
    
-   Start server: `uvicorn main:app --host 0.0.0.0`
    
-   ✅ Testing: LAN access from Android + PC
    

#### Week 7: MacroDroid / Shortcut Automation

-   One-tap launcher (Termux command + browser open)
    
-   Add wake lock, error toast, kill old process
    
-   ✅ Testing: Fully automated start
    

#### Week 8: Android QR + IP Fetching

-   Dynamic QR includes IP, HTTPS toggle, device type
    
-   Smart QR UI shows metadata before scan
    
-   ✅ Testing: Android ↔ Android QR join flow
    

#### Week 9: Failover & Crash Handling

-   Log server crash output to file
    
-   Auto restart on port error
    
-   ✅ Testing: Reboot/resume scenarios
    

#### Week 10: Mobile UI Optimization

-   Fix layout: small screen spacing, input sizing
    
-   Add feedback: upload complete, clipboard synced
    
-   ✅ Testing: Android Firefox/Chrome performance
    

***

### 🟦 PHASE 3: Optional Advanced Features – Weeks 11 to 14

#### Week 11: LAN Chat (WebSocket)

-   `WebSocketRoute` via FastAPI for `/chat`
    
-   JS real-time chat UI, display sender IP
    
-   ✅ Testing: Chat stability, fallback
    

#### Week 12: Multi-file Uploads

-   Drag-drop multiple files → JS progress bars
    
-   Backend: handle array of files
    
-   ✅ Testing: Bulk flow, mobile upload
    

#### Week 13: Smart QR Metadata

-   QR includes JSON: type, device, IP, timestamp
    
-   Pre-scan preview + download as image
    
-   ✅ Testing: Metadata integrity
    

#### Week 14: AES Encryption Flow (Optional)

-   Encrypt uploaded file with password (PyCryptodome)
    
-   Send password via clipboard/QR
    
-   Decrypt before download
    
-   ✅ Testing: Encrypted roundtrip
    

***

### 🟨 PHASE 4: Final Polish + Packaging – Weeks 15 to 16

#### Week 15: Cross-device Testing

-   Full system validation:
    
    -   PC ↔ Android
        
    -   HTTPS on/off
        
    -   Chat + encryption toggle
        
-   ✅ Testing: UI, LAN, QR, Clipboard
    

#### Week 16: Docs + Packaging

-   Style UI with icons, transitions, tooltips
    
-   Generate PDF docs + ZIP bundle (code, certs, screenshots)
    
-   Demo video + Markdown guide
    

***

## 🔧 TECHNOLOGY STACK (FASTAPI VERSION)

| Layer | Technology/Tool | Purpose |
| --- | --- | --- |
| **Backend** | FastAPI + Uvicorn | Async HTTP server, lightweight and fast |
| **HTTPS** | OpenSSL + FastAPI `ssl` context | Encrypted LAN communication |
| **Frontend** | HTML, CSS, JS + Jinja2 | Browser-based responsive UI |
| **File Transfer** | Upload with `UploadFile`, Download with `StreamingResponse` | Efficient async I/O |
| **Clipboard** | `/clipboard` route + JS clipboard API | Text sync |
| **QR Code** | Python `qrcode` + JSON | Smart connect metadata |
| **Android Hosting** | Termux + MacroDroid + Shortcut Creator | Portable mobile server |
| **Encryption (opt)** | `pycryptodome` (AES-256) | Optional file security |
| **Chat (opt)** | FastAPI WebSockets + JS | LAN chat |
| **UI Testing** | Chrome, Firefox, Edge (Mobile/Desktop) | Cross-platform UI validation |

***

## 🔁 FastAPI Route Spec Sheet (Updated)

| Route | Method | Description |
| --- | --- | --- |
| `/` | GET | Home UI – file list, clipboard, QR tools |
| `/upload` | POST | Upload one or more files |
| `/download/{filename}` | GET | Download file (stream) |
| `/delete/{filename}` | GET/POST | Delete specific file |
| `/clear` | GET | Clear all uploaded files |
| `/clipboard` | GET/POST | Send/receive clipboard text |
| `/connect` | GET | Show QR code (IP, HTTPS flag, metadata) |
| `/chat` | WebSocket | Optional chat system |
| `/aes/upload` | POST | Upload encrypted file |
| `/aes/download` | POST | Download & decrypt file |

***

## 🛡️ Final Security Design (FastAPI)

### Core Security

-   HTTPS (self-signed, toggleable)
    
-   File size/type restrictions
    
-   File name validation
    
-   Encrypted QR payload (Phase 3)
    
-   No internet or cloud dependency
    

### AES-256 Encryption (Optional)

-   Encrypt file before upload
    
-   Decrypt on download with password
    
-   Clipboard or QR password sync
    
-   Uses PyCryptodome AES-CBC with PBKDF2-HMAC
    

***

## ⚙️ MacroDroid / Termux Automation (FastAPI)

### 📲 Startup Shortcut

**Trigger**: Home icon  
**Actions**:

1.  `termux-wake-lock`
    
2.  `uvicorn main:app --host 0.0.0.0 --port 8000`
    
3.  Wait 3 seconds
    
4.  Open browser: `http://192.168.x.x:8000`
    

### 🛑 Shutdown Macro

**Trigger**: Screen off or exit app  
**Action**: Kill `uvicorn` + release wake lock

***

## ✅ Final Difficulty Rating (FastAPI Version)

| Phase | Title | Difficulty | Notes |
| --- | --- | --- | --- |
| 🟩 Phase 1 | FastAPI Core + UI | 5/10 | Core routes, templates, and file handling |
| 🟪 Phase 2 | Android Hosting + Automation | 6.5/10 | Termux, automation, and mobile UX |
| 🟦 Phase 3 | Chat + Encryption | 7.5–8/10 | WebSockets, AES, multi-upload |
| 🟨 Phase 4 | Final Polish | 4/10 | Docs, video, ZIP, UI polish |

***

Would you like this formatted into a **Word doc**, **Markdown file**, or added as a **canvas document** for live updates?