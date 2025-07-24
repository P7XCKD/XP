## 📱 Mobile-Hosted  via android termux[Uvicorn] 



> **Testing on Guest Device Only**  
> ⚠️ *All tests were conducted only once at this phase. Actual speeds may vary depending on device specifications and the hotspot/router band in use.*

---
> [!attention] Host Device  
> Tested on Samsung Galaxy S21 FE 5G Snapdragon 888  
> This device has high specs and, as a result, can handle large files like 2.5 GB.  
> Other Android devices may only handle up to 1 GB file transfer.  
> PC/laptop offers better performance than Android Termux.

### 🌐 Router (likely 5 GHz band) (Standard Wi-Fi Connection)  
**Tested using HTTP server (no encryption, maximum speed)**

Guest device takes longer to upload large files  
while host device has fastest speed both for upload and download  
Processing time = time taken for the file to start download after clicking on download  

| File Size | Upload Speed       | Download Speed     | Notes                                                                  |
|-----------|--------------------|---------------------|------------------------------------------------------------------------|
| 50 MB     | 17 MB/s            | Instant             | –                                                                      |
| 500 MB    | ~15.5 MB/s (avg)   | 488 MB/s            | it may seem unreal but the value observed was 488 MB/s                                                                     |
| 1 GB      | ~19 MB/s (avg)     | 220 MB/s            | –                                                                      |
| 2.5 GB    | ~19 MB/s (avg)     | 233 MB/s            | Processing time under 15 seconds.                                     |
| 5 GB      | ❌ Not Tested       | –                   | –                                                                      |

> [!attention] Android Limitations  
> Termux forcefully shuts down automatically when trying to upload files over 2.5 GB  

---

### 📶 2.4 GHz Band Hotspot  
| File Size | Upload Speed       | Download Speed     | Notes                                         |
|-----------|--------------------|---------------------|-----------------------------------------------|
| 50 MB     | 6 MB/s             | Instant             | –                                             |
| 500 MB    | ~2.19 MB/s (avg)   | Instant             | Processing time: ~13 seconds                  |
| 1 GB      | ~5 MB/s (avg)      | Instant             | Processing time: ~21 seconds (2nd run: 9s)    |

---

### ⚡ 5 GHz Band Hotspot  
| File Size | Upload Speed       | Download Speed     | Notes                                          |
|-----------|--------------------|---------------------|------------------------------------------------|
| 50 MB     | 26 MB/s            | Instant             | –                                              |
| 500 MB    | ~31 MB/s (avg)     | 488 MB/s            | Processing time: under 5 seconds               |
| 1 GB      | ~30 MB/s (avg)     | Under 10 seconds    | Processing time: ~11 seconds                   |

---

### ❌ 5 GB File Test  
- Failed **three times**  
- Android/Termux crashed due to large file size  
- Uvicorn terminated unexpectedly  
- App could not handle 5 GB file on mobile  

---

## 🔐 HTTPS (No Encryption)

> **Uvicorn hosted on Android Termux | Connected to Router**

### ⬇️ Downloaded Files  
| File Size | Processing Time | Download Speed |
|-----------|-----------------|----------------|
| 50 MB     | 0.5s            | Instant        |
| 100 MB    | 0.8s            | 1s             |
| 250 MB    | 1.8s            | 1s             |
| 500 MB    | 3.4s            | 2s             |

### ⬆️ Uploaded Files  
| File Size | Upload Time | Upload Speed     |
|-----------|-------------|------------------|
| 50 MB     | 4.7s        | 10.39 MB/s       |
| 100 MB    | 12.2s       | 8.00 MB/s        |
| 250 MB    | 23.6s       | 10.34 MB/s       |
| 500 MB    | 45.6s       | 10.71 MB/s       |

---

## 🔐 HTTPS with AES Encryption (Upload Limit: ≤200 MB)

### ⬇️ Downloaded Files  
| File Size | Processing Time | Download Speed |
|-----------|-----------------|----------------|
| 1 MB      | 0.2s            | 1s             |
| 10 MB     | 0.4s            | Instant        |
| 25 MB     | 0.7s            | Instant        |
| 50 MB     | 0.6s            | Instant        |
| 100 MB    | 0.9s            | 1s             |
| 250 MB    | –               | ❌ Disabled (over 200 MB) |

### ⬆️ Uploaded Files  
| File Size | Upload Time | Upload Speed     |
|-----------|-------------|------------------|
| 1 MB      | 0.2s        | 4.86 MB/s        |
| 10 MB     | 1.1s        | 8.87 MB/s        |
| 25 MB     | 2.5s        | 9.76 MB/s        |
| 50 MB     | 4.6s        | 10.61 MB/s       |
| 100 MB    | 9.3s        | 10.50 MB/s       |
| 250 MB    | –           | ❌ Disabled (over 200 MB) |