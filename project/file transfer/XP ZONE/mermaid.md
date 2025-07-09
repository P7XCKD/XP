```mermaid



flowchart LR

  %% INITIATION GROUP
  subgraph INITIATION [Server Initialization]
    direction TB
    A1[Start Flask server or Launch app]
    A2[Initialize Flask server]
    A1 --> A2
  end

  %% USER CONNECTION GROUP
  subgraph CONNECTION [User Connection]
    direction TB
    B1[User opens browser]
    B2[View connection info page]
    B3[Connect via URL or QR code]
    B4[Session Established]
    B1 --> B2 --> B3 --> B4
  end

  %% WEB CONNECTION GROUP (2x2 Layout)
  subgraph WEBCONN [Web Connection]
    direction LR
    W1[Display QR Code] --> W3[Copy to Clipboard]
    W2[Show Connect URL] --> W4[Scan via Camera]
  end

  %% Flow connections
  A2 --> B1
  B3 --> W1
  B3 --> W2
  B4 --> T1((Dashboard))







```