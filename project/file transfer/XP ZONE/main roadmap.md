## ✅ PROJECT OVERVIEW

***

-   **Title**: Secure LAN-Based File Transfer & Chat System
    
-   **Type**: Offline Local Network (No Internet)
    
-   **Backend**: Flask (Python, HTTPS optional, runs on PC or Termux on Android)
    
-   **Frontend**: HTML/CSS/JavaScript + Jinja (served by Flask)
    
-   **Mobile Runtime**: Termux with browser-based UI (no Flutter app)
    
-   **Connection**: Over LAN (Wi-Fi or hotspot) using HTTP or HTTPS
    
-   **Android Integration**:
    
    -   Launched via MacroDroid, Shortcut Creator, or Termux Widget
        
    -   Headless Flask server runs in Termux
        
    -   Access via browser (Chrome/Firefox)
        
-   **Control (Android)**: Via Termux + Shortcuts (MacroDroid / Quick Launch)
    
-   **Cross-device**: Android ↔ Android / PC ↔ Android / PC ↔ PC (browser-based)
    
-   **No Flutter app**, no cloud, **pure local web app**
    
-   **Extras**:
    
    -   ✅ QR Code support for connection info
        
    -   ✅ Cross-device compatible UI
        

## 🗓️ UPDATED 16-WEEK ROADMAP WITH GUI & TESTING PHASES

***

### 🟩 PHASE 1: Core Flask App (Web UI & Backend) – Weeks 1 to 5

#### **Week 1: Flask Server Core Setup**

-   Create Flask folder structure: `/routes`, `/static`, `/templates`, `/uploads`, `/logs`
    
-   Implement HTTP + optional HTTPS (OpenSSL self-signed)
    
-   Add routes: `/`, `/upload`, `/download`, `/clipboard`, `/connect`
    
-   Test local LAN access (PC & Android)
    
-   ✅ Begin **Basic GUI** (homepage, upload form)
    
-   ✅ **Testing:** Server access + route validation
    

#### **Week 2: File Upload/Download System**

-   Upload validation: file size limit, extension check
    
-   Download interface: file list with metadata
    
-   Progress bars via JavaScript (AJAX)
    
-   Add file transfer logs
    
-   ✅ Expand **GUI** (progress bars, file list)
    
-   ✅ **Testing:** File transfer + upload stability
    

#### **Week 3: Clipboard Sharing + QR Connect**

-   Implement clipboard API and JS copy/paste
    
-   Add QR code generator (IP, port, HTTP/HTTPS)
    
-   Web UI scans QR for device connection
    
-   ✅ Update **GUI** (QR code page, clipboard input)
    
-   ✅ **Testing:** QR scan + clipboard exchange
    

#### **Week 4: UI Improvements + Error Handling**

-   Responsive mobile UI
    
-   Display server status, IP, mode
    
-   Handle errors (e.g. too large file, invalid QR)
    
-   Browser compatibility test
    
-   ✅ Improve **GUI** design responsiveness
    
-   ✅ **Testing:** UI on Android/PC (various browsers)
    

#### **Week 5: Secure Defaults + Code Cleanup**

-   Toggle HTTPS via CLI/config
    
-   Refactor and separate upload/download permissions
    
-   Mobile layout enhancements
    
-   ✅ Finish **Basic GUI Phase**
    
-   ✅ **Testing:** All features, LAN transfer
    

#### ✅ **Midpoint Testing: Week 5.5**

-   Cross-device full functionality test:
    
    -   PC ↔ Android
        
    -   Android ↔ Android
        
    -   HTTPS toggle
        
    -   File, clipboard, QR flow
        

***

### 🟪 PHASE 2: Termux Automation & Integration – Weeks 6 to 10

#### **Week 6: Termux Flask Setup**

-   Install Python, Flask, pip, termux-api
    
-   Start Flask server via shell script
    
-   Test localhost and LAN IP access
    
-   ✅ **Testing:** Server run/restart
    

#### **Week 7: Android Launch Integration**

-   Setup MacroDroid or Termux Widget
    
-   Auto-open browser after server launch
    
-   Add wake lock or background flag
    
-   ✅ **Testing:** One-tap shortcut flow
    

#### **Week 8: QR Integration on Android**

-   Flask route for QR code with metadata
    
-   Display on browser for scan
    
-   Bonus: Tap shortcut → auto browser open
    
-   ✅ **Testing:** QR reliability, auto-connection
    

#### **Week 9: Termux Reliability Testing**

-   Handle reboot, crash, SSL errors, port conflict
    
-   Create fallback log system
    
-   ✅ **Testing:** Multiple restarts, failover cases
    

#### **Week 10: Mobile Optimization**

-   Improve button spacing, layout on small screens
    
-   Add visual feedback (upload success, clipboard sent)
    
-   Add toggle for HTTP/HTTPS, light/dark mode
    
-   ✅ **Testing:** UI stability, touch usability
    

***

### 🗭 PHASE 3: Advanced Features (Optional) – Weeks 11 to 14

#### **Week 11: LAN Chat System**

-   Add Flask-SocketIO (WebSocket support)
    
-   Real-time chat UI with sender tag (IP/device)
    
-   Persist recent messages
    
-   ✅ **Testing:** Real-time chat stability
    

#### **Week 12: Bulk File Handling**

-   Drag-drop upload in web UI
    
-   Multiple upload bars
    
-   Backend: multiple file processing loop
    
-   ✅ **Testing:** Bulk + mobile compatibility
    

#### **Week 13: Smart QR Mode**

-   QR now includes metadata: device type, timestamp
    
-   Show QR content preview before scan
    
-   Add QR image download button
    
-   ✅ **Testing:** Metadata handling in QR scan
    

#### **Week 14: File Encryption (Optional)**

-   AES-256 encryption (pycryptodome)
    
-   User-provided password via clipboard or QR
    
-   Auto decrypt on download
    
-   ✅ **Testing:** Encrypted transfer flow
    

***

### 🟨 PHASE 4: Finalization & Submission – Weeks 15 to 16

#### **Week 15: Final Full Testing**

-   Re-run all LAN + QR + clipboard tests
    
-   Finalize browser/device compatibility
    
-   Checklist-based feature validation
    
-   ✅ **Testing:** All edge cases, port crashes, bad QR
    

#### **Week 16: Packaging + Final GUI Polish**

-   Complete clean & styled GUI with:
    
    -   Animations, transitions
        
    -   Icons, guides
        
    -   Tooltip hints
        
-   Write guide pages + help overlays
    
-   Create ZIP: code + docs + screenshots
    
-   Prepare video demo + screenshots
    

***

***




***

## 🔧 TECHNOLOGY DESIGN BY PHASE

***

### 🟩 PHASE 1: Flask Web App Core (Weeks 1–5)

| Component | Technology/Tool | Purpose |
| --- | --- | --- |
| **Python Backend** | Flask | Core server with all logic and routes |
| **Security** | OpenSSL + Python `ssl` module | Self-signed HTTPS for encryption |
| **Web UI** | HTML, CSS, JS + Jinja2 | Dynamic, responsive frontend |
| **File Transfer** | Flask + JavaScript (AJAX) | Upload/download with validation, size limits, and progress |
| **Clipboard Share** | Flask API + JS Clipboard API | Send/receive text between devices |
| **QR Code Generator** | Python `qrcode` | Encodes IP/port metadata for fast connection |
| **Mobile Support** | Responsive Design + Touch-Friendly UI | Ensures mobile-first user experience |
| **Cross-device Test** | LAN testing on different OS/browser | Ensure compatibility across platforms |

***

### 🟧 PHASE 2: Termux Android Hosting + Automation (Weeks 6–10)

| Component | Technology/Tool | Purpose |
| --- | --- | --- |
| **Termux** | Termux app (F-Droid) | Hosts the Python/Flask app directly on Android |
| **Python/Flask in Termux** | Installed via `pkg` and `pip` | Enables portable web server |
| **Termux:API (optional)** | `termux-api` package | Access Android features (get IP, vibrate, etc.) |
| **HTTPS in Android** | Serve Flask with SSL | Secure connection in browser |
| **Browser Launching** | MacroDroid / Shortcut Launcher | Automates opening app in browser |
| **HTTPS Certificates** | OpenSSL (Termux) | Generate locally trusted self-signed certs |
| **Browser Access** | Chrome / Firefox / Kiwi (Mobile Browsers) | UI access on Android or other LAN devices |
| **User Interaction** | Mobile browser + Floating launcher | User can tap a shortcut to start server and access the UI |

***

### 🟦 PHASE 3: Advanced Add-ons (Weeks 11–14)

| Feature | Technology | Purpose |
| --- | --- | --- |
| **LAN Chat** | Flask-SocketIO + WebSocket + JS frontend | Real-time text messaging on local network |
| **Multi-file Transfer** | JS drag-drop API + Flask | Bulk upload/download, progress tracking |
| **Smart QR** | Python `qrcode` + JSON metadata | QR with metadata (device, timestamp, clipboard or file intent) |
| **File Encryption** | Python `pycryptodome` (AES) + JS UX | Encrypt before upload, decrypt after download with password sharing |
| **QR Clipboard Pairing** | JSON QR with encryption key or data | Share encrypted clipboard or key securely |
| **Download Queue** | Flask Queue / Threading | Prevent overload from large/bulk downloads |

***

### 🟨 PHASE 4: Final Testing & Packaging (Weeks 15–16)

| Component | Technology/Tool | Purpose |
| --- | --- | --- |
| **Testing Tools** | Manual LAN testing, multi-device tests | Validate compatibility and features |
| **Demo Scripts** | Bash + MacroDroid + Browser | Auto-run demo on Android |
| **Video Recording** | AZ Screen Recorder / OBS | For documentation and video submission |
| **Docs Generation** | Markdown / Word + Diagrams.net | Report, system diagram, README, submission-ready material |
| **Packaging** | ZIP all code + certs + logs | Final bundle for project submission |

***

## 📲 NO FLUTTER APP NEEDED!

-   The web app is **100% responsive** and runs on any device browser (Android, iOS, PC)
    
-   On Android, the server is run via **Termux**, and accessed through Chrome or Firefox
    
-   You can automate starting Flask server + opening browser via:
    
    -   Termux Widget
        
    -   MacroDroid Shortcut
        
    -   Nova Launcher / Shortcut Maker
        

***

## ✅ ALL MAJOR TOOLS RECAP

| Layer | Tools/Tech Used |
| --- | --- |
| **Backend** | Python, Flask, Flask-SocketIO |
| **Frontend** | HTML, CSS, JS, Jinja |
| **Encryption** | PyCryptodome (AES) |
| **QR Support** | Python `qrcode`, JS Scanner |
| **Clipboard** | JavaScript Clipboard API |
| **Browser** | Chrome, Firefox, Kiwi (mobile) |
| **Host on Android** | Termux, OpenSSL, Termux API |
| **Automation** | MacroDroid, Termux Widget, Shortcut apps |

***
Here's the updated **“Overall Difficulty Rating”** section, including more detailed notes and breakdowns for each phase. It also includes the **three pending deliverables** as clearly outlined sections.

***

## ✅ **Overall Difficulty Rating (Per Phase)**

| Phase | Title | Difficulty | Notes |
| --- | --- | --- | --- |
| 🟩 Phase 1 | Flask Web App Core | **5/10** | Covers Flask routing, file uploads/downloads, clipboard, QR generation, and basic responsive UI. Mostly beginner to intermediate level with AJAX/JS interactions. Well-supported by Flask docs and templates. |
| 🟪 Phase 2 | Termux Hosting + Android Integration | **6.5/10** | Involves automating Termux scripts, background Flask server, and Android integrations (MacroDroid/shortcuts). Mobile constraints and file permissions slightly tricky. Testing and fallback systems help reduce risk. |
| 🗭 Phase 3 | Optional Advanced Features | **7–8/10** | WebSockets (real-time chat), bulk uploads, smart QR, and AES-256 encryption raise complexity. Requires deeper JS (for chat/UI), and Python cryptography knowledge. These are modular and can be skipped safely if needed. |
| 🟨 Phase 4 | Testing + Final Submission | **4/10** | Writing guides, packaging the app, and polishing the UI. Not difficult but time-consuming. Focus is on completeness and stability across platforms. |

***

## 🔁 Flask API Route Spec Sheet (All Core + Optional)

| Route | Method | Description | Request / Params | Response |
| --- | --- | --- | --- | --- |
| `/` | GET | Homepage | –   | Renders homepage (Jinja2) |
| `/upload` | POST | Upload one or more files | FormData (`files[]`) | JSON success/error, file info |
| `/download/<fn>` | GET | Download file | File name in URL | File stream / 404 |
| `/clipboard` | GET/POST | Share clipboard content | `POST`: `{ text }``GET`: Returns text | JSON / plain text |
| `/connect` | GET | Show QR code with connection info | –   | Renders QR template |
| `/qr-meta` | GET | Smart QR code with device info (Phase 3) | –   | Image (QR) |
| `/chat` | WS  | WebSocket endpoint for real-time chat | Message payload | JSON/chat stream |
| `/aes/upload` | POST | Upload encrypted file (Phase 3 optional) | Encrypted file, password via clipboard | JSON status |
| `/aes/download` | POST | Download + decrypt with password | File ID, password | File or error |

***

## 🧠 Final Security Design + AES Encryption Plan

### 🔒 Basic Security Practices (Default in Core)

-   File size limits, extension allowlist
    
-   HTTPS support via self-signed certs
    
-   Separated routes for uploads and downloads
    
-   Logs for uploads + user IP (if needed)
    

### 🛡️ AES-256 (Optional)

-   Python `pycryptodome` library
    
-   Encrypt on upload using password (PBKDF2)
    
-   Store encrypted blob + metadata
    
-   Password shared via clipboard or QR code
    
-   Decrypt on demand during download
    
-   No password = file inaccessible
    

### 📄 Encrypted File Metadata:

-   Original filename
    
-   Upload timestamp
    
-   SHA-256 hash (optional for integrity)
    
-   Encrypted blob size
    

***

## 📱 MacroDroid / Tasker Logic Template

> Works on rooted or non-root Android phones using MacroDroid + Termux + Shortcut Creator

### 🔄 Startup Macro

**Trigger:** Home screen shortcut OR charger connected  
**Actions:**

1.  Run shell: `termux-wake-lock && python /data/data/com.termux/files/home/project/app.py`
    
2.  Wait 3–5 sec
    
3.  Launch browser with local IP URL: `http://192.168.x.x:5000`
    
4.  Optional: Show toast / vibration
    

### ⚠️ Error Handling

-   Add fallback shell: kill existing Flask instance
    
-   Log crash output via `>> log.txt`
    

### 🔚 Shutdown Macro (optional)

-   Trigger: screen off or disconnect
    
-   Action: kill Python/Flask process, release wake-lock
    

***

