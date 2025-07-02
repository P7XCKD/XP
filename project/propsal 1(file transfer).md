# 📄 Project Proposal #1

## 🏷️ Title  
**Secure LAN-Based File Transfer System Using HTTPS**

---

## 📘 Introduction  
Sharing files between devices on the same network is something we all do regularly. But most of the time, it either requires internet access or some third-party tool. In this project, we are building a lightweight, browser-based file transfer system that works completely offline within a Local Area Network (LAN). It uses HTTPS to make sure the file transfer is encrypted and secure. The main goal is to make file sharing faster, safer, and easier—without needing to install any software or rely on online platforms.

---

## 🔎 Background and Context of the Project  
In day-to-day situations like classrooms, labs, or offices, file sharing is often done using basic tools such as pen drives or external hard drives. While these physical methods are familiar, they come with limitations—risk of malware, limited storage, and slower transfer speeds. On the flip side, modern tools like cloud drives or file-sharing apps usually require internet connectivity or user accounts, which can be inconvenient or restricted in certain environments. So, there's a need for a better way to share files offline that doesn't rely on hardware or internet.

---

## ❗ Problem Statement or Opportunity  
Most of the current file transfer solutions that work over LAN either lack proper encryption or involve complicated setup procedures. Tools that offer good security are often meant for advanced users, while simpler ones usually skip encryption entirely. This project addresses that gap by creating a secure, browser-accessible LAN-based file transfer system that is both easy to use and safe. It gives users a private, fast, and encrypted method to share files without needing the internet, third-party apps, or advanced configuration.

---

## 🎯 Objectives  
- Build a secure file transfer system over LAN using HTTPS.  
- Use self-signed SSL certificates for encrypted communication.  
- Design a clean and minimal web interface for uploading and downloading files.  
- Make the system accessible from any device on the same network using a browser.

---

## 📌 Project Scope  


For this project, we plan to focus mainly on building the core features first, and then, if time allows, we'll try to add a few optional enhancements to improve usability.

✅ Core Features (Main Focus – Must-Have):

The system will let users transfer files over LAN using a browser, without needing internet.

We'll make sure all file transfers are secured using HTTPS, by setting up self-signed SSL certificates.

The app will be accessible from any device (laptop or phone) on the same LAN.

A simple user interface will allow users to upload and download files easily.

The project will focus on security, speed, and usability.

⚙️ Optional Features (If Time Permits):

We’ll try to add a QR code feature so users can easily open the file-sharing page on their phones.

If possible, we’ll include a chat system so users can send short messages over LAN.

A recent files list to keep track of uploaded/downloaded files may be added.

Features like clipboard sharing and password-protected downloads could also be explored.

We may also try to make the app feel more like a mobile app with PWA-style support.
### 📌 Project Scope

For this project, we plan to focus mainly on building the core features first, and then, if time allows, we'll try to add a few optional enhancements to improve usability.

#### ✅ Core Features (Main Focus – Must-Have):

- [x] The system will let users transfer files over LAN using a browser, without needing internet.  
- [x] We'll make sure all file transfers are secured using HTTPS, by setting up self-signed SSL certificates.  
- [x] The app will be accessible from any device (laptop or phone) on the same LAN.  
- [x] A simple user interface will allow users to upload and download files easily.  
- [x] The project will focus on security, speed, and usability.

#### ⚙️ Optional Features (If Time Permits):

- We’ll try to add a QR code feature so users can easily open the file-sharing page on their phones.  
- If possible, we’ll include a chat system so users can send short messages over LAN.  
- A recent files list to keep track of uploaded/downloaded files may be added.  
- Features like clipboard sharing and password-protected downloads could also be explored.  
- We may also try to make the app feel more like a mobile app with PWA-style support.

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