```mermaid
flowchart LR

  %% INITIATION GROUP
  subgraph INITIATION [Server Initialization]
    direction TB
    A1[Start Flask server or Launch app]
    A2[Initialize Flask server]
    A1 --> A2
  end

  %% USER CONNECTION GROUP (Linear flow)
  subgraph CONNECTION [User Connection]
    direction TB
    B1[User opens browser]
    B2[View connection info page]
    B3[Connect via URL or QR]
    B4[Session Established]
    B5((Dashboard))
    
    B1 --> B2 --> B3 --> B4 --> B5
  end

  %% Flow connection from server init to browser access
  A2 --> B1







```
## DIVIDE
***


```mermaid
flowchart LR

  %% INITIATION GROUP
  subgraph INITIATION [Server Initialization]
    direction TB
    A1[Start Flask server or Launch app]
    A2[Initialize Flask server]
    A1 --> A2
  end

  %% USER CONNECTION PLACEHOLDER CIRCLE

  C1((User Connection))  

  %% Flow connections
  A2 --> C1
 


```
***
```mermaid


flowchart TB

  %% Starting point as a circle
  C1((User Connection))

  %% USER CONNECTION GROUP (with subgroup name)
  subgraph CONNECTION [ ]
    direction TB
    B1[User opens browser] --> B3[Connect via URL or QR]
    B3 --> B2[View connection info page]
    B2 --> B4[Session Established]
  end

  %% Final stage as a circle
  T1((Dashboard))

  %% Flow connections
  C1 --> B1
  B4 --> T1




```