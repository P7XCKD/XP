```mermaid


flowchart LR

  %% INITIATION GROUP
  subgraph INITIATION [Server Initialization]
    direction TB
    A1[Start Flask server or Launch app]
    A2[Initialize Flask server]
    A1 --> A2
  end

  %% USER CONNECTION GROUP (2x2 Layout)
  subgraph CONNECTION [User Connection]
    direction LR
    B1[User opens browser] --> B3[Connect via URL or QR code]
    B2[View connection info page] --> B4[Session Established]
  end

  %% Flow connections
  A2 --> B1
  A2 --> B2
  B3 --> T1((Dashboard))
  B4 --> T1







```