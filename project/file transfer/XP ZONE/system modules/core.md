```mermaid
graph TD
    %% User interaction
    User[User via Browser] --> Web_Interface_Module

    %% UI ↔ Backend (bidirectional)
    Web_Interface_Module <--> Flask_Backend

    %% UI to Feature Modules (core)
    Web_Interface_Module --> File_Transfer_Module
    Web_Interface_Module --> Clipboard_Sharing_Module
    Web_Interface_Module --> QR_Code_Connection_Module

    %% Backend to Integration Modules
    Flask_Backend --> Android_Automation_Module

    %% Optional Modules
    Web_Interface_Module --> LAN_Chat_Module
    Flask_Backend --> Encryption_Module

    %% Grouping
    subgraph Core_Modules [Core Modules]
        File_Transfer_Module
        Clipboard_Sharing_Module
        QR_Code_Connection_Module
        Android_Automation_Module
        Web_Interface_Module
        Flask_Backend
    end

    subgraph Optional_Modules [Optional Modules]
        LAN_Chat_Module
        Encryption_Module
    end



```