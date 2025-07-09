```mermaid
graph LR
    A[Device A<br>PC or Android<br><ul><li>Runs Flask backend</li><li>Termux on Android</li></ul>] 
    B[Device B<br>PC or Android<br><ul><li>Browser Access</li></ul>]
    LAN[Local Area Network<br>Wi-Fi or Hotspot]
    QR[QR Code or IP Info]
    Scanner[QR Code Scanner]

    A -- LAN connection --> LAN
    B -- LAN connection --> LAN

    A -- Shares --> QR
    B -- Scans --> Scanner

    QR -.-> Scanner

```