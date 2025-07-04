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