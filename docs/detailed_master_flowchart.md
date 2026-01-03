# Detailed System Flowchart - SERRAS
## Complete Emergency Response Workflow with All Technical Details

This flowchart shows every step, data structure operation, and algorithm detail in the system.

---

## Master Detailed Flowchart

```mermaid
%%{init: {'theme':'base', 'themeVariables': { 'primaryColor':'#3b82f6','primaryTextColor':'#fff','primaryBorderColor':'#1e40af','lineColor':'#6366f1','secondaryColor':'#10b981','tertiaryColor':'#f59e0b'}}}%%
flowchart TD
    Start([🚀 SYSTEM START]) --> InitSystem[Initialize System Components]
    
    InitSystem --> InitGraph[📍 Initialize City Network Graph
    - Create 12 GraphNodes for sectors
    - Add bidirectional edges with weights
    - Saddar, Clifton, Gulshan, DHA, etc.]
    
    InitGraph --> InitVehicles[🚗 Initialize Vehicle Fleet
    - 4 Ambulances at different locations
    - 3 Fire Trucks at stations
    - 4 Police Cars on patrol
    - 2 Rescue Units]
    
    InitVehicles --> CreateDS[Create Data Structures
    - Hash Table capacity=101 prime
    - AVL Tree root=null
    - Request counter=1]
    
    CreateDS --> LaunchGUI[🖥️ Launch GUI Application
    Display MainFrame with tabs]
    
    LaunchGUI --> WaitUser{👤 Wait for User Action}
    
    %% SUBMIT REQUEST PATH
    WaitUser -->|Submit Request| GetInput[📝 User Inputs:
    - Emergency Type dropdown
    - Priority Level dropdown  
    - Location Sector dropdown
    - Description textarea]
    
    GetInput --> ValidateReq{✅ Validate Input?
    Type != null
    Priority != null
    Location exists}
    
    ValidateReq -->|Invalid| ShowErr[❌ Display Error Message
    'Please fill all fields']
    ShowErr --> WaitUser
    
    ValidateReq -->|Valid| GenID[🔢 Generate Request ID
    requestId = 'ER-' + counter
    counter++
    Example: ER-0001]
    
    GenID --> CreateReq[📦 Create EmergencyRequest Object
    - requestId
    - emergencyType
    - priorityValue 1-4
    - location
    - timestamp = LocalDateTime.now
    - status = PENDING]
    
    CreateReq --> HashOp1[🔐 HASH TABLE OPERATION
    1. Calculate hash:
       hash = requestId chars × 31 mod 101
    2. Get bucket index
    3. Check for collision]
    
    HashOp1 --> HashCheck{Collision in
    bucket?}
    
    HashCheck -->|Yes| HashChain[Add to chain
    LinkedList in bucket
    O1 amortized]
    
    HashCheck -->|No| HashDirect[Direct insert
    into bucket
    O1 time]
    
    HashChain --> HashStore[✓ Stored in Hash Table
    Fast O1 lookup by ID]
    HashDirect --> HashStore
    
    HashStore --> AVLOp1[🌲 AVL TREE OPERATION
    1. Start at root node
    2. Compare priority values]
    
    AVLOp1 --> AVLCompare{Compare:
    new priority vs
    current node?}
    
    AVLCompare -->|Less than
    Higher Priority| AVLLeft[Traverse LEFT subtree
    Critical before High
    High before Medium]
    
    AVLCompare -->|Greater than
    Lower Priority| AVLRight[Traverse RIGHT subtree
    Lower priority goes right]
    
    AVLLeft --> AVLInsert[Insert as new node
    Set height = 1]
    AVLRight --> AVLInsert
    
    AVLInsert --> UpdateHeight[📏 Update Heights
    Backtrack to root
    height = 1 + max left right]
    
    UpdateHeight --> CalcBF[Calculate Balance Factor
    BF = height left - height right]
    
    CalcBF --> CheckBal{Balance
    Factor?}
    
    CheckBal -->|BF > 1| LeftHeavy[⚖️ Left Heavy Tree]
    CheckBal -->|BF < -1| RightHeavy[⚖️ Right Heavy Tree]
    CheckBal -->|-1 ≤ BF ≤ 1| Balanced[✓ Tree Balanced
    No rotation needed]
    
    LeftHeavy --> CheckLL{Left child
    BF ≥ 0?}
    CheckLL -->|Yes LL Case| RotateR[🔄 RIGHT ROTATION
    1. Make left child new root
    2. Old root becomes right
    3. Update heights]
    CheckLL -->|No LR Case| DoubleLR[🔄🔄 LEFT-RIGHT ROTATION
    1. Left rotate left child
    2. Right rotate node]
    
    RightHeavy --> CheckRR{Right child
    BF ≤ 0?}
    CheckRR -->|Yes RR Case| RotateL[🔄 LEFT ROTATION
    1. Make right child new root
    2. Old root becomes left
    3. Update heights]
    CheckRR -->|No RL Case| DoubleRL[🔄🔄 RIGHT-LEFT ROTATION
    1. Right rotate right child  
    2. Left rotate node]
    
    RotateR --> AVLDone[✓ AVL Tree Balanced
    Guaranteed Olog n height]
    DoubleLR --> AVLDone
    RotateL --> AVLDone
    DoubleRL --> AVLDone
    Balanced --> AVLDone
    
    AVLDone --> ConfirmReq[✅ Display Confirmation
    'Request ER-0001 submitted
    Priority: Critical
    You will be helped soon']
    
    ConfirmReq --> UpdateDash[🔄 Update Dashboard
    Refresh statistics
    Update request table]
    
    UpdateDash --> WaitUser
    
    %% DISPATCH PATH
    WaitUser -->|Dispatch| GetPriority[🎯 Get Highest Priority
    1. Access AVL Tree root
    2. Traverse to leftmost node
    Leftmost = Highest Priority]
    
    GetPriority --> TraverseAVL[Walk left child pointers
    while left != null
    current = current.left]
    
    TraverseAVL --> CheckReqAvail{Request
    Found?}
    
    CheckReqAvail -->|No| NoReq[📢 Display:
    'No pending requests in queue']
    NoReq --> WaitUser
    
    CheckReqAvail -->|Yes| ExtractReq[📤 Extract Request
    requestId = ER-0001
    type = Medical
    priority = Critical
    location = Clifton]
    
    ExtractReq --> MapVehicle[🚑 Map Emergency to Vehicle Type
    Medical → Ambulance
    Fire → Fire Truck
    Police/Accident → Police Car
    Disaster → Rescue Unit]
    
    MapVehicle --> GetVehicles[Query VehicleManager
    Get all vehicles of type]
    
    GetVehicles --> FilterAvail[Filter by status
    status == AVAILABLE]
    
    FilterAvail --> CheckVehAvail{Any
    Available?}
    
    CheckVehAvail -->|No Specific Type| TryAny[Try ANY vehicle type
    Search all available vehicles]
    
    TryAny --> CheckAnyAvail{Any vehicle
    at all?}
    
    CheckAnyAvail -->|No| NoVeh[❌ Error:
    'No vehicles available
    All units busy']
    NoVeh --> LogErr[Log error event]
    LogErr --> WaitUser
    
    CheckVehAvail -->|Yes| FoundVeh[✓ Found vehicles
    Example: AMB-01, AMB-02]
    CheckAnyAvail -->|Yes| FoundVeh
    
    FoundVeh --> CalcDist[📐 Calculate distance for each
    vehicle to incident location
    Use Graph shortest path]
    
    CalcDist --> MapLoc[🗺️ Map Locations to Graph Nodes
    Clifton → Node N2
    Vehicle at Saddar → Node N1]
    
    MapLoc --> InitDijk[⚙️ DIJKSTRA'S ALGORITHM INIT
    1. distances all nodes = ∞
    2. distances start = 0
    3. previous nodes = empty
    4. priority queue = empty
    5. visited = empty set]
    
    InitDijk --> AddStartPQ[Add start node to PQ
    PQ.add start, 0]
    
    AddStartPQ --> DijkLoop{PQ
    Empty?}
    
    DijkLoop -->|Yes| NoRoute[No route exists
    Blocked or disconnected]
    NoRoute --> TryAlt[Try alternative
    unblock roads?]
    TryAlt --> DijkLoop
    
    DijkLoop -->|No| PopMin[Pop node with min distance
    current = PQ.extractMin]
    
    PopMin --> MarkVis[Mark as visited
    visited.add current]
    
    MarkVis --> CheckDest{current ==
    destination?}
    
    CheckDest -->|Yes| ReconPath[🛤️ RECONSTRUCT PATH
    1. Start at destination
    2. Follow previous pointers
    3. Build path list backwards
    4. Reverse to get forward path]
    
    ReconPath --> PathFound[✓ Path Found
    Example: N1 → N10 → N2
    Route: Saddar → Tariq Rd → Clifton]
    
    CheckDest -->|No| GetEdges[Get all edges from current
    For each neighbor]
    
    GetEdges --> LoopEdges{More
    edges?}
    
    LoopEdges -->|No| DijkLoop
    
    LoopEdges -->|Yes| CheckBlocked{Edge
    blocked?}
    
    CheckBlocked -->|Yes| LoopEdges
    
    CheckBlocked -->|No| CalcNewDist[Calculate new distance
    newDist = dist current
    + edge.weight]
    
    CalcNewDist --> CompDist{newDist <
    dist neighbor?}
    
    CompDist -->|No| LoopEdges
    
    CompDist -->|Yes| UpdateDist[✏️ Update:
    - distances neighbor = newDist
    - previous neighbor = current
    - PQ.add neighbor, newDist]
    
    UpdateDist --> LoopEdges
    
    PathFound --> CalcMetrics[📊 Calculate Metrics
    - Total distance = sum weights
    - ETA = distance / 40 kmh
    - ETA in minutes]
    
    CalcMetrics --> AssignVeh[🎯 ASSIGN VEHICLE
    1. Set vehicle.status = DISPATCHED
    2. Set vehicle.assignedRequest = ER-0001
    3. Set request.status = DISPATCHED
    4. Set request.assignedVehicle = AMB-01]
    
    AssignVeh --> RemoveAVL[🗑️ REMOVE FROM AVL TREE
    1. Find node with request
    2. Delete node
    3. Rebalance if needed]
    
    RemoveAVL --> RemoveCase{Node has
    children?}
    
    RemoveCase -->|No children| DirectRemove[Simple delete
    Parent points to null]
    
    RemoveCase -->|One child| ReplaceChild[Replace with child
    Connect parent to child]
    
    RemoveCase -->|Two children| FindSucc[Find in-order successor
    Rightmost in left subtree
    Replace and delete successor]
    
    DirectRemove --> RebalanceAVL[Rebalance AVL Tree
    Update heights
    Check balance factors
    Rotate if needed]
    ReplaceChild --> RebalanceAVL
    FindSucc --> RebalanceAVL
    
    RebalanceAVL --> CreateLog[📝 CREATE DISPATCH LOG
    Entry with:
    - Log ID LOG-00001
    - Request ID ER-0001
    - Vehicle ID AMB-01
    - Route path list
    - Distance 5.2 km
    - ETA 8 minutes
    - Timestamp
    - Action: Dispatched]
    
    CreateLog --> StoreLog[Store in LogManager
    logs.add dispatchLog]
    
    StoreLog --> DisplayResult[✅ DISPLAY RESULT
    ━━━━━━━━━━━━━━━
    ✓ DISPATCH SUCCESSFUL
    
    Request: ER-0001
    Type: Medical
    Priority: Critical
    Location: Clifton
    
    Dispatched: AMB-01 Ambulance
    Route: Saddar → Tariq Rd → Clifton
    Distance: 5.20 km
    ETA: 8 minutes
    ━━━━━━━━━━━━━━━]
    
    DisplayResult --> UpdateAll[🔄 UPDATE ALL DISPLAYS
    1. Dashboard statistics
    2. Priority queue table
    3. Vehicle status
    4. Request table]
    
    UpdateAll --> WaitUser
    
    %% VIEW LOGS PATH
    WaitUser -->|View Logs| QueryLogs[Query LogManager
    getAllLogs]
    
    QueryLogs --> SortLogs[Sort by timestamp
    Most recent first]
    
    SortLogs --> DisplayTable[📋 Display in Table
    Columns: Log ID, Request,
    Type, Priority, Vehicle,
    Distance, ETA, Time]
    
    DisplayTable --> WaitSelect{User selects
    log row?}
    
    WaitSelect -->|Yes| ShowDetail[Show detailed info:
    Complete log.toDetailedString
    with route breakdown]
    
    ShowDetail --> WaitExport{Export
    requested?}
    
    WaitExport -->|Yes| ExportFile[💾 Export to File
    Write all logs to .txt
    With formatting]
    
    ExportFile --> ConfirmExport[✓ Exported successfully
    dispatch_logs.txt]
    
    ConfirmExport --> WaitUser
    WaitExport -->|No| WaitUser
    WaitSelect -->|No| WaitUser
    
    %% EXIT PATH
    WaitUser -->|Exit System| SaveState[💾 Save System State
    Optional: Persist data]
    
    SaveState --> Cleanup[Cleanup Resources
    Close connections if any]
    
    Cleanup --> End([🏁 SYSTEM END])
    
    %% STYLING
    style Start fill:#3b82f6,stroke:#1e40af,color:#fff
    style End fill:#10b981,stroke:#059669,color:#fff
    style WaitUser fill:#f59e0b,stroke:#d97706,color:#fff
    style HashStore fill:#8b5cf6,stroke:#7c3aed,color:#fff
    style AVLDone fill:#8b5cf6,stroke:#7c3aed,color:#fff
    style PathFound fill:#10b981,stroke:#059669,color:#fff
    style DisplayResult fill:#10b981,stroke:#059669,color:#fff
    style NoReq fill:#ef4444,stroke:#dc2626,color:#fff
    style NoVeh fill:#ef4444,stroke:#dc2626,color:#fff
    style NoRoute fill:#ef4444,stroke:#dc2626,color:#fff
    style ShowErr fill:#ef4444,stroke:#dc2626,color:#fff
```

---

## Key Technical Details Shown

### 1. **Hash Table Operations** 🔐
- Hash function: `hash = (chars × 31) mod 101`
- Collision handling with chaining
- O(1) average insert/search time
- Load factor monitoring

### 2. **AVL Tree Operations** 🌲
- Priority-based insertion (Critical=1 to Low=4)
- Four rotation types: LL, RR, LR, RL
- Balance factor calculation: `BF = height(left) - height(right)`
- Height updates after every modification
- Guaranteed O(log n) operations

### 3. **Dijkstra's Algorithm** 🗺️
- Distance initialization (∞ for all except start=0)
- Priority queue for efficient min extraction
- Relaxation of edges: `if newDist < currentDist then update`
- Path reconstruction using previous pointers
- Handles blocked roads dynamically

### 4. **Data Flow**
- Request storage: GUI → RequestManager → Hash Table + AVL Tree
- Dispatch flow: AVL Tree → VehicleManager → Graph → LogManager
- Update propagation: All changes reflect in Dashboard

### 5. **Error Handling**
- Input validation before processing
- No requests available scenario
- No vehicles available scenario
- No route found (blocked roads)

---

## Complexity Analysis

| Operation | Time Complexity | Space Complexity |
|-----------|----------------|------------------|
| Submit Request | O(log n) | O(1) |
| Hash Table Insert | O(1) avg | O(n) total |
| AVL Tree Insert | O(log n) | O(log n) stack |
| Get Highest Priority | O(log n) | O(1) |
| Dijkstra's Algorithm | O((V+E) log V) | O(V) |
| Create Log | O(1) | O(1) |

Where:
- n = number of requests
- V = number of graph vertices (12 in our case)
- E = number of edges (18 bidirectional roads)

---

## Usage in Report

This detailed flowchart shows:
- ✅ Every algorithm step
- ✅ All data structure operations
- ✅ Complete error handling
- ✅ Technical complexity details
- ✅ User interaction flow

**Perfect for explaining the complete system in your report!** 📊

