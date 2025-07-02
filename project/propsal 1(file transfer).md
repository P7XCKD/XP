# 📄 Project Proposal #1

## 🏷️ Title  
**Secure LAN-Based File Transfer System Using HTTPS**

---

## 📘 Introduction  
Sharing files between devices on the same network is something we all do regularly. But most of the time, it either requires internet access or some third-party tool. In this project, we are building a lightweight, browser-based file transfer system that works completely offline within a Local Area Network (LAN). It uses HTTPS to make sure the file transfer is encrypted and secure. The main goal is to make file sharing faster, safer, and easier—without needing to install any software or rely on online platforms.

---

## 🔎 Background and Context of the Project  
Even today, people still depend on tools like pen drives to transfer files from one system to another. While that works, it’s not always efficient—pen drives can carry viruses, have limited storage, and are inconvenient when working with multiple systems. On the other hand, many modern file-sharing tools require internet access or account logins, which isn't always available or ideal. With this project, we aim to provide a simple and secure LAN-based alternative that doesn't rely on physical storage or internet connectivity.

---

## ❗ Problem Statement or Opportunity  
There aren’t many easy-to-use and secure file transfer tools available that work entirely within a local network. A lot of existing LAN-sharing apps don’t provide encryption, and those that do often involve complicated setups. Our idea is to develop a simple, browser-based system that allows encrypted file transfer over LAN using HTTPS—without needing cloud services, extra software, or an internet connection.

---

## 🎯 Objectives  
- Build a secure file transfer system over LAN using HTTPS.  
- Use self-signed SSL certificates for encrypted communication.  
- Design a clean and minimal web interface for uploading and downloading files.  
- Make the system accessible from any device on the same network using a browser.

---

## 📌 Project Scope  
- ✔️ File sharing over LAN through a browser interface  
- ❌ No support for cloud storage or internet-based sharing  
- ✔️ HTTPS encryption with self-signed certificates  
- ❌ No clipboard sharing, chatting, or mobile apps in the core version  
- ✔️ Option to expand features later (e.g. QR sharing, recent file history)

---

## 📦 Deliverables  
- A fully working Flask web app for HTTPS file transfer over LAN  
- SSL certificate setup instructions  
- Upload/download system with a simple UI  
- Admin settings for controlling file types and size limits  
- Complete documentation (user guide + technical write-up)

---

## 🛠️ Methodology or Approach  
- **Backend**: Flask (Python) for routing and file handling  
- **Frontend**: HTML, CSS, JavaScript, and Bootstrap for the UI  
- **Security**: HTTPS enabled with OpenSSL-generated self-signed certificates  
- **Testing**: Test on various devices within a LAN setup  
- **Deployment**: Script-based deployment with access via LAN IP in any browser

---

## 🧪 Domain / Technology  

### Domains:
- Networking – 50%  
- Cybersecurity – 30%  
- Web Development – 20%

### Technologies:
- Python, Flask  
- HTML, CSS, JavaScript  
- Bootstrap  
- HTTPS (OpenSSL)  
- Socket programming, LAN IP binding