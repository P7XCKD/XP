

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

### 📶 **Theoretical LAN Speeds (Based on Wi-Fi Band)**

| Wi-Fi Band | Max LAN Throughput | Expected Flask Transfer Speed | Notes |
| --- | --- | --- | --- |
| **2.4 GHz** | ~50–100 Mbps | ~3–10 MB/s ✅ | Longer range, high interference |
| **5 GHz** | ~300–900 Mbps | ~20–40 MB/s ✅ | Short range, low interference |
| **Wi-Fi 6** | 1–2 Gbps | ~60–100 MB/s ⚡ | Requires Wi-Fi 6 support on both devices |

***
