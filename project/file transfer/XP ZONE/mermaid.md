```mermaid
flowchart TD
    FlaskServer[Flask Server PC or Termux Android]
    LAN[Local Area Network Wi-Fi or Hotspot]
    UserDevice[User Device Browser]
    Decision{Scan QR Code 
or View Link}
    ScanQR[Scan QR Code]
    ViewLink[View Access Link]
    Connect[Connect to Flask Server]
    FileTransfer[File Transfer and Messaging]

    FlaskServer --> LAN
    LAN --> UserDevice
    UserDevice --> Decision
    Decision --> ScanQR
    Decision --> ViewLink
    ScanQR --> Connect
    ViewLink --> Connect
    Connect --> FileTransfer
    FileTransfer <--> FlaskServer


```