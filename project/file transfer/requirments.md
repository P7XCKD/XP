# 🛠️ Secure LAN-Based File Transfer & Chat System – Windows Setup Guide

This guide outlines all required tools, libraries, and dependencies needed to build and run your Secure LAN-Based File Transfer & Chat System on a Windows machine using Python (Flask-based backend).

---

## ✅ 1. Python & Environment Setup

### 📌 Requirements:
- **Python 3.9+**
  - Download from: https://www.python.org/downloads/windows/
  - ✅ Ensure **“Add Python to PATH”** is checked during installation.

- **pip** (Included with Python)

- **(Optional but Recommended)** Create a Virtual Environment:
  ```bash
  python -m venv venv
  venv\Scripts\activate
  ```

---

## ✅ 2. Required Python Libraries

Install core backend dependencies:
```bash
pip install flask flask-socketio eventlet qrcode
```

### 🔧 Library Breakdown

| Library           | Purpose                            |
|------------------|-------------------------------------|
| `flask`          | Core web framework for routing      |
| `flask-socketio` | Real-time LAN chat via WebSocket    |
| `eventlet`       | Async engine required by SocketIO   |
| `qrcode`         | QR code generation from IP/URLs     |
| `werkzeug.utils` | Secure filename handling (comes with Flask) |

---

## ✅ 3. SSL Certificate Tool (for HTTPS Support)

### 📌 Requirement:
- **OpenSSL for Windows**
  - Download: https://slproweb.com/products/Win32OpenSSL.html
  - Install the **Full** version (Win64 or Win32 based on your system)

### 📌 Generate Self-Signed Certificate:
```bash
openssl req -x509 -newkey rsa:4096 -keyout key.pem -out cert.pem -days 365 -nodes
```

> 📂 Place `key.pem` and `cert.pem` in your project root folder.

---

## ✅ 4. Frontend Static Assets

Use any of the following frontend frameworks via CDN:

### 📌 Option 1: Bootstrap 5 (Responsive Design)
```html
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
```

### 📌 Option 2: Tailwind CSS (Utility-first)
```html
<script src="https://cdn.tailwindcss.com"></script>
```

---

## ✅ 5. WebSocket Client (Chat)

### 📌 Socket.IO Client for Browser
Add this to your HTML:
```html
<script src="https://cdn.socket.io/4.7.2/socket.io.min.js"></script>
```

---

## ✅ 6. Folder Structure

Create the following folders in your project root:
```
/project-root
├── /uploads          # For received/uploaded files
├── /templates        # Jinja2 HTML templates
├── /static           # CSS, JS, QR images
├── app.py            # Main Flask app
├── cert.pem          # SSL cert
├── key.pem           # SSL private key
```

---

## ✅ 7. Development Notes

- Access app over LAN by using:
  ```bash
  https://<YOUR_LOCAL_IP>:5000
  ```

- Run Flask server with SSL context:
  ```python
  if __name__ == '__main__':
      socketio.run(app, host='0.0.0.0', port=5000, ssl_context=('cert.pem', 'key.pem'))
  ```

- Ensure your firewall allows Python to listen on port `5000`.

- Trust the self-signed cert manually in each LAN browser (on mobile/PC).

---

## 🧠 Final Checks

- ✅ Python and pip installed
- ✅ Flask + dependencies installed
- ✅ OpenSSL-generated certs present
- ✅ Firewall open for LAN access (port 5000)
- ✅ Browsers accept cert or bypass warning
- ✅ Folder structure matches above

---

## ✅ Optional (Dev Tools)

- **VS Code / PyCharm** – IDE for development
- **Postman / Insomnia** – Test endpoints
- **Ngrok (optional)** – For testing outside LAN (not needed for local project)