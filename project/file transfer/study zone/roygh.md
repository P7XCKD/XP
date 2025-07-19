# 🌐 DNS-less LAN Names via `.local` (mDNS)

✅ What it is:  
DNS-less LAN naming allows users to access your local FastAPI server (like LANVan) using human-readable names such as `http://lanvan.local:8000` instead of IP addresses like `http://192.168.43.1:8000`.

✅ How it works:  
It uses a protocol called **mDNS (Multicast DNS)** to broadcast a device name over the local network. Other devices on the same LAN can then resolve this name without needing a dedicated DNS server. Think of it like zero-config DNS for your offline LAN.

✅ Python Setup:  
Use the `python-zeroconf` library to broadcast your service:
```python
from zeroconf import Zeroconf, ServiceInfo

This lets your LANVan server advertise itself as lanvan.local and other devices on the same LAN (that support mDNS) will resolve it automatically.

✅ Platform Compatibility (Explained as text):

On macOS/iOS: Works natively using Apple's Bonjour service.

On Linux: Works if avahi-daemon is installed and running.

On Android Firefox: May work depending on the version.

On Android Chrome / Windows: Not supported by default, needs additional software like Bonjour (on Windows).


✅ Use Case Example:

You start your FastAPI server on Android Termux or Linux PC.

You register the service as lanvan.local.

On a compatible device (like Mac or iPhone), you can open http://lanvan.local:8000 in the browser instead of typing the IP manually.


⚠️ Limitations:

Not all devices support .local names.

Won’t work across different networks, subnets, or over the internet.

Android Chrome and Windows lack native .local resolution.

Slight delay in name resolution may occur if network is busy.


✅ Recommendation:
Use .local names as an optional power-user feature for compatible desktop and mobile devices. For universal access (especially on Android/Windows), rely on QR codes, Nearby Share, or IP-based links as primary connection methods.


