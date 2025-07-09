```mermaid
flowchart TD
  A[User opens browser on device] --> B[Access connection info page]
  B --> C1[Manually enter displayed URL]
  B --> C2[Scan QR code]
  C1 --> D[Connect to Flask server]
  C2 --> D
  D --> E[Session established]
  E --> F[Display dashboard with communication features]
  F --> G{User uses features}
  G --> H[File transfer]
  G --> I[Chat messaging]
  G --> J[Clipboard sharing]

  H --> K[Server processes and routes files]
  I --> L[Server broadcasts chat messages]
  J --> M[Server broadcasts clipboard data]

  K --> F
  L --> F
  M --> F

  F --> N{User ends session?}
  N -->|Yes| O[Disconnect from server]
  O --> P[Clean up session]
  P --> Q[End]
  N -->|No| F


```