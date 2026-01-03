# Smart Emergency Response and Resource Allocation System (SERRAS)

## Project Report

### Table of Contents
1. [Executive Summary](#executive-summary)
2. [System Architecture](#system-architecture)
3. [Data Structures Implementation](#data-structures-implementation)
4. [System Components](#system-components)
5. [GUI Design](#gui-design)
6. [Algorithms](#algorithms)
7. [Testing and Verification](#testing-and-verification)
8. [Conclusion](#conclusion)

---

## Executive Summary

**SERRAS** (Smart Emergency Response and Resource Allocation System) is a comprehensive Java-based application designed to manage emergency response operations in a large metropolitan city. The system efficiently handles multiple concurrent incidents with varying priorities using advanced data structures and algorithms.

### Key Features
- ✅ Real-time emergency request processing
- ✅ Priority-based dispatching using AVL Trees
- ✅ Optimal route calculation with Dijkstra's algorithm
- ✅ Fast request lookup using custom Hash Tables
- ✅ Modern, stylish graphical user interface
- ✅ Comprehensive logging and reporting

### Technologies Used
- **Language**: Java (JDK 8+)
- **GUI Framework**: Java Swing
- **Data Structures**: Custom implementations (Graph, AVL Tree, Hash Table)
- **Algorithm**: Dijkstra's shortest path algorithm

---

## System Architecture

### High-Level Overview

```mermaid
graph TB
    A[User Interface Layer] --> B[System Logic Layer]
    B --> C[Data Structures Layer]
    B --> D[Models Layer]
    C --> E[Graph Network]
    C --> F[AVL Tree Priority Queue]
    C --> G[Hash Table Storage]
```

### Package Structure

```
SERRAS/
├── datastructures/    # Custom data structures
├── models/            # Data models
├── system/            # Core business logic
├── gui/              # User interface
└── utils/            # Utilities and constants
```

---

## Data Structures Implementation

### 1. Weighted Graph

**Purpose**: Represents the city road network with intersections as nodes and roads as weighted edges.

**Implementation Highlights**:
- Adjacency list representation for efficient traversal
- Dynamic weight updates for changing traffic conditions
- Road blocking/unblocking capabilities
- Dijkstra's algorithm for shortest path calculation

**Time Complexity**:
- Add Node: O(1)
- Add Edge: O(1)
- Dijkstra's Algorithm: O((V + E) log V) where V = vertices, E = edges

**Code Example**:
```java
public List<String> findShortestPath(String startId, String endId) {
    // Initialize distances and priority queue
    Map<GraphNode, Double> distances = new HashMap<>();
    PriorityQueue<NodeDistance> pq = new PriorityQueue<>();
    
    // Dijkstra's algorithm implementation
    // ... (see Graph.java for full implementation)
}
```

### 2. AVL Tree

**Purpose**: Maintains emergency requests in priority order with guaranteed O(log n) operations.

**Implementation Highlights**:
- Self-balancing binary search tree
- Priority-based ordering (critical > high > medium > low)
- Automatic rotations (left, right, left-right, right-left)
- Efficient insertion, deletion, and retrieval

**Time Complexity**:
- Insert: O(log n)
- Remove Highest Priority: O(log n)
- Search: O(log n)
- Balance: O(1) per rotation

**Balancing Example**:
```java
private AVLNode balance(AVLNode node) {
    int balanceFactor = getBalanceFactor(node);
    
    // Left-heavy case
    if (balanceFactor > 1) {
        if (getBalanceFactor(node.getLeft()) < 0) {
            node.setLeft(rotateLeft(node.getLeft()));  // LR case
        }
        return rotateRight(node);  // LL case
    }
    
    // Right-heavy case
    if (balanceFactor < -1) {
        if (getBalanceFactor(node.getRight()) > 0) {
            node.setRight(rotateRight(node.getRight()));  // RL case
        }
        return rotateLeft(node);  // RR case
    }
    
    return node;
}
```

### 3. Hash Table

**Purpose**: Provides fast O(1) average-case lookup for emergency requests by unique ID.

**Implementation Highlights**:
- Custom hash function for string keys
- Chaining for collision resolution
- Dynamic rehashing when load factor exceeds 0.75
- Efficient insert, search, and delete operations

**Time Complexity**:
- Insert: O(1) average, O(n) worst case
- Search: O(1) average, O(n) worst case  
- Delete: O(1) average, O(n) worst case
- Rehash: O(n)

**Hash Function**:
```java
private int hash(String requestId) {
    int hash = 0;
    for (int i = 0; i < requestId.length(); i++) {
        hash = (hash * 31 + requestId.charAt(i)) % capacity;
    }
    return Math.abs(hash);
}
```

---

## System Components

### Request Manager

**Responsibility**: Coordinates between Hash Table and AVL Tree for request management.

**Key Methods**:
- `submitRequest()` - Generates ID, stores in hash table, inserts into AVL tree
- `getHighestPriorityRequest()` - Retrieves without removing
- `processNextRequest()` - Removes and returns highest priority

### Dispatch Manager

**Responsibility**: Core coordinator for the entire dispatch process.

**Workflow**:
1. Get highest priority request from AVL tree
2. Determine appropriate vehicle type
3. Find nearest available vehicle
4. Calculate optimal route using Dijkstra's algorithm
5. Assign vehicle and update statuses
6. Log dispatch decision

### Vehicle Manager

**Responsibility**: Manages emergency vehicle fleet.

**Features**:
- Vehicle initialization (ambulances, fire trucks, police cars)
- Nearest vehicle finding based on graph distance
- Vehicle type matching to emergency type
- Status tracking (available, dispatched, busy)

### Route Calculator

**Responsibility**: Computes optimal routes using graph algorithms.

**Key Methods**:
- `calculateRoute()` - Finds shortest path
- `getRouteDistance()` - Calculates total distance
- `estimateArrivalTime()` - Computes ETA based on average speed

### Log Manager

**Responsibility**: Records all dispatch decisions for auditing.

**Features**:
- Chronological logging
- Statistical analysis
- File export capabilities
- Request and vehicle filtering

---

## GUI Design

### Design Philosophy

The GUI follows modern design principles:
- **Clean and Minimal**: Reducing visual clutter
- **Color-Coded**: Different colors for priorities and actions
- **Responsive**: Real-time updates
- **Professional**: Polished appearance with custom styling

### Components

#### 1. Dashboard Panel
- Real-time statistics (total requests, pending, available vehicles)
- Active requests table
- System metrics display

#### 2. Request Submission Panel
- Form-based interface for citizens
- Emergency type, priority, and location selection
- Description textarea
- Immediate confirmation

#### 3. Dispatch Control Center
- Priority queue visualization
- One-click highest-priority dispatch
- Detailed dispatch results with route information

#### 4. Logs Panel
- Complete dispatch history
- Detailed log viewing
- Export to file functionality
- Statistical summaries

### Color Scheme

```java
PRIMARY_COLOR: #2563EB (Blue)
SECONDARY_COLOR: #10B981 (Green)
DANGER_COLOR: #EF4444 (Red)
WARNING_COLOR: #F59E0B (Amber)

PRIORITY_CRITICAL: Red
PRIORITY_HIGH: Orange
PRIORITY_MEDIUM: Yellow
PRIORITY_LOW: Green
```

---

## Algorithms

### Dijkstra's Algorithm

**Purpose**: Find the shortest path in the weighted graph representing the city network.

**Steps**:
1. Initialize distances to all nodes as infinity except start (0)
2. Create a priority queue with (node, distance) pairs
3. While queue is not empty:
   - Extract node with minimum distance
   - For each unblocked neighbor:
     - Calculate new distance through current node
     - If new distance < existing distance:
       - Update distance and previous node
       - Add to priority queue
4. Reconstruct path by backtracking through previous nodes

**Pseudocode**:
```
function dijkstra(graph, start, end):
    distances[all nodes] = ∞
    distances[start] = 0
    pq = priority queue with (start, 0)
    previous = empty map
    
    while pq is not empty:
        current = pq.extractMin()
        if current == end:
            break
            
        for each edge from current:
            if edge is not blocked:
                newDist = distances[current] + edge.weight
                if newDist < distances[edge.destination]:
                    distances[edge.destination] = newDist
                    previous[edge.destination] = current
                    pq.insert(edge.destination, newDist)
    
    return reconstructPath(previous, start, end)
```

**Visualization in SERRAS**:
- Routes are displayed as node sequences
- Distance and ETA are calculated
- Blocked roads are automatically avoided

---

## Testing and Verification

### Test Scenarios

#### 1. Multiple Priority Levels
- Submit requests with different priorities
- Verify Critical is dispatched before High, High before Medium, etc.
- **Expected**: AVL tree maintains correct ordering

#### 2. Vehicle Availability
- Dispatch all vehicles
- Submit new request
- **Expected**: System displays "No vehicles available"

#### 3. Route Calculation
- Block a road between nodes
- Request dispatch through that route
- **Expected**: System finds alternative route

#### 4. Hash Table Collision Handling
- Submit many requests to force collisions
- Retrieve specific request by ID
- **Expected**: Fast O(1) lookup despite collisions

#### 5. AVL Tree Balancing
- Insert requests in sequential priority order
- **Expected**: Tree remains balanced (height difference ≤ 1)

### Sample Output

```
✓ DISPATCH SUCCESSFUL

Request: ER-0001
Type: Medical
Priority: Critical
Location: Clifton

Dispatched: AMB-01 (Ambulance)
Route: Saddar → Clifton
Distance: 5.20 km
Estimated Time: 8 minutes
```

---

## Conclusion

### Achievements

✅ Implemented three custom data structures from scratch  
✅ Created a fully functional emergency response system  
✅ Designed a modern, user-friendly GUI  
✅ Integrated complex algorithms (Dijkstra's, AVL balancing)  
✅ Demonstrated practical application of DSA concepts  

### Key Learnings

1. **Data Structure Selection**: Choosing the right data structure (AVL tree for priority, hash table for lookup) dramatically improves performance

2. **Algorithm Optimization**: Dijkstra's algorithm provides optimal routes efficiently even in complex road networks

3. **System Integration**: Coordinating multiple components requires careful interface design

4. **User Experience**: A well-designed GUI makes complex systems accessible

### Future Enhancements

- 🔄 Real-time traffic updates
- 📱 Mobile application integration
- 🗺️ Interactive map visualization
- 📊 Advanced analytics dashboard
- 🤖 Machine learning for demand prediction
- 🌐 Multi-city support

###  Technical Specifications

**Total Lines of Code**: ~2500+  
**Number of Classes**: 20+  
**Data Structures**: 3 custom implementations  
**Algorithms**: Dijkstra's, AVL balancing, hashing  
**GUI Panels**: 4 main interfaces  

---

## Appendix

### Project Statistics

| Metric | Value |
|--------|-------|
| Total Java Files | 20+ |
| Packages | 5 |
| Custom Data Structures | 3 |
| System Components | 6 |
| GUI Components | 6 |
| Emergency Types | 5 |
| Priority Levels | 4 |
| Predefined Locations | 12 |
| Vehicles | 13 |

### System Requirements

- **Minimum JDK**: 8
- **Recommended JDK**: 11 or higher
- **Memory**: 512 MB RAM
- **Display**: 1400x900 minimum resolution

### Compilation and Execution

**Compile**:
```bash
javac -d bin src/Main.java src/datastructures/*.java src/models/*.java src/utils/*.java src/system/*.java src/gui/*.java
```

**Run**:
```bash
java -cp bin Main
```

---

**Project Author**: BS(SE) Student  
**Course**: Data Structures and Algorithms  
**Institution**: Iqra University  
**Date**: December 2025  

---
