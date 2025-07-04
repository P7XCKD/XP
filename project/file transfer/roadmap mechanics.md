# 🛠️ Implementation Roadmap: Secure LAN-Based File Transfer & Chat System

This roadmap outlines **how** the project will be built using Flask (Python) and other technologies, along with what’s pre-built and what you need to write.

---

## 🚧 Project Implementation Roadmap (Step-by-Step)

### ✅ Phase 1 – Initial Setup (Week 1–2)

#### 🔹 1. Create Project Structure
- Create folders:
  ```
  /project-root
    ├── /uploads
    ├── /templates
    ├── /static
    └── app.py
  ```
- `uploads/`: store all received files  
- `templates/`: for HTML files (using Jinja2)  
- `static/`: for CSS, JS, and optional QR codes  

#### 🔹 2. Setup Flask App
- Install Flask:
  ```bash
  pip install flask flask-socketio eventlet
  ```
- Sample `app.py`:
  ```python
  from flask import Flask, render_template, request, send_from_directory
  import os

  app = Flask(__name__)
  UPLOAD_FOLDER = 'uploads'
  os.makedirs(UPLOAD_FOLDER, exist_ok=True)

  @app.route('/')
  def index():
      return render_template('index.html')
  ```

---

### ✅ Phase 2 – Core File Transfer System (Week 2)

#### 🔹 3. File Upload Route
- Use Flask's `request.files` to receive uploaded files
- Save them with `secure_filename`

#### 🔹 4. File Download Route
- Use `send_from_directory()` to serve files
- List available files on homepage

#### 🔹 5. HTTPS Security
- Generate self-signed SSL cert:
  ```bash
  openssl req -x509 -newkey rsa:4096 -keyout key.pem -out cert.pem -days 365 -nodes
  ```
- Use in Flask:
  ```python
  if __name__ == '__main__':
      app.run(host='0.0.0.0', port=443, ssl_context=('cert.pem', 'key.pem'))
  ```

---

### ✅ Phase 3 – Web UI + Mobile Support (Week 3)

#### 🔹 6. HTML Frontend
- Basic upload form
- File list table
- Mobile responsive using Bootstrap or Tailwind

#### 🔹 7. Upload Progress
- Use JS + AJAX to show progress
- Handle via `XMLHttpRequest.upload.onprogress`

---

### ✅ Phase 4 – Feature Enhancements (Week 4)

#### 🔹 8. Generate QR Code for File Portal
- Install Python library:
  ```bash
  pip install qrcode
  ```
- Generate from local IP:
  ```python
  import qrcode
  img = qrcode.make("https://192.168.1.100")
  img.save("static/qr.png")
  ```

#### 🔹 9. Show Recent File List
- Use `os.listdir()` and `os.path.getmtime()` for timestamps
- Sort by time descending

---

### ✅ Phase 5 – Optional Add-ons (Week 5+)

#### 🔹 10. LAN Chat System
- Use Flask-SocketIO and WebSocket events
- Events: `@socketio.on('message')`

#### 🔹 11. Clipboard/Text Sharing
- JS Clipboard API + WebSocket
- Simple text area to send/receive copy-paste content

#### 🔹 12. Password-Protected Downloads
- Add a prompt in HTML
- Store passwords with file metadata (in JSON or SQLite)

---

### ✅ Phase 6 – Testing & Packaging (Week 6)

- Test on Windows and mobile devices
- Confirm HTTPS cert trust
- Optional: convert to `.exe` using `pyinstaller`
- Write user manual & demo video

---

# 🔍 Pre-built Features vs What You Write

| Feature / Task | Pre-built Functionality Available? | What You Need to Do |
|----------------|------------------------------------|----------------------|
| **Flask server setup** | ✅ Yes | Just import Flask, write a few route functions |
| **LAN access (`0.0.0.0`)** | ✅ Yes | Just pass `host='0.0.0.0'` when running app |
| **Self-signed SSL** | ✅ OpenSSL CLI & Flask supports certs | Use OpenSSL to generate certs once, Flask handles HTTPS with `ssl_context` |
| **File Upload** | ✅ `request.files[]`, `secure_filename()` | Use built-in Flask functions, just save files to your folder |
| **File Download** | ✅ `send_from_directory()` | Just use this Flask function to send files to browser |
| **HTML UI** | ❌ You write it | You’ll write basic HTML pages (form for upload, list for downloads) |
| **Upload progress bar** | 🔶 Partially | You need to write AJAX + JS to track and show progress (I’ll give code) |
| **QR Code generation** | ✅ Python `qrcode` library | Use 2–3 lines of code to generate image from LAN URL |
| **Real-time chat** | ✅ Flask-SocketIO + WebSockets | Use event decorators (`@socketio.on`) — just copy working examples |
| **Clipboard sharing** | 🔶 Partially | Browser provides JS APIs, but you need to wire it with WebSocket |
| **Mobile responsive UI** | ✅ Bootstrap/Tailwind handle this | Just use their classes, no extra coding needed |
| **Recent file list** | ✅ Python `os` module | Use `os.listdir()` + `getmtime()` for last modified times |
| **Password-protect downloads** | ❌ Not built-in | You write simple logic (check password before file download) |

---

# 🔧 Examples of Built-in / One-liner Functionality

### 📄 File Upload (Flask):
```python
from flask import request
file = request.files['file']
filename = secure_filename(file.filename)
file.save(os.path.join('uploads', filename))
```

### 📥 File Download:
```python
from flask import send_from_directory
@app.route('/download/<filename>')
def download_file(filename):
    return send_from_directory('uploads', filename)
```

### 🔐 HTTPS Run:
```python
app.run(host='0.0.0.0', port=443, ssl_context=('cert.pem', 'key.pem'))
```

### 💬 Chat Event with Flask-SocketIO:
```python
@socketio.on('message')
def handle_message(msg):
    send(msg, broadcast=True)
```

### 📷 QR Code:
```python
import qrcode
img = qrcode.make('https://192.168.1.100')  # LAN IP
img.save('static/qr.png')
```

---

# ✅ TL;DR Summary

You are **not coding the full logic from scratch**.  
You are **orchestrating** everything:
- Using **Flask’s built-in** routing, request handling, and SSL support
- Using **pre-built libraries** like `qrcode`, `Flask-SocketIO`
- Writing **some glue code** (HTML templates, JS for upload progress, etc.)

It’s **100% student-feasible**, and you won’t be reinventing the wheel — just assembling it smartly.

---

## note the current version will require laptop acting as host to use the application
***
# ⚙️ Project Mechanics – How You Will Build It (Without Mobile Yet)

---

## 🔸 1. **Flask Web Server Setup**

**Purpose:** To serve the frontend (upload/download/chat) and handle backend logic.

### Tasks:
- Install Flask via pip (`pip install flask flask-socketio`)
- Create `app.py` with:
  - `@app.route("/")` → for home page
  - `@app.route("/upload", methods=["POST"])` → for file uploads
  - `@app.route("/download/<filename>")` → for file downloads

**Why Flask?**
- Lightweight
- Easy routing
- Works perfectly for LAN hosting

---

## 🔸 2. **Enable LAN Access**

**Purpose:** So devices on the same Wi-Fi/router can connect.

### How:
- Run Flask app with `host="0.0.0.0"` to listen on all interfaces.
- Get your device IP (e.g. `192.168.1.5`) and access it from other devices:  
  `https://192.168.1.5:5000`

---

## 🔸 3. **Add HTTPS Security with Self-Signed SSL**

**Purpose:** To secure file/chat data over LAN using HTTPS (even without internet).

### How:
- Use **OpenSSL** to generate a self-signed certificate:
  ```bash
  openssl req -x509 -newkey rsa:4096 -keyout key.pem -out cert.pem -days 365 -nodes
  ```
- Modify `app.run()` to:
  ```python
  app.run(host="0.0.0.0", port=5000, ssl_context=("cert.pem", "key.pem"))
  ```
- Manually **trust the cert** in the browser of each device.

---

## 🔸 4. **Build the Frontend UI (HTML + CSS + JS)**

**Purpose:** Web-based interface to upload/download/chat files.

### Key Screens:
- **Upload page**: drag-drop area + file picker
- **File list page**: show uploaded files with download buttons
- **Chat window**: real-time messaging using Socket.IO

### Tools:
- Bootstrap or TailwindCSS for layout
- JavaScript + AJAX for upload progress

---

## 🔸 5. **File Upload & Download Logic**

**Purpose:** Handle files sent from user and allow safe retrieval.

### Upload:
- Use HTML `<form enctype="multipart/form-data">`
- In `app.py`, handle file with `request.files`
- Save it to `/uploads` folder securely

### Download:
- Use `send_from_directory()` in Flask to allow downloading
- Protect against path traversal (`secure_filename()` from `werkzeug.utils`)

---

## 🔸 6. **File List / History Display**

**Purpose:** Show uploaded files in browser dynamically.

### Mechanics:
- Store file metadata (name, time) in:
  - JSON file
  - Or `TinyDB` / SQLite (if using timestamps)
- Use `Flask` API endpoint like `/files` to send list as JSON
- Render list in browser using JS `fetch()` or jQuery

---

## 🔸 7. **Real-Time Chat via Flask-SocketIO**

**Purpose:** Enable LAN-based communication across devices.

### How:
- Install `flask-socketio`
- Add WebSocket events:
  ```python
  @socketio.on("message")
  def handle_msg(msg):
      emit("message", msg, broadcast=True)
  ```
- On frontend, connect using:
  ```javascript
  var socket = io.connect("https://192.168.1.5:5000", { secure: true });
  socket.on("message", function(msg) { /* Display msg */ });
  ```

---

## 🔸 8. **Upload Progress Bar (AJAX)**

**Purpose:** Improve UX by showing live upload progress.

### How:
- Use JS `XMLHttpRequest` with `onprogress` listener
- Send file via JS instead of plain HTML form
- Show real-time upload percentage

---

## 🔸 9. **QR Code Generation (Optional UI Feature)**

**Purpose:** Easy LAN access on mobile devices

### How:
- Use Python `qrcode` module to generate QR for link like:  
  `https://192.168.1.5:5000`
- Display QR on homepage

---

## 🔸 10. **Testing Over LAN**

**Purpose:** Ensure multiple devices work at once

### Steps:
- Connect all test devices to **same Wi-Fi**
- Make sure firewall allows port `5000`
- Use browser to connect via IP (accept security warning)
- Test file uploads, downloads, chat, and refresh behavior

---

# 🧠 Final Architecture Flow

```plaintext
[ Client Device ] <-- LAN --> [ Flask HTTPS Server on PC ]
        |                                |
     Browser                        Handles routes
        |                                |
 Upload form  ------->  Flask route saves file
 Download click  <----  Flask sends file
 Chat message  <------> SocketIO WebSocket server
```

---

## ✅ Summary: What You Will Be Coding vs Using Pre-built

| Feature                      | Pre-built or Manual? | Notes |
|-----------------------------|----------------------|-------|
| Flask server base           | Pre-built            | Use `Flask` library |
| HTTPS SSL cert              | Manual setup         | You generate once using OpenSSL |
| File handling (upload, save)| Semi-built           | Flask gives tools, but logic is yours |
| WebSockets (chat)           | Semi-built           | `flask-socketio` helps, you add events |
| UI                          | Manual               | You write HTML/CSS/JS |
| Upload progress             | Manual               | JS scripting (I’ll give template) |
| QR code                     | Pre-built            | Use `qrcode` library |