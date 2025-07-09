```mermaid
flowchart TD
    UserDevice[User Device Browser]
    ScanQR[Scan QR Code]
    ViewLink[View Access Link]
    ConnectServer[Connect to Flask Server]
    FlaskBackend[Flask Backend on PC or Termux on Android]
    LAN[Local Area Network]

    UserDevice --> ScanQR
    UserDevice --> ViewLink
    ScanQR --> ConnectServer
    ViewLink --> ConnectServer
    ConnectServer --> LAN
    LAN --> FlaskBackend
    FlaskBackend --> LAN
    LAN --> UserDevice


```