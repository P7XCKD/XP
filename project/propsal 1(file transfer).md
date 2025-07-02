# Shri Vile Parle Kelavani Mandal’s  
## Shri Bhagubhai Mafatlal Polytechnic & College of Engineering  
### Program: Computer Engineering  

---

## 📄 Project Proposal #1

### 🏷️ Title  
**Secure LAN-Based File Transfer System Using HTTPS**

---

### 📘 Introduction  
In the modern digital workspace, secure file sharing between devices is essential. This project proposes a lightweight, browser-based file transfer system that operates over a Local Area Network (LAN) using HTTPS for secure and encrypted communication. It eliminates the need for internet access or third-party tools.

---

### 🔎 Background and Context of the Project  
Most file-sharing tools today depend on internet connectivity or third-party servers, which compromise privacy and control. Furthermore, traditional LAN transfer tools lack proper encryption or cross-platform support. This project addresses these issues by building a secure, web-based LAN file transfer tool that requires no installation or internet.

---

### ❗ Problem Statement or Opportunity  
There is a growing need for a secure and simple way to transfer files over LAN, especially in controlled environments such as schools, colleges, and offices. Existing solutions often lack encryption or require complex setups. This project aims to provide a fast, secure, and user-friendly alternative for local file sharing.

---

### 🎯 Objectives  
- To develop a secure file transfer system that works over LAN using HTTPS.  
- To ensure encrypted transmission via self-signed SSL certificates.  
- To create a minimal and user-friendly interface for uploading/downloading files.  
- To make the system accessible from any device on the same network via browser.

---

### 📌 Project Scope  
- ✔️ Only supports file transfer via browser over LAN.  
- ❌ No internet, cloud integration, or remote access.  
- ✔️ Implements HTTPS using self-signed certificates.  
- ❌ No mobile-specific app, chat, or clipboard features in core version.  
- ✔️ Extensible for additional features if time permits (QR access, recent files, etc.).

---

### 📦 Deliverables  
- Flask-based HTTPS file transfer web app  
- SSL certificate setup documentation  
- Upload/download system with UI  
- Admin options for limiting file size or types  
- User guide and technical documentation

---

### 🛠️ Methodology or Approach  
- Backend: Python with Flask to handle routing and file logic  
- Frontend: HTML/CSS with Bootstrap for UI  
- HTTPS Security: SSL using OpenSSL and Flask HTTPS configuration  
- Testing on different platforms within a LAN setup  
- Deployable as a lightweight script, accessed via browser on LAN IP

---

### 🧪 Domain / Technology  
- **Domains**:  
  - Networking – 50%  
  - Cybersecurity – 30%  
  - Web Development – 20%

- **Technologies**:  
  - Python, Flask  
  - HTTPS (OpenSSL + Flask-SSLify)  
  - HTML, CSS, JavaScript  
  - Bootstrap (UI)  
  - Local network tools (socket, IP binding)

---