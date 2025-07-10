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

  %% DASHBOARD GROUP
  subgraph DASHBOARD [Dashboard Display]
    direction TB
    C1[Display dashboard with options]
    C2{Select Feature}
    B4 --> C1 --> C2
  end

  %% FEATURES GROUP
  subgraph FEATURES [Communication Features]
    direction LR
    D1[File Transfer]
    D2[Chat Messaging]
    D3[Clipboard Sharing]
    C2 --> D1
    C2 --> D2
    C2 --> D3
  end

  %% SERVER PROCESSING GROUP
  subgraph SERVER [Server Processing]
    direction TB
    E1[Process & route files]
    E2[Broadcast chat messages]
    E3[Broadcast clipboard data]
    D1 --> E1 --> C1
    D2 --> E2 --> C1
    D3 --> E3 --> C1
  end

  %% SESSION TERMINATION GROUP
  subgraph TERMINATION [Session Termination]
    direction TB
    F1{User ends session?}
    F2[Disconnect from server]
    F3[Clean up session]
    F4[End]
    C1 --> F1
    F1 -->|Yes| F2 --> F3 --> F4
    F1 -->|No| C1
  end

  %% CONNECTION FROM INITIATION TO USER CONNECTION
  A2 --> B1







```