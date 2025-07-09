```mermaid

flowchart TD

  %% START FROM DASHBOARD DIRECTLY
  A1[Open App (Starts at Dashboard)]

  %% DASHBOARD GROUP
  subgraph DASHBOARD [Dashboard Display]
    direction TB
    B1[Display dashboard with options]
    B2{Select Feature}
    A1 --> B1 --> B2
  end

  %% FEATURES GROUP
  subgraph FEATURES [Communication Features]
    direction LR
    C1[File Transfer]
    C2[Chat Messaging]
    C3[Clipboard Sharing]
    B2 --> C1
    B2 --> C2
    B2 --> C3
  end

  %% SERVER PROCESSING GROUP
  subgraph SERVER [Server Processing]
    direction TB
    D1[Process & route files]
    D2[Broadcast chat messages]
    D3[Broadcast clipboard data]
    C1 --> D1 --> B1
    C2 --> D2 --> B1
    C3 --> D3 --> B1
  end

  %% SESSION TERMINATION GROUP
  subgraph TERMINATION [Session Termination]
    direction TB
    E1{User ends session?}
    E2[Disconnect & Clean up]
    E3[End]
    B1 --> E1
    E1 -->|Yes| E2 --> E3
    E1 -->|No| B1
  end


```