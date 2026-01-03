# SERRAS - Smart Emergency Response and Resource Allocation System

## Overview

A comprehensive Java-based emergency response management system for handling multiple incidents with varying priorities in a large metropolitan city.

## Features

- **Custom Data Structures:**
  - Weighted Graph with Dijkstra's algorithm for route optimization
  - AVL Tree for priority-based request queue
  - Hash Table for fast request lookup

- **Emergency Management:**
  - Request submission and prioritization
  - Automatic vehicle dispatch
  - Dynamic route calculation
  - Comprehensive logging

- **Modern GUI:**
  - Dashboard for system monitoring
  - Request submission interface
  - Dispatch control center
  - Log viewer with export functionality

## System Requirements

- Java Development Kit (JDK) 8 or higher
- No external dependencies required (uses Java Swing)

## How to Compile

```bash
cd c:\Users\abc\Downloads\SERRAS
javac -d bin src\Main.java src\datastructures\*.java src\models\*.java src\system\*.java src\utils\*.java src\gui\*.java
```

## How to Run

```bash
cd c:\Users\abc\Downloads\SERRAS
java -cp bin Main
```

## Project Structure

```
SERRAS/
├── src/
│   ├── Main.java                    # Entry point
│   ├── datastructures/             # Custom data structures
│   │   ├── Graph.java
│   │   ├── GraphNode.java
│   │   ├── Edge.java
│   │   ├── AVLTree.java
│   │   ├── AVLNode.java
│   │   └── HashTable.java
│   ├── models/                      # Data models
│   │   ├── EmergencyRequest.java
│   │   ├── EmergencyVehicle.java
│   │   └── DispatchLog.java
│   ├── system/                      # Core system logic
│   │   ├── CityNetwork.java
│   │   ├── RequestManager.java
│   │   ├── DispatchManager.java
│   │   ├── VehicleManager.java
│   │   ├── RouteCalculator.java
│   │   └── LogManager.java
│   ├── gui/                         # User interface
│   │   ├── MainFrame.java
│   │   ├── StyleHelper.java
│   │   ├── DashboardPanel.java
│   │   ├── RequestPanel.java
│   │   ├── DispatchPanel.java
│   │   └── LogPanel.java
│   └── utils/                       # Utilities
│       └── Constants.java
└── docs/                            # Documentation

## Usage Guide

1. **Submit Emergency Request:**
   - Go to "Submit Request" tab
   - Select emergency type, priority, and location
   - Add description and submit

2. **Dispatch Vehicles:**
   - Go to "Dispatch Center" tab
   - Click "Dispatch Highest Priority" to process next emergency
   - View dispatch results and routes

3. **Monitor System:**
   - Dashboard shows real-time statistics
   - View all active requests and vehicles
   - Track system performance

4. **View Logs:**
   - Logs tab shows complete dispatch history
   - Export logs to file for reporting
   - View detailed statistics

## Key Algorithms

- **Dijkstra's Algorithm**: Used for finding shortest paths in the city road network
- **AVL Tree Balancing**: Maintains O(log n) operations for priority queue
- **Hash Table with Chaining**: Provides O(1) average lookup time

## City Network

Pre-configured with Karachi sectors:
- Saddar, Clifton, Gulshan, DHA
- Malir, Korangi, Nazimabad
- North Karachi, Liaquatabad, Tariq Road
- Bahria Town, Landhi

## Author

Created for BS(SE) - Data Structures and Algorithms Course Project

## License

Educational Use Only
