# Additional Diagrams for SERRAS Report

This document contains additional professional diagrams to enhance your project report.

---

## 1. Data Flow Diagram (DFD) - Level 1

![Data Flow Diagram](file:///C:/Users/abc/.gemini/antigravity/brain/cd208228-0329-499f-94bd-ee6329095b02/data_flow_diagram_1767132005827.png)

### Description:
Shows how data flows through the system from external entities (Citizen, Control Center Operator, System Administrator) through various processes and data stores.

**Key Data Flows:**
- Emergency requests flow from citizens to storage
- Dispatch commands from control center
- Logs and reports to administrators

---

## 2. Module Interaction Diagram

![Module Interaction](file:///C:/Users/abc/.gemini/antigravity/brain/cd208228-0329-499f-94bd-ee6329095b02/module_interaction_diagram_1767132025843.png)

### Description:
Illustrates how different modules communicate across the three-tier architecture (Presentation, Business Logic, Data Structures).

---

## 3. Activity Diagram - Emergency Request Lifecycle

```mermaid
%%{init: {'theme':'base', 'themeVariables': { 'primaryColor':'#3b82f6','primaryTextColor':'#fff','primaryBorderColor':'#1e40af','lineColor':'#6366f1','secondaryColor':'#10b981','tertiaryColor':'#f59e0b'}}}%%
flowchart TD
    Start([Start: Citizen Submits Request]) --> ValidateInput{Valid Input?}
    ValidateInput -->|No| ShowError[Show Error Message]
    ShowError --> Start
    ValidateInput -->|Yes| GenerateID[Generate Unique Request ID]
    GenerateID --> StoreHash[Store in Hash Table]
    GenerateID --> InsertAVL[Insert into AVL Tree by Priority]
    StoreHash --> Confirm[Display Confirmation to Citizen]
    InsertAVL --> Confirm
    Confirm --> WaitDispatch[Wait for Dispatch Command]
    
    WaitDispatch --> GetHighest[Get Highest Priority from AVL Tree]
    GetHighest --> CheckRequest{Request Available?}
    CheckRequest -->|No| EndNoRequest([End: No Requests])
    CheckRequest -->|Yes| SelectVehicle[Determine Vehicle Type Required]
    SelectVehicle --> FindVehicle[Find Nearest Available Vehicle]
    FindVehicle --> CheckVehicle{Vehicle Available?}
    CheckVehicle -->|No| LogError[Log Error: No Vehicles]
    LogError --> EndNoVehicle([End: No Vehicles])
    CheckVehicle -->|Yes| CalcRoute[Calculate Route using Dijkstra]
    CalcRoute --> CheckRoute{Route Found?}
    CheckRoute -->|No| AltRoute[Try Alternative Route]
    AltRoute --> CalcRoute
    CheckRoute -->|Yes| UpdateStatus[Update Request Status]
    UpdateStatus --> AssignVehicle[Assign Vehicle]
    UpdateStatus --> CreateLog[Create Dispatch Log]
    AssignVehicle --> SendNotif[Send Dispatch Notification]
    CreateLog --> SendNotif
    SendNotif --> EndSuccess([End: Dispatch Successful])
    
    style Start fill:#3b82f6,color:#fff
    style EndSuccess fill:#10b981,color:#fff
    style EndNoRequest fill:#ef4444,color:#fff
    style EndNoVehicle fill:#ef4444,color:#fff
    style ValidateInput fill:#f59e0b,color:#000
    style CheckRequest fill:#f59e0b,color:#000
    style CheckVehicle fill:#f59e0b,color:#000
    style CheckRoute fill:#f59e0b,color:#000
```

### Description:
Complete lifecycle of an emergency request from submission through dispatch, showing all decision points and parallel processes.

---

## 4. System Architecture - Layered View

```mermaid
%%{init: {'theme':'base'}}%%
graph TB
    subgraph Layer1["🎨 Presentation Layer (Java Swing)"]
        GUI1[MainFrame GUI]
        GUI2[Dashboard Panel]
        GUI3[Request Panel]
        GUI4[Dispatch Panel]
        GUI5[Log Panel]
    end
    
    subgraph Layer2["⚙️ Application Layer (Business Logic)"]
        BL1[Request Management Service]
        BL2[Dispatch Coordination Service]
        BL3[Vehicle Management Service]
        BL4[Route Calculation Service]
        BL5[Logging Service]
    end
    
    subgraph Layer3["📦 Domain Layer (Models)"]
        DM1[EmergencyRequest]
        DM2[EmergencyVehicle]
        DM3[DispatchLog]
        DM4[Constants & Utils]
    end
    
    subgraph Layer4["🔧 Data Structures Layer"]
        DS1["Graph
        Dijkstra's Algorithm"]
        DS2["AVL Tree
        Self-Balancing"]
        DS3["Hash Table
        Chaining"]
    end
    
    subgraph Layer5["💾 Data Layer"]
        DATA1[In-Memory Storage]
        DATA2[City Network Graph]
        DATA3[Vehicle Fleet Data]
        DATA4[Request Queue]
    end
    
    GUI1 --> BL1
    GUI2 --> BL1
    GUI3 --> BL1
    GUI4 --> BL2
    GUI5 --> BL5
    
    BL1 --> DM1
    BL2 --> DM1
    BL2 --> DM2
    BL3 --> DM2
    BL4 --> DS1
    BL5 --> DM3
    
    BL1 --> DS2
    BL1 --> DS3
    BL2 --> DS1
    BL3 --> DS1
    
    DS1 --> DATA2
    DS2 --> DATA4
    DS3 --> DATA1
    
    style Layer1 fill:#dbeafe,stroke:#3b82f6
    style Layer2 fill:#d1fae5,stroke:#10b981
    style Layer3 fill:#fed7aa,stroke:#f59e0b
    style Layer4 fill:#e9d5ff,stroke:#a855f7
    style Layer5 fill:#e5e7eb,stroke:#6b7280
```

### Description:
Five-layer architecture showing clear separation of concerns from presentation to data storage.

---

## 5. Component Diagram

```mermaid
%%{init: {'theme':'base'}}%%
graph LR
    subgraph GUI["GUI Components 🖥️"]
        Dashboard["📊 Dashboard"]
        RequestUI["🆘 RequestUI"]
        DispatchUI["🚑 DispatchUI"]
        LogViewer["📋 LogViewer"]
    end
    
    subgraph Core["Core System Components ⚙️"]
        RM["RequestManager
        + submitRequest
        + getHighestPriority"]
        
        DM["DispatchManager
        + processRequest
        + assignVehicle"]
        
        VM["VehicleManager
        + findNearest
        + updateStatus"]
        
        RC["RouteCalculator
        + calculateRoute
        + estimateTime"]
        
        LM["LogManager
        + addLog
        + exportLogs"]
    end
    
    subgraph DS["Data Structures 🔧"]
        Graph["Graph Engine
        + findShortestPath
        + Dijkstra's Algorithm"]
        
        AVL["AVL Tree Engine
        + insert
        + removeHighest
        + balance"]
        
        Hash["Hash Table Engine
        + insert/search
        + collision handling"]
    end
    
    Dashboard --> RM
    Dashboard --> VM
    Dashboard --> LM
    RequestUI --> RM
    DispatchUI --> DM
    LogViewer --> LM
    
    RM --> Hash
    RM --> AVL
    DM --> RM
    DM --> VM
    DM --> RC
    DM --> LM
    VM --> Graph
    RC --> Graph
    
    style GUI fill:#dbeafe,stroke:#3b82f6
    style Core fill:#d1fae5,stroke:#10b981
    style DS fill:#e9d5ff,stroke:#a855f7
```

### Description:
Component-level view showing interfaces and dependencies between major system components.

---

## 6. Deployment Diagram

```mermaid
%%{init: {'theme':'base'}}%%
graph TB
    subgraph Client["🖥️ Client Workstation
    Windows 10/11 | JRE 8+ | 512 MB RAM"]
        GUI_APP["«artifact»
        SERRAS GUI Application
        ▪ MainFrame.class
        ▪ Dashboard/Request/Dispatch Panels
        ▪ StyleHelper Components"]
    end
    
    subgraph Server["🖥️ Application Server
    Windows/Linux | JVM | 1 GB RAM"]
        BIZ_LOGIC["«artifact»
        Core Business Logic
        ▪ RequestManager.class
        ▪ DispatchManager.class
        ▪ VehicleManager.class
        ▪ RouteCalculator.class"]
        
        DS_ENGINE["«artifact»
        Data Structure Engine
        ▪ Graph.class (Dijkstra's)
        ▪ AVLTree.class (Balancing)
        ▪ HashTable.class (Chaining)"]
    end
    
    subgraph Storage["💾 Data Storage
    In-Memory | Java Collections"]
        DATA["«artifact»
        System Data
        ▪ Emergency Requests (Hash Table)
        ▪ Priority Queue (AVL Tree)
        ▪ City Network (Graph)
        ▪ Dispatch Logs (List)
        ▪ Vehicle Fleet (Map)"]
    end
    
    GUI_APP -->|"<<Local Method Calls>>"| BIZ_LOGIC
    BIZ_LOGIC -->|"<<In-Process>>"| DS_ENGINE
    DS_ENGINE -->|"<<Direct Memory Access>>"| DATA
    
    style Client fill:#dbeafe,stroke:#3b82f6
    style Server fill:#d1fae5,stroke:#10b981
    style Storage fill:#fed7aa,stroke:#f59e0b
```

### Description:
Deployment architecture showing that SERRAS is a standalone Java application running in a single JVM with no external dependencies.

---

## 7. State Diagram - Emergency Request States

```mermaid
%%{init: {'theme':'base'}}%%
stateDiagram-v2
    [*] --> Submitted: Citizen submits request
    
    Submitted --> Validated: Input validation passed
    Submitted --> Rejected: Validation failed
    Rejected --> [*]
    
    Validated --> Pending: Stored in Hash Table
    & Inserted in AVL Tree
    
    Pending --> Dispatched: Vehicle assigned
    & Route calculated
    
    Dispatched --> InProgress: Vehicle en route
    
    InProgress --> Completed: Emergency resolved
    InProgress --> Cancelled: Request cancelled
    
    Pending --> Cancelled: Manual cancellation
    
    Completed --> [*]
    Cancelled --> [*]
    
    note right of Pending
        Request is in AVL Tree
        waiting for dispatch
    end note
    
    note right of Dispatched
        Vehicle assigned
        Log entry created
    end note
```

### Description:
Shows all possible states of an emergency request and the transitions between them.

---

## 8. Use Case Diagram

```mermaid
%%{init: {'theme':'base'}}%%
graph LR
    Citizen((Citizen))
    Operator((Control Center
    Operator))
    Admin((System
    Administrator))
    
    subgraph SERRAS["SERRAS System"]
        UC1[Submit Emergency Request]
        UC2[View Request Status]
        UC3[Dispatch Emergency Vehicle]
        UC4[Monitor Active Incidents]
        UC5[View Dispatch History]
        UC6[Generate Reports]
        UC7[Manage Vehicles]
        UC8[Configure System]
        UC9[View System Statistics]
    end
    
    Citizen --> UC1
    Citizen --> UC2
    
    Operator --> UC3
    Operator --> UC4
    Operator --> UC5
    Operator --> UC6
    Operator --> UC7
    
    Admin --> UC8
    Admin --> UC9
    Admin --> UC6
    
    UC3 -.includes.-> UC1
    UC4 -.includes.-> UC1
    UC5 -.includes.-> UC3
    UC6 -.includes.-> UC5
    
    style Citizen fill:#3b82f6,color:#fff
    style Operator fill:#10b981,color:#fff
    style Admin fill:#f59e0b,color:#fff
    style SERRAS fill:#f3f4f6,stroke:#6b7280
```

### Description:
Shows the different types of users and their interactions with the system.

---

## 9. ER Diagram - Data Models

```mermaid
%%{init: {'theme':'base'}}%%
erDiagram
    EMERGENCY_REQUEST ||--o{ DISPATCH_LOG : "generates"
    EMERGENCY_VEHICLE ||--o{ DISPATCH_LOG : "participates in"
    EMERGENCY_REQUEST ||--o| EMERGENCY_VEHICLE : "assigned to"
    GRAPH_NODE ||--|{ EDGE : contains
    EDGE }o--|| GRAPH_NODE : "points to"
    
    EMERGENCY_REQUEST {
        string requestId PK
        string emergencyType
        int priorityValue
        string location
        datetime timestamp
        string status
        string assignedVehicleId FK
        string description
    }
    
    EMERGENCY_VEHICLE {
        string vehicleId PK
        string vehicleType
        string currentLocation
        string status
        string assignedRequestId FK
    }
    
    DISPATCH_LOG {
        string logId PK
        string requestId FK
        string vehicleId FK
        list route
        double estimatedDistance
        int estimatedTime
        datetime timestamp
        string action
    }
    
    GRAPH_NODE {
        string id PK
        string name
        list edges
    }
    
    EDGE {
        GraphNode destination
        double weight
        boolean isBlocked
    }
```

### Description:
Entity-Relationship diagram showing the data model and relationships between core entities.

---

## 10. Algorithm Flowchart - Dijkstra's Shortest Path

```mermaid
%%{init: {'theme':'base', 'themeVariables': { 'primaryColor':'#3b82f6'}}}%%
flowchart TD
    Start([Start: Find Shortest Path
    from Start to End Node]) --> Init[Initialize:
    - All distances = ∞
    - Start distance = 0
    - Create Priority Queue
    - Previous nodes = empty]
    
    Init --> AddStart[Add start node to PQ
    with distance 0]
    
    AddStart --> CheckPQ{Priority Queue
    Empty?}
    
    CheckPQ -->|Yes| NoPath[No path found]
    NoPath --> ReturnEmpty([Return Empty List])
    
    CheckPQ -->|No| Extract[Extract node with
    minimum distance from PQ]
    
    Extract --> CheckEnd{Current node
    = End node?}
    
    CheckEnd -->|Yes| Reconstruct[Reconstruct path by
    backtracking through
    previous nodes]
    Reconstruct --> ReturnPath([Return Path List])
    
    CheckEnd -->|No| GetNeighbors[Get all edges/neighbors
    of current node]
    
    GetNeighbors --> LoopEdges{For each
    neighbor}
    
    LoopEdges -->|More edges| CheckBlocked{Edge
    Blocked?}
    
    CheckBlocked -->|Yes| LoopEdges
    
    CheckBlocked -->|No| CalcDist[Calculate new distance:
    current distance + edge weight]
    
    CalcDist --> CompDist{New distance <
    existing distance?}
    
    CompDist -->|No| LoopEdges
    
    CompDist -->|Yes| Update[Update distance
    Update previous node
    Add to Priority Queue]
    
    Update --> LoopEdges
    
    LoopEdges -->|No more edges| CheckPQ
    
    style Start fill:#3b82f6,color:#fff
    style ReturnPath fill:#10b981,color:#fff
    style ReturnEmpty fill:#ef4444,color:#fff
    style CheckPQ fill:#f59e0b,color:#000
    style CheckEnd fill:#f59e0b,color:#000
    style CheckBlocked fill:#f59e0b,color:#000
    style CompDist fill:#f59e0b,color:#000
```

### Description:
Detailed flowchart of Dijkstra's algorithm implementation used in the RouteCalculator component.

---

## 11. AVL Tree Balancing - Rotation Types

```mermaid
%%{init: {'theme':'base'}}%%
flowchart TD
    Start([Node Inserted/Deleted]) --> UpdateHeight[Update height of node]
    
    UpdateHeight --> CalcBF[Calculate Balance Factor
    BF = height left - height right]
    
    CalcBF --> CheckBF{Balance
    Factor?}
    
    CheckBF -->|BF > 1
    Left Heavy| CheckLeft{Left child
    BF?}
    
    CheckLeft -->|">= 0
    LL Case"| RotateRight[Perform Right Rotation]
    
    CheckLeft -->|"< 0
    LR Case"| LeftRotateThenRight[1. Left rotate left child
    2. Right rotate node]
    
    CheckBF -->|BF < -1
    Right Heavy| CheckRight{Right child
    BF?}
    
    CheckRight -->|"<= 0
    RR Case"| RotateLeft[Perform Left Rotation]
    
    CheckRight -->|"> 0
    RL Case"| RightRotateThenLeft[1. Right rotate right child
    2. Left rotate node]
    
    CheckBF -->|-1 <= BF <= 1
    Balanced| Done([Tree Balanced])
    
    RotateRight --> UpdateHeights[Update heights
    of rotated nodes]
    RotateLeft --> UpdateHeights
    LeftRotateThenRight --> UpdateHeights
    RightRotateThenLeft --> UpdateHeights
    
    UpdateHeights --> Done
    
    style Start fill:#3b82f6,color:#fff
    style Done fill:#10b981,color:#fff
    style CheckBF fill:#f59e0b,color:#000
    style CheckLeft fill:#f59e0b,color:#000
    style CheckRight fill:#f59e0b,color:#000
    style RotateRight fill:#a855f7,color:#fff
    style RotateLeft fill:#a855f7,color:#fff
    style LeftRotateThenRight fill:#a855f7,color:#fff
    style RightRotateThenLeft fill:#a855f7,color:#fff
```

### Description:
Comprehensive flowchart showing all four rotation types (LL, RR, LR, RL) used in AVL tree self-balancing.

---

## Usage in Your Report

### How to Include These Diagrams:

1. **Copy the Mermaid code** from each section
2. **Paste into your markdown report** - most markdown viewers (including VS Code, GitHub, and many report generators) support Mermaid diagrams
3. **Or take screenshots** of the rendered diagrams from VS Code preview
4. **Use the generated PNG images** for DFD and Module Interaction diagrams (already created)

### Best Practices:

- Use **different diagram types for different purposes**:
  - **DFD** → Data flows
  - **Activity** → Process flows  
  - **Architecture** → System structure
  - **Component** → Module interactions
  - **State** → Object lifecycles
  - **Use Case** → User interactions

- **Reference diagrams in your report** with figure numbers
- **Add captions** explaining what each diagram shows
- **Cross-reference** diagrams when explaining system features

---

**All diagrams created for SERRAS Project**  
Ready to enhance your project report! 📊
