added following features 

## 🔧 Current Project Progress Report (lanvan)

## 🌐 HTTP & HTTPS Modes

- ✅ Default server runs on **HTTP** (easy LAN access)
- ✅ Supports **HTTPS** using OpenSSL certificates (more secure)

^ allows user to transfer non senstive file via http for fastest speed 

https to provide basic TLS security 
minor speed diffrence when using without aes option

### 🔐 AES Encryption Rules

- 🔒 **AES encryption works only over HTTPS** 
- ⚠️ **Files over 200MB cannot be encrypted** — even on HTTPS  
  → Ensures **faster and more efficient transfers**

as per current requirements and simplification we have only allowed user to use aes encryption over https (to avoid complexity and ensure isolation of certs logic messing with files and delaying speed)

aes can Encrypt large files as well but since doing that consumes resources and takes times we are limiting the maximum aes support under 200mb (current recommend system have 100 mb aes supported )

if file over 200 mb is uploaded with aes on then it will block automatically and tell user

> [!attention] aes is user friendly 
> if user a turn on aes and sends a file then file will be uploaded in server and even if user b has aes off the file will still be encrypted and automatically decrypt when downloaded

***
## 🔔 Toast Notification System

- ✅ Real-time toast notifications added
- ✅ Shows upload success, errors, and other messages cleanly
- ✅ Automatically disappears after a few seconds


due to https and aes there was delayed response when clicking on download and it felt like the server unresponsive so adddd this system to make sure that's it's still working (optimized the aes and https enough now that there is now no delays)
but still this feature provide better user experience 


(speed test are done for today work on host device only)
(further tests are remaining)
# schedule break till monday
***
tried to do below part but failed 4 times so it's on halt for now 

seperate available files into 2 types 
encryptied(aes) and normal files without encryptied (aes)

too exhausted to attached screenshots part for current progress
***


## 🚧 Future Work what's needed to be done next?

1. **Separate Available Files by Type**
   - Display AES-encrypted files and normal files in **two distinct sections**.
   - Encrypted files will show a **lock emoji 🔒** and use a **green theme** for quick identification.

2. **Resume-Supported Downloads**
   - Currently, paused downloads are broken and must be restarted.
   - Plan to explore **resumable downloads** (may require backend changes or range-based streaming).

3. **Basic Access Controls**
   - Implement admin-based access or user-level file permissions to manage usage.

4. **Clipboard Sharing System**
   - Share copied text across LAN devices using HTTP requests or WebSockets.

5. **LAN Chat System**
   - Add real-time chat using **WebSocket** protocol.
   - Works between PC ↔ Android, Android ↔ Android, and PC ↔ PC.

6. **Final UI/UX Polishing**
   - Improve mobile layout, animation, color scheme, and user flow.
   - Ensure the app feels smooth and intuitive on all screen sizes.

7. **⚡ Speed & Stability Testing**
   - After every new feature, conduct:
     - LAN speed tests (for uploads, downloads)
     - UI responsiveness tests
     - Device compatibility checks
     - File integrity verification

> [!abstract] Current project progress is saved in github  branch aes stable 
> also in google drive 