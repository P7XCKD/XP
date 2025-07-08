```mermaid
flowchart TB
    subgraph Android_Client [Android Client - Flutter App]
        A1[UI for Messaging and File Transfer]
        A2[QR or NFC Device Pairing]
        A3[WebSocket Communication Module]
    end

    subgraph Web_Browser_Client [Web Browser Client]
        W1[Browser UI for Messaging and Files]
        W2[Clipboard and File Sharing]
        W3[WebSocket Communication Module]
    end

    subgraph Flask_Backend [Flask Backend Server]
        B1[Serve Web Interface]
        B2[Handle WebSocket Connections]
        B3[Encrypted Message and File Router]
        B4[QR and NFC Session Management]
    end

    Android_Client -->|WebSocket over LAN| Flask_Backend
    Web_Browser_Client -->|WebSocket over LAN| Flask_Backend


```