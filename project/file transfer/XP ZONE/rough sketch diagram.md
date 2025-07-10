```mermaid
flowchart TD
    A[Flask Server PC or Termux Android]
    B[Local Area Network Wi-Fi or Hotspot]
    C[User Device Browser]
    D1[Scan QR Code]
    D2[View Access Link]
    E[Connect to Flask Server]
    F[File Transfer and Messaging]

    A --> B
    B --> C
    C --> D1
    C --> D2
    D1 --> E
    D2 --> E
    E --> F
    F --> A


```