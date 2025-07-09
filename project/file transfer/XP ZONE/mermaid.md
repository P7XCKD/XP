```mermaid
flowchart TD
  A[User opens browser on device] --> B[Access connection info page]
  B --> C1[Manually enter displayed URL]
  B --> C2[Scan QR code]
  C1 --> D[Connect to Flask server]
  C2 --> D
  D --> E[Session established]
  E --> F[Display dashboard with options]
  F --> G{User selects action}
  G -->|Upload file| H[File uploaded to server]
  G -->|Download file| I[Request file from server]
  G -->|Send message| J[Send chat message]
  G -->|Receive message| K[Receive chat message]
  G -->|Share clipboard| L[Send clipboard data]
  G -->|Receive clipboard| M[Receive clipboard data]
  
  H --> N[Server processes file]
  I --> N
  J --> O[Server broadcasts message to peers]
  K --> P[Display message on UI]
  L --> Q[Server broadcasts clipboard data]
  M --> R[Update clipboard on UI]

  N --> S[Notify sender and receivers]
  S --> F
  O --> F
  Q --> F
  P --> F
  R --> F

  F --> T{User ends session?}
  T -->|Yes| U[Disconnect from server]
  U --> V[Clean up session]
  V --> W[End]
  T -->|No| F

```