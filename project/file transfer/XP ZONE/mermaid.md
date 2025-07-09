```mermaid
flowchart TD

  subgraph INIT [Initialization Phase]
    S[Start Flask server / Launch app] --> I[Server initialization]
  end

  subgraph CONNECT [User Connection Phase]
    I --> A[User opens browser on device]
    A --> B[Access connection info page]
    B --> C[Connect to Flask server via URL or QR code]
    C --> D[Session established]
  end

  subgraph DASHBOARD [Dashboard Interaction Phase]
    D --> E[Display dashboard with communication features]
    E --> F{User uses features}
    F --> G[File transfer]
    F --> H[Chat messaging]
    F --> I1[Clipboard sharing]
  end

  subgraph SERVER [Server-side Handling]
    G --> J[Server processes and routes files]
    H --> K[Server broadcasts chat messages]
    I1 --> L[Server broadcasts clipboard data]

    J --> E
    K --> E
    L --> E
  end

  subgraph SESSION [Session Termination]
    E --> M{User ends session?}
    M -->|Yes| N[Disconnect from server]
    N --> O[Clean up session]
    O --> P[End]
    M -->|No| E
  end


```