Got it! Here's your updated 16-week roadmap for the Secure LAN-Based File Transfer & Chat System, now including Gunicorn-based production server support as part of deployment & HTTPS setup.


---

✅ Updated 16-Week Roadmap (with Gunicorn Deployment Integration)

Phase	Week(s)	Module	Difficulty	Changes / Notes

Phase 1<br>(Core System)	Week 1–2	Flask app initialization, basic UI, single file transfer (upload/download)	5/10	Gunicorn not needed yet – local testing only
	Week 3	Clipboard sharing via HTTP POST (LAN-based copy-paste)	5.5/10	
	Week 4	QR Code connect (IP:Port sharing using qrcode lib)	6/10	
	Week 5	⚡ Add HTTPS support + UI polishing	6.5/10	🔧 Deploy Flask using Gunicorn + self-signed HTTPS
Phase 2<br>(Mobile & Automation)	Week 6	Mobile-first UI design & responsive layout for phones	5.5/10	
	Week 7–8	Run Flask server in Termux (Android) + MacroDroid/Shortcut automation	6.5/10	Gunicorn not used on Android (keep flask run)
	Week 9	PC ↔ PC LAN transfer support + QR scan via browser	5.5/10	Enable Gunicorn on PC for realistic production test
	Week 10	Auto-launch Flask via shortcut + intent URI with port + QR	6/10	
Phase 3<br>(Advanced Features)	Week 11	WebSocket-based LAN chat system	7/10	
	Week 12	Multi-file upload/download with UI progress bars	7.5/10	
	Week 13	Smart QR codes with metadata (hostname, file size, etc.)	8/10	
	Week 14	AES-256 encryption (files + chat messages)	8/10	
Phase 4<br>(Polishing & Docs)	Week 15	Final testing, cleanup, security QA	4/10	Gunicorn used during full cross-platform test cycle
	Week 16	Packaging, docs, screenshots, video demo, viva prep	3/10	



---

🛠️ Gunicorn Integration Summary

When to use:

From Week 5 onward (PC/server mode only).

Use Gunicorn for HTTPS support, better WSGI performance, and realistic production testing.


How it's used:

On PC or Linux/WSL:

gunicorn -w 4 -b 0.0.0.0:5000 app:app --certfile=cert.pem --keyfile=key.pem

Replace app:app with the actual import path if your main app is inside /src.


Termux note:

Gunicorn is not needed or suitable on Termux/Android. Use:

flask run --host=0.0.0.0 --port=5000




---

Let me know if you'd like this converted to a printable or editable table format (like .docx, .md, or .xlsx).
