```mermaid



flowchart LR
  subgraph INIT [Initialization]
    S[Start Flask server / Launch app] --> I[Server initialization]
  end

  subgraph CONNECT [User Connection]
    I --> A[Open browser]
    A --> B[Access connection info page]
    B --> C[Connect via URL or QR code]
    C --> D[Session established]
  end

  subgraph DASHBOARD [Dashboard]
    D --> E[Show dashboard]
    E --> F{User uses features}
    F --> G[File transfer]
    F --> H[Chat messaging]
    F --> I1[Clipboard sharing]
  end

  subgraph SERVER [Server Handling]
    G --> J[Process files]
    H --> K[Broadcast chat]
    I1 --> L[Broadcast clipboard]

    J --> E
    K --> E
    L --> E
  end

  subgraph SESSION [Session End]
    E --> M{End session?}
    M -->|Yes| N[Disconnect]
    N --> O[Clean up]
    O --> P[End]
    M -->|No| E
  end





```