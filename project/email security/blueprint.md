# 📧 SecureMailGate – Project Structure (Updated)

## 🚀 Main Features (Core Functional Goals)

These define the top-level functionalities your app must perform.

| Main Feature                   | Description                                                                 |
|-------------------------------|-----------------------------------------------------------------------------|
| **1. Email Scanning & Filtering**      | Analyze incoming/outgoing emails to detect threats like spam or phishing |
| **2. Email Threat Classification**     | Classify and flag spam, phishing, or spoofed emails using ML-based techniques |
| **3. Secure Delivery**                | Forward only verified/clean emails using secure SMTP                        |
| **4. Logging & Reporting**            | Log all scanned email events and display them via a dashboard              |
| **5. Rule-based Filtering**           | Apply admin-controlled rules to allow/block senders and patterns            |
| **6. Attachment Scanning**           | Scan email attachments for malware or risky file types                      |

---

## 🧩 Sub-Features (Supporting Modules)

These modules support the implementation of the main features.

### 📍 For Main Feature 1: Email Scanning & Filtering
- ✅ **Email Parsing** – Extract subject, body, headers, and attachments using Python
- ✅ **Header Analysis** – Inspect SPF, DKIM, DMARC headers
- ✅ **Blacklist/Whitelist Matching** – Allow/block based on known senders

### 📍 For Main Feature 2: Email Threat Classification
- ✅ **Spam Detection** – Naive Bayes or keyword-based detection
- 🧠 **ML-Based Phishing Detection** – NLP + Machine Learning model
- 🛡️ **Malware Detection** – Detect common malware signatures in email body or links
- 🚨 **Unauthorized Access Detection** – Detect suspicious senders or login anomalies
- 🚨 **Alert System** – Tag suspicious emails with “[SECUREMAIL]” in subject

### 📍 For Main Feature 3: Secure Delivery
- ✅ **SMTP Forwarding** – Send verified emails using Python’s `smtplib`
- 🔐 (Optional) **Email Encryption** – RSA or PGP-based message encryption

### 📍 For Main Feature 4: Logging & Reporting
- ✅ **Database Logging** – Use SQLite/MongoDB to log scanned email data
- 📊 (Optional) **Weekly Reports** – Summarize email threat stats automatically
- 🕹 (Optional) **Quarantine Inbox** – Store flagged emails before user approval

### 📍 For Main Feature 5: Rule-Based Filtering
- ✅ **Blacklist/Whitelist Logic** – Store in database or config
- 🧩 (Optional) **Admin Rule Manager** – UI for managing filters and regex patterns

### 📍 For Main Feature 6: Attachment Scanning
- ✅ **File Type Filter** – Block risky files (e.g. `.exe`, `.js`)
- ✅ **VirusTotal API Integration** – Scan attachments for known malware signatures

---

## 🌟 Optional Features (Bonus / Innovation)

| Optional Feature             | Description                                                              |
|------------------------------|--------------------------------------------------------------------------|
| 🔐 **Email Encryption**        | Encrypt/decrypt emails before forwarding                                 |
| 🧾 **DLP Module**              | Regex scanning for PII (credit cards, passwords, etc.)                   |
| 🕹 **Quarantine Inbox**        | Store suspicious emails before final delivery                           |
| 🚨 **Alert System**            | Mark suspicious subjects or notify admin                                |
| 📊 **Weekly Reports**          | Auto-generate weekly summaries                                           |
| 🧩 **Admin Rule Manager**      | Dashboard to manage whitelists, blacklists, and filters                 |
| 🌐 **Browser Extension**       | Chrome extension to scan webmail like Gmail/Yahoo                      |
| 🔄 **Real-Time Sync**          | Use IMAP push/poll to monitor new inbox emails                         |

---

## ✅ Feature Hierarchy Summary (Tree View)

```
SecureMailGate
├── Main Feature: Email Scanning & Filtering
│   ├── Email Parser
│   ├── Header Analyzer (SPF, DKIM, DMARC)
│   └── Blacklist/Whitelist Filter
│
├── Main Feature: Threat Classification
│   ├── Spam Filter (Naive Bayes)
│   ├── ML-based Phishing Classifier (NLP)
│   ├── Malware Detector (body/link)
│   ├── Unauthorized Access Detector
│   └── Alert System (subject prefix)
│
├── Main Feature: Secure Delivery
│   ├── SMTP Forwarder
│   └── (Optional) Email Encryption (RSA/PGP)
│
├── Main Feature: Logging & Reporting
│   ├── Database Logging
│   ├── (Optional) Weekly Report Generator
│   └── (Optional) Quarantine Inbox
│
├── Main Feature: Rule-Based Filtering
│   ├── Blacklist/Whitelist Logic
│   └── (Optional) Admin Rule Manager UI
│
├── Main Feature: Attachment Scanning
│   ├── File Type Blocker
│   └── VirusTotal Integration
│
└── Optional Features
    ├── DLP Module (PII Scanner)
    ├── Quarantine Inbox
    ├── Alert System
    ├── Browser Extension (webmail scan)
    └── IMAP Sync (real-time inbox scan)
```