## 🔼 Upload Speed (from Host PC to LANVan Server)

| File Size                 | Upload Time     | Notes                                      |
|--------------------------|-----------------|---------------------------------------------|
| ≤ 50 MB (multiple)       | 4–5 seconds     | Uploaded from host device (PC) via router  |
| 100 MB – 250 MB          | 2–3 seconds     |                                             |
| 500 MB                   | 3 seconds       |                                             |
| 1 GB                     | 7 seconds       |                                             |
| All files (multi-upload) | 10–12 seconds   | Total upload time for full batch           |

---

## 🔽 Download Speed (Phone via Router – 2.4 GHz Band)

| File Size | Download Time | Approx Speed |
|-----------|----------------|--------------|
| 1 MB      | 4 seconds       | 0.25 MB/s    |
| 5 MB      | 5 seconds       | 1 MB/s       |
| 10 MB     | 7 seconds       | 1.43 MB/s    |
| 25 MB     | 12 seconds      | 2.08 MB/s    |
| 50 MB     | 17 seconds      | 2.94 MB/s    |
| **Average** | —             | **2–4 MB/s** |

---

## 🔽 Download Speed (Phone via Hotspot – 2.4 GHz, Hosted on PC)

| File Size | Download Time | Approx Speed  |
|-----------|----------------|---------------|
| 1 MB      | 3 seconds       | 0.33 MB/s     |
| 5 MB      | 3 seconds       | 1.67 MB/s     |
| 10 MB     | 4 seconds       | 2.5 MB/s      |
| 50 MB     | 6 seconds       | 8.3 MB/s      |
| 100 MB    | 9 seconds       | 11.1 MB/s     |
| 250 MB    | 17 seconds      | 14.7 MB/s     |
| 500 MB    | 44 seconds      | 11.36 MB/s    |
| **Average** | —             | **~20 MB/s**  |

---

## 🔽 Download Speed (PC via Hotspot – 5 GHz, Hosted on Mobile)

| File Size | Download Time | Approx Speed  |
|-----------|----------------|---------------|
| 100 MB    | 8 seconds       | 12.5 MB/s     |
| 250 MB    | 13 seconds      | 19.2 MB/s     |
| 500 MB    | 23 seconds      | 21.7 MB/s     |
| 1 GB      | 40 seconds      | 25 MB/s       |
| **Average** | —             | **~30 MB/s**  |

---

## 📊 Observed Transfer Speeds – Without vs With Backend Optimization

### 🔴 Without Backend Optimization  
_(Both devices on same Wi-Fi via Router – 2.4 GHz Band)_

| File Size | Time Taken | Approx Speed |
|-----------|------------|--------------|
| 1 MB      | 1 second   | ~1 MB/s      |
| 5 MB      | 2 seconds  | ~2.5 MB/s    |
| 50 MB     | 22 seconds | ~2.3 MB/s    |
| 500 MB    | 2m 24s     | ~3.4 MB/s    |

---

### ✅ With Backend Optimization  
_(PC hosting the hotspot – 2.4 GHz Band)_

| File Size | Time Taken | Approx Speed |
|-----------|------------|--------------|
| 1 MB      | 3 seconds  | ~0.33 MB/s   |
| 5 MB      | 3 seconds  | ~1.67 MB/s   |
| 50 MB     | 6 seconds  | ~8.3 MB/s ✅  |
| 500 MB    | 50 seconds | ~10 MB/s ✅  |
| 1 GB      | 2m 14s     | ~7.5 MB/s ✅ |

> **📝 Notes:**
> - Speed increases dramatically when the PC is hosting the hotspot, even on a 2.4 GHz band.
> - Optimized backend offers minimal gains on external routers due to network bottlenecks.
> - Maximum gain is visible when paired with a PC-hosted hotspot or 5 GHz environment.

---

### ⚡ With Backend Optimization + 5 GHz Hotspot Hosted by Mobile

> 📱 Flask hosted on PC, mobile phone connected to it via 5 GHz hotspot and downloading.

| File Size | Time Taken | Approx Speed   |
|-----------|------------|----------------|
| 1 MB      | 4 seconds  | ~0.25 MB/s     |
| 5 MB      | 4 seconds  | ~1.25 MB/s     |
| 50 MB     | 4 seconds  | **~12.5 MB/s ✅** |
| 500 MB    | 16 seconds | **~31.25 MB/s ✅** |
| 1 GB      | 42 seconds | **~24 MB/s ✅** |

> **📝 Additional Notes:**
> - Backend optimizations + 5 GHz provide near peak performance.
> - Excellent for large files and offline LAN setups.
> - Ideal scenario if no router or limited to 2.4 GHz only.

---

## 📶 Theoretical LAN Speeds vs. Secure File Transfer App (Observed Performance)

| Wi-Fi Band            | Max LAN Throughput | Expected Flask Transfer Speed | App Speed Match | Notes                                |
|-----------------------|--------------------|-------------------------------|-----------------|--------------------------------------|
| **2.4 GHz**           | ~50–100 Mbps       | ~3–10 MB/s                    | ✅ Yes          | Longer range, more interference      |
| **5 GHz**             | ~300–900 Mbps      | ~20–40 MB/s                   | ✅ Yes          | Short range, stable and faster       |
| **Wi-Fi 6**           | 1–2 Gbps           | ~60–100 MB/s                  | ❌ Not Tested   | Needs modern Wi-Fi 6 hardware        |
| **Your Test Setup**   | ~80 Mbps           | ~10 MB/s (observed peak)      | ✅ Yes          | 2.4 GHz PC-hosted hotspot, Dell G15  |