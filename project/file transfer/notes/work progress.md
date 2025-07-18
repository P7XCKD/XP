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


***
## 🔔 Toast Notification System

- ✅ Real-time toast notifications added
- ✅ Shows upload success, errors, and other messages cleanly
- ✅ Automatically disappears after a few seconds


due to https and aes there was delayed response when clicking on download and it felt like the server unresponsive so adddd this system to make sure that's it's still working (optimized the aes and https enough now that there is now no delays)
but still this feature provide better user experience 

***


too exhausted to attached screenshot 
***
