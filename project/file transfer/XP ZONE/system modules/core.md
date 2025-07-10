```mermaid
graph TD
    User_Browser --> Web_Interface_Module
    Web_Interface_Module --> File_Transfer_Module
    Web_Interface_Module --> Clipboard_Sharing_Module
    Web_Interface_Module --> QR_Code_Connection_Module
    Web_Interface_Module --> Flask_Backend
    Flask_Backend --> Android_Automation_Module
    Flask_Backend --> Local_Storage

```