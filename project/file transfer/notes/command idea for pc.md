# LANVan Server Discovery (No Setup Needed)

## 🎯 Goal  
Let others on the same LAN discover your running LANVan server using just a single PowerShell command — no install, no files.

---

## ⚙️ How It Works

- Your LANVan server sends a UDP broadcast every few seconds with its URL (like `http://192.168.0.7:8000`) to port `54545`.
- Another user runs a one-liner PowerShell command to listen and receive this message.

---

## 👨‍💻 PowerShell Command (Client Side)

```powershell
powershell -c "$u=New-Object Net.Sockets.UdpClient 54545;$r=New-Object Net.IPEndPoint([Net.IPAddress]::Any,0);[Text.Encoding]::ASCII.GetString($u.Receive([ref]$r))"
```

---

🧪 Example Case

1. You start LANVan (on Termux or PC).


2. It keeps broadcasting the server URL.


3. Your friend types the command above in PowerShell.


4. The server URL appears in their terminal.


5. They open the link in a browser and connect.




---

✅ Why This Works Well

No .bat / .exe

No downloads

Uses built-in PowerShell

Works instantly over LAN




