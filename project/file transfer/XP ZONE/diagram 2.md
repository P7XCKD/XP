```mermaid



flowchart TD
  %% INITIATION
  subgraph INITIATION
    A[Start Flask server or Launch app]
    B[Server Initialization]
    A --> B
  end

  %% USER CONNECTION
  subgraph CONNECTION
    C[User opens browser]
    D[View connection info page]
    E[Connect via URL or QR code]
    F[Session Established]
    B --> C
    C --> D
    D --> E
    E --> F
  end

  %% DASHBOARD
  subgraph DASHBOARD
    G[Display Dashboard]
    H{Select Feature}
    F --> G
    G --> H
  end

  %% FEATURES
  subgraph FEATURES
    I[File Transfer]
    J[Chat Messaging]
    K[Clipboard Sharing]
    H --> I
    H --> J
    H --> K
  end

  %% SERVER PROCESSING
  subgraph SERVER
    I1[Process & route files]
    J1[Broadcast chat]
    K1[Broadcast clipboard]
    I --> I1 --> G
    J --> J1 --> G
    K --> K1 --> G
  end

  %% SESSION TERMINATION
  subgraph TERMINATION
    L{End Session?}
    M[Disconnect from server]
    N[Clean up session]
    O[End]
    G --> L
    L -->|Yes| M --> N --> O
    L -->|No| G
  end






```