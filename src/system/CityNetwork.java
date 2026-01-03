package system;

import datastructures.Graph;
import java.util.*;

/**
 * City Network initialization and management
 */
public class CityNetwork {
    private Graph graph;
    private Map<String, String> sectorToNodeMap; // Maps sector names to node IDs

    public CityNetwork() {
        this.graph = new Graph();
        this.sectorToNodeMap = new HashMap<>();
        initializeCityMap();
    }

    /**
     * Initialize the city map with intersections and roads
     */
    private void initializeCityMap() {
        // Add intersections (nodes)
        graph.addNode("N1", "Saddar");
        graph.addNode("N2", "Clifton");
        graph.addNode("N3", "Gulshan");
        graph.addNode("N4", "DHA");
        graph.addNode("N5", "Malir");
        graph.addNode("N6", "Korangi");
        graph.addNode("N7", "Nazimabad");
        graph.addNode("N8", "North Karachi");
        graph.addNode("N9", "Liaquatabad");
        graph.addNode("N10", "Tariq Road");
        graph.addNode("N11", "Bahria Town");
        graph.addNode("N12", "Landhi");

        // Map sectors to nodes
        sectorToNodeMap.put("Saddar", "N1");
        sectorToNodeMap.put("Clifton", "N2");
        sectorToNodeMap.put("Gulshan", "N3");
        sectorToNodeMap.put("DHA", "N4");
        sectorToNodeMap.put("Malir", "N5");
        sectorToNodeMap.put("Korangi", "N6");
        sectorToNodeMap.put("Nazimabad", "N7");
        sectorToNodeMap.put("North Karachi", "N8");
        sectorToNodeMap.put("Liaquatabad", "N9");
        sectorToNodeMap.put("Tariq Road", "N10");
        sectorToNodeMap.put("Bahria Town", "N11");
        sectorToNodeMap.put("Landhi", "N12");

        // Add roads (edges) with distances in km
        graph.addEdge("N1", "N2", 5.2);
        graph.addEdge("N1", "N10", 3.5);
        graph.addEdge("N2", "N4", 6.8);
        graph.addEdge("N3", "N7", 4.1);
        graph.addEdge("N3", "N10", 5.0);
        graph.addEdge("N4", "N2", 6.8);
        graph.addEdge("N4", "N11", 12.5);
        graph.addEdge("N5", "N6", 7.3);
        graph.addEdge("N5", "N12", 8.9);
        graph.addEdge("N6", "N12", 5.5);
        graph.addEdge("N7", "N8", 6.2);
        graph.addEdge("N7", "N9", 3.8);
        graph.addEdge("N8", "N9", 4.5);
        graph.addEdge("N9", "N10", 4.2);
        graph.addEdge("N10", "N3", 5.0);
        graph.addEdge("N1", "N9", 7.5);
        graph.addEdge("N3", "N6", 9.2);
        graph.addEdge("N11", "N5", 15.3);
    }

    public Graph getGraph() {
        return graph;
    }

    public String getNodeIdForSector(String sector) {
        return sectorToNodeMap.get(sector);
    }

    public List<String> getAllSectors() {
        return new ArrayList<>(sectorToNodeMap.keySet());
    }

    public void blockRoad(String sector1, String sector2) {
        String node1 = sectorToNodeMap.get(sector1);
        String node2 = sectorToNodeMap.get(sector2);
        if (node1 != null && node2 != null) {
            graph.blockRoad(node1, node2);
        }
    }

    public void unblockRoad(String sector1, String sector2) {
        String node1 = sectorToNodeMap.get(sector1);
        String node2 = sectorToNodeMap.get(sector2);
        if (node1 != null && node2 != null) {
            graph.unblockRoad(node1, node2);
        }
    }
}
