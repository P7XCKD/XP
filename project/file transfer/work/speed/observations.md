

### 📊 **Observed Transfer Speeds – Without vs With Backend Optimization**

#### 🔴 **Without Backend Optimization**

_(Both devices on same Wi-Fi via Router – 2.4 GHz Band)_

| File Size | Time Taken | Approx Speed |
| --- | --- | --- |
| 1 MB | 1 second | ~1 MB/s |
| 5 MB | 2 seconds | ~2.5 MB/s |
| 50 MB | 22 seconds | ~2.3 MB/s |
| 500 MB | 2m 24s | ~3.4 MB/s |

***

#### ✅ **With Backend Optimization**

_(PC hosting the hotspot – 2.4 GHz Band)_

| File Size | Time Taken | Approx Speed |
| --- | --- | --- |
| 1 MB | 3 seconds | ~0.33 MB/s |
| 5 MB | 3 seconds | ~1.67 MB/s |
| 50 MB | 6 seconds | ~8.3 MB/s ✅ |
| 500 MB | 50 seconds | ~10 MB/s ✅ |
| 1 GB | 2m 14s | ~7.5 MB/s ✅ |

***

> **📝 Notes:**
> 
> -   **Speed increases dramatically** when the **PC is hosting the hotspot**, even on a **2.4 GHz band**, due to a direct device-to-device route bypassing external router interference.
>     
> -   If both devices are on the **same external Wi-Fi router**, **optimized backend changes offer little speed gain** because bandwidth and routing bottlenecks still exist.
>     
> -   Backend optimization benefits are best realized when used with **PC-hosted hotspots** (or later with 5 GHz or Wi-Fi Direct).
>     


***

### ⚡ **With Backend Optimization + 5 GHz Hotspot Hosted by Mobile**

> 📱 **Note:** Testing was done using a **5 GHz band hotspot** hosted by **mobile**, with the **Flask app running on PC** connected to the mobile's hotspot. The mobile was the client downloading the files.

| File Size | Time Taken | Approx Speed |
| --- | --- | --- |
| 1 MB | 4 seconds | ~0.25 MB/s |
| 5 MB | 4 seconds | ~1.25 MB/s |
| 50 MB | 4 seconds | **~12.5 MB/s ✅** |
| 500 MB | 16 seconds | **~31.25 MB/s ✅** |
| 1 GB | 42 seconds | **~24 MB/s ✅** |

***

> **📝 Additional Notes:**
> 
> -   Backend optimization allows full advantage of the **5 GHz bandwidth** when paired with a **direct mobile hotspot connection**.
>     
> -   Speeds are **significantly higher** than traditional Wi-Fi router-based setups.
>     
> -   The **mobile-hosted 5 GHz hotspot** acts as a fast and isolated LAN, allowing close to theoretical peak speeds (20–30 MB/s for this test).
>     
> -   For large file transfers, this is the **optimal configuration** when a router is unavailable or limited to 2.4 GHz.
>     

***



Here’s the updated table with an **additional row for your specific tested device setup**, marked accordingly:

***

### 📶 **Theoretical LAN Speeds vs. Secure File Transfer App (Observed Performance)**

| Wi-Fi Band | Max LAN Throughput | Expected Flask Transfer Speed | App Speed Match | Notes |
| --- | --- | --- | --- | --- |
| **2.4 GHz** | ~50–100 Mbps | ~3–10 MB/s | ✅ Yes | Longer range, high interference |
| **5 GHz** | ~300–900 Mbps | ~20–40 MB/s | ✅ Yes | Shorter range, low interference |
| **Wi-Fi 6** | 1–2 Gbps | ~60–100 MB/s | ❌ Not Tested | Requires Wi-Fi 6 support on both PC & phone |
| **Tested Device Setup** | Up to ~80 Mbps | ~10 MB/s (observed peak) | ✅ Yes | 2.4 GHz PC-hosted hotspot, Dell G15, Android Phone |

***

✅ Let me know if you want this merged into your project **optimization report or documentation section**.
