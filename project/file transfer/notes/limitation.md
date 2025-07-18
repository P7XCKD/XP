## ⚠️ Limitation: Host Cannot Access Webpage on Own Hotspot

If the host device is running the server **and** creating the hotspot, it **cannot access its own webpage** because:

- A device **can’t connect to its own hotspot** like a guest device can.
- To access the web UI, the host must either:
  - Connect to another Wi-Fi network (not its own hotspot), or
  - Upload/download files first, then switch to the hotspot to let the guest device connect.