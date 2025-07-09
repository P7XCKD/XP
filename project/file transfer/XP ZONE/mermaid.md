```mermaid






flowchart TD

  %% INITIATION GROUP (Top Right)
  subgraph INITIATION [Server Initialization]
    direction TB
    A1[Start Flask server or Launch app]
    A2[Initialize Flask server]
    A1 --> A2
  end

  %% USER CONNECTION GROUP (Center Left)
  subgraph CONNECTION [User Connection]
    direction TB
    B1[User opens browser]
    B2[View connection info page]
    B3[Connect via URL or QR code]
    B4[Session Established]
    B1 --> B2 --> B3 --> B4
  end

  %% Final Arrow to Test Box
  A2 --> B1
  B4 --> T1[Test]



```