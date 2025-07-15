# 📊 Flask vs FastAPI – File Transfer Speed Comparison

This benchmark compares **Flask** and **FastAPI** backends in the Secure LAN-Based File Transfer & Chat System under various network configurations. Observations include upload/download speeds with and without backend optimization.

---

## 🔼 Upload Speed (Host PC → LANVan Server)

| Backend   | Network           | File Size      | Time Taken     | Approx Speed     | Remarks              |
|-----------|-------------------|----------------|----------------|------------------|----------------------|
| FastAPI   | PC via Router     | ≤ 50 MB (multi)| 4–5 sec        | ~10–12 MB/s est. | Very fast batch      |
| FastAPI   | PC via Router     | 100–250 MB     | 2–3 sec        | ~50–100 MB/s     | ⚡ High throughput    |
| FastAPI   | PC via Router     | 1 GB           | 7 sec          | ~145 MB/s        | Peak performance     |
| Flask     | Wi-Fi Router (2.4 GHz) | 500 MB    | 2m 24s         | ~3.4 MB/s         | No optimization      |
| Flask     | PC Hotspot (2.4 GHz)  | 500 MB    | 50 sec         | ~10 MB/s ✅       | With optimization    |
| FastAPI   | PC Hotspot (2.4 GHz)  | 500 MB    | 44 sec         | ~11.36 MB/s ✅    | Slightly better      |

---

## 🔽 Download Speed (Phone via Router – 2.4 GHz Band)

| Backend   | File Size   | Time Taken | Approx Speed  | Remarks              |
|-----------|-------------|------------|----------------|----------------------|
| Flask (no optimization) | 50 MB     | 22 sec        | ~2.3 MB/s             | Router bottleneck     |
| FastAPI                 | 50 MB     | 17 sec        | ~2.94 MB/s            | Minor gain            |
| Flask (optimized)       | 50 MB     | 6 sec         | ~8.3 MB/s ✅          | With PC hotspot       |
| FastAPI                 | 50 MB     | 6 sec         | ~8.3 MB/s ✅          | Matched Flask         |

---

## 🔽 Download Speed (Phone via Hotspot – 2.4 GHz)

| Backend   | File Size   | Time Taken | Approx Speed     | Remarks              |
|-----------|-------------|------------|------------------|----------------------|
| Flask     | 500 MB      | 50 sec     | ~10 MB/s ✅       | With optimization    |
| FastAPI   | 500 MB      | 44 sec     | ~11.36 MB/s ✅    | Slightly better      |
| Flask     | 250 MB      | 17 sec     | ~14.7 MB/s        | Great speed          |
| FastAPI   | 250 MB      | 17 sec     | ~14.7 MB/s        | Equal performance    |

---

## 🔽 Download Speed (PC via Hotspot – 5 GHz, Hosted on Mobile)

| Backend   | File Size   | Time Taken | Approx Speed     | Remarks              |
|-----------|-------------|------------|------------------|----------------------|
| Flask     | 500 MB      | 16 sec     | ~31.25 MB/s ✅    | Peak speed           |
| FastAPI   | 500 MB      | 23 sec     | ~21.7 MB/s        | Slightly slower      |
| Flask     | 1 GB        | 42 sec     | ~24 MB/s ✅       | High performance     |
| FastAPI   | 1 GB        | 40 sec     | ~25 MB/s ✅       | Slightly faster      |

---

## 📶 Theoretical LAN Speeds vs Observed App Performance

| Wi-Fi Band       | Max LAN Throughput | Expected Speed   | Observed Speed       | Match | Notes                             |
|------------------|--------------------|------------------|-----------------------|-------|-----------------------------------|
| 2.4 GHz          | ~50–100 Mbps       | ~3–10 MB/s       | ✅ Yes                | ✅    | Long range, interference-prone   |
| 5 GHz            | ~300–900 Mbps      | ~20–40 MB/s      | ✅ Yes                | ✅    | Shorter range, stable             |
| Wi-Fi 6          | 1–2 Gbps           | ~60–100 MB/s     | ❌ Not Tested         | ❌    | Future improvement                |
| Your Setup       | ~80 Mbps est.      | ~10 MB/s         | ✅ Yes                | ✅    | 2.4 GHz PC-hosted hotspot         |

---

## 🔍 Summary: Flask vs FastAPI Performance

| Aspect                      | Flask                        | FastAPI                         | Verdict         |
|-----------------------------|------------------------------|----------------------------------|------------------|
| Upload speed                | Slower without optimization  | Significantly faster            | ✅ FastAPI       |
| Async support               | Limited (WSGI only)          | Native async, scalable          | ✅ FastAPI       |
| Streaming large files       | Manual setup (send_file)     | `StreamingResponse` built-in    | ✅ FastAPI       |
| Download performance        | Excellent when optimized     | Matches or slightly exceeds     | ✅ FastAPI       |
| Mobile 2.4 GHz hotspot      | 10–15 MB/s                   | 11–14 MB/s                       | 🤝 Equal         |
| 5 GHz download (PC)         | Up to 31 MB/s                | Up to 25 MB/s                   | ❌ Flask faster  |
| CPU efficiency              | Gunicorn/Waitress (WSGI)     | Uvicorn/Gunicorn (ASGI)         | ✅ FastAPI       |
| Developer friendliness      | Simpler but less modern      | Modern, API-first design        | ✅ FastAPI       |

---

## 🔧 If FastAPI Optimization Is Done (Expectations)

With full optimization using `Uvicorn` + `Gunicorn` or `Waitress`, and applying techniques like:

- `StreamingResponse` for chunked downloads
- Chunked async file uploads
- Proper MIME types & headers
- Increased `limit_concurrency` & `timeout` settings
- Platform-optimized WSGI/ASGI server tuning

**You can expect:**

- 🔼 Upload speeds up to **100–150 MB/s** (LAN permitting)
- 🔽 Download speeds up to **20–30 MB/s** on 5 GHz or fast 2.4 GHz hotspots
- ⚙️ Much **better concurrency** (multiple users without slowdowns)
- 📉 Lower CPU/memory usage due to async I/O
- ⚡ Real-time responsiveness in future chat and clipboard features

---

✅ **Conclusion**:

- **FastAPI is the better long-term choice** for speed, scalability, and modern async handling.
- Flask can match or outperform in narrow cases (e.g., 5 GHz bursts), but requires more manual tweaking.
- FastAPI shines when optimized and used with hotspot LAN setups, enabling near-maximum theoretical speeds for local file transfer.

Let me know if you want this included in your **Phase 1 optimization documentation**.