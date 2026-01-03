package system;

import datastructures.Graph;
import java.util.List;

/**
 * Route Calculator using Dijkstra's algorithm for finding optimal paths
 */
public class RouteCalculator {
    private Graph graph;
    private static final double AVERAGE_SPEED_KMH = 40.0; // Average speed in km/h

    public RouteCalculator(Graph graph) {
        this.graph = graph;
    }

    /**
     * Calculate the shortest route between two locations
     */
    public List<String> calculateRoute(String startNodeId, String endNodeId) {
        return graph.findShortestPath(startNodeId, endNodeId);
    }

    /**
     * Get the distance of a calculated route
     */
    public double getRouteDistance(List<String> route) {
        if (route == null || route.isEmpty()) {
            return 0.0;
        }
        return graph.calculatePathDistance(route);
    }

    /**
     * Estimate time to travel the route (in minutes)
     */
    public int estimateArrivalTime(List<String> route) {
        double distance = getRouteDistance(route);
        double timeInHours = distance / AVERAGE_SPEED_KMH;
        return (int) Math.ceil(timeInHours * 60); // Convert to minutes
    }

    /**
     * Get route as readable string with location names
     */
    public String getRouteDescription(List<String> route) {
        if (route == null || route.isEmpty()) {
            return "No route available";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < route.size(); i++) {
            String nodeId = route.get(i);
            sb.append(graph.getNode(nodeId).getName());
            if (i < route.size() - 1) {
                sb.append(" → ");
            }
        }
        return sb.toString();
    }
}
