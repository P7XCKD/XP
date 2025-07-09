```mermaid
flowchart TD
    U1[1 Flask Server PC or Termux Android]
    LAN2[2 Local Area Network Wi-Fi or Hotspot]
    D3[3 User Device Browser]
    QR4[4 Scan QR Code]
    L5[5 View Access Link]
    C6[6 Connect to Flask Server]
    F7[7 File Transfer and Messaging]

    U1 --> LAN2
    LAN2 --> D3
    D3 --> QR4
    D3 --> L5
    QR4 --> C6
    L5 --> C6
    C6 --> F7
    F7 <--> U1




```