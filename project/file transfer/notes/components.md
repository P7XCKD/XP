#  lanvan Project – Final Technical Components (current version)

---

## 🕓 Previous Version

1. **Flask**  
   - Used in the early prototype to implement basic routing and file handling.

2. **Gunicorn**  
   - Combined with Flask to simulate concurrent requests and test multi-threaded performance.

---

## ⚙️ Current Version

---

### 🔁 Backend Technologies

3. **FastAPI**  
   - Final backend framework with async routing and built-in API documentation.

4. **Uvicorn**  
   - ASGI server to run FastAPI on PC (during development and testing).

5. **Waitress**  
   - WSGI server to run FastAPI inside Termux on Android devices.

---

### 🌐 Frontend & UI

6. **HTML, CSS, JavaScript**  
   - Core browser-based interface supporting both desktop and mobile.

7. **Jinja2 Templates**  
   - Used to dynamically render file lists and content from the backend.

8. **AES Encryption Toggle**  
   - UI-based switch to optionally encrypt files before upload.

9. **Drag-and-Drop File Upload**  
   - Supports both single and multiple files with automatic detection and progress bars.

---

### 🔐 Security & Encryption

10. **AES-256-CBC File Encryption**  
    - Enabled only when frontend toggle is ON.  
    - Encrypts files using a 32-byte key and 16-byte IV (both hardcoded).  
    - Encrypted files are saved with `.enc` extension.  
    - Encrypted file metadata is tracked via a JSON file.  
    - Encryption is only applied to files ≤ 200MB to ensure smooth performance.

11. **Decryption on Download**  
    - Automatically decrypts `.enc` files on-the-fly during download.  
    - Decrypted content is streamed directly — not saved on the server.  
    - `.enc` extension is removed to restore original filename during download.

12. **Self-Signed HTTPS Support**  
    - TLS support via OpenSSL certificates (`cert.pem`, `key.pem`).  
    - Provides encrypted HTTPS access when enabled manually.

---

### 📂 Core Functional Features

13. **File Upload & Download**  
    - Handles both normal and encrypted files.  
    - Files are properly served and decrypted (if applicable) on-the-fly during download.

14. **Encrypted File Handling**  
    - Encrypted files are stored with `.enc` and logically separated using metadata.

---

### 📱 Android Automation

15. **Termux Shell Script**  
    - Runs the FastAPI backend using Waitress when executed.

16. **MacroDroid Automation**  
    - **Macro 1 – Launch LANVan:**  
      - Triggers the Termux shell script to start the LANVan server.  
    - **Macro 2 – Stop LANVan:**  
      - Stops the running LANVan server process cleanly.

---

### 🔗 LAN-Based Access

17. **Browser-Based UI**  
    - Fully web-based; runs on any device with a browser (mobile/desktop).  
    - No external apps or clients are required.

18. **Offline LAN Transfers**  
    - Devices communicate over local Wi-Fi or hotspot (Android ↔ Android, PC ↔ Android, etc.).

---

### ⚙️ Execution & Modes

19. **Hybrid Server Engine**

    - **Default Mode (HTTP):**  
      - Runs using plain HTTP for fastest file transfer without any encryption overhead.  
      - Suitable for trusted LAN environments.

    - **Secure Mode (HTTPS):**  
      - Activated by passing `https` as an argument during server launch.  
      - Enables TLS encryption using self-signed OpenSSL certificates.  
      - Supports AES encryption for uploads ≤ 200MB for performance balance and secure delivery.

---