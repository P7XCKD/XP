```mermaid
flowchart TD
  S[Start Flask server / Launch app] --> I[Server initialization\n- Listen on LAN IP & Port\n- Generate URL & QR code]
  I --> A[User opens browser on device]
  A --> B[Access connection info page]
  B --> C[Connect to Flask server via URL or QR code]
  C --> D[Session established]
  D --> E[Display dashboard with communication features]
  E --> F{User uses features}
  F --> G[File transfer]
  F --> H[Chat messaging]
  F --> I1[Clipboard sharing]

  G --> J[Server processes and routes files]
  H --> K[Server broadcasts chat messages]
  I1 --> L[Server broadcasts clipboard data]

  J --> E
  K --> E
  L --> E

  E --> M{User ends session?}
  M -->|Yes| N[Disconnect from server]
  N --> O[Clean up session]
  O --> P[End]
  M -->|No| E


```