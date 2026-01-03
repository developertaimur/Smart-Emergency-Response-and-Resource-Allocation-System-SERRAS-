package datastructures;

import java.util.*;


public class Graph {
    private Map<String, GraphNode> nodes;

    public Graph() {
        this.nodes = new HashMap<>();
    }

    
    public void addNode(String id, String name) {
        nodes.putIfAbsent(id, new GraphNode(id, name));
    }

    
    public GraphNode getNode(String id) {
        return nodes.get(id);
    }

    
    public void addEdge(String fromId, String toId, double weight) {
        GraphNode from = nodes.get(fromId);
        GraphNode to = nodes.get(toId);

        if (from != null && to != null) {
            from.addEdge(new Edge(to, weight));
            to.addEdge(new Edge(from, weight)); // Bidirectional
        }
    }

    public void updateEdgeWeight(String fromId, String toId, double newWeight) {
        GraphNode from = nodes.get(fromId);
        if (from != null) {
            for (Edge edge : from.getEdges()) {
                if (edge.getDestination().getId().equals(toId)) {
                    edge.setWeight(newWeight);
                    break;
                }
            }
        }
    }

    
    public void blockRoad(String fromId, String toId) {
        setRoadStatus(fromId, toId, true);
        setRoadStatus(toId, fromId, true); // Bidirectional
    }

    
    public void unblockRoad(String fromId, String toId) {
        setRoadStatus(fromId, toId, false);
        setRoadStatus(toId, fromId, false); // Bidirectional
    }

    private void setRoadStatus(String fromId, String toId, boolean blocked) {
        GraphNode from = nodes.get(fromId);
        if (from != null) {
            for (Edge edge : from.getEdges()) {
                if (edge.getDestination().getId().equals(toId)) {
                    edge.setBlocked(blocked);
                    break;
                }
            }
        }
    }

    
    public List<String> findShortestPath(String startId, String endId) {
        GraphNode start = nodes.get(startId);
        GraphNode end = nodes.get(endId);

        if (start == null || end == null) {
            return new ArrayList<>();
        }

        
        Map<GraphNode, Double> distances = new HashMap<>();
        Map<GraphNode, GraphNode> previous = new HashMap<>();
        PriorityQueue<NodeDistance> pq = new PriorityQueue<>(Comparator.comparingDouble(nd -> nd.distance));
        Set<GraphNode> visited = new HashSet<>();

    
        for (GraphNode node : nodes.values()) {
            distances.put(node, Double.MAX_VALUE);
        }
        distances.put(start, 0.0);
        pq.offer(new NodeDistance(start, 0.0));

        while (!pq.isEmpty()) {
            NodeDistance current = pq.poll();
            GraphNode currentNode = current.node;

            if (visited.contains(currentNode)) {
                continue;
            }
            visited.add(currentNode);

            if (currentNode.equals(end)) {
                break;
            }

            
            for (Edge edge : currentNode.getEdges()) {
                if (edge.isBlocked()) {
                    continue; 
                }

                GraphNode neighbor = edge.getDestination();
                double newDistance = distances.get(currentNode) + edge.getWeight();

                if (newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    previous.put(neighbor, currentNode);
                    pq.offer(new NodeDistance(neighbor, newDistance));
                }
            }
        }

        
        List<String> path = new ArrayList<>();
        GraphNode current = end;

        if (previous.get(current) == null && !current.equals(start)) {
            return path; 
        }

        while (current != null) {
            path.add(0, current.getId());
            current = previous.get(current);
        }

        return path;
    }

    
    public double calculatePathDistance(List<String> path) {
        double totalDistance = 0.0;

        for (int i = 0; i < path.size() - 1; i++) {
            GraphNode from = nodes.get(path.get(i));
            String toId = path.get(i + 1);

            for (Edge edge : from.getEdges()) {
                if (edge.getDestination().getId().equals(toId)) {
                    totalDistance += edge.getWeight();
                    break;
                }
            }
        }

        return totalDistance;
    }

    
    public Collection<GraphNode> getAllNodes() {
        return nodes.values();
    }

    
    private static class NodeDistance {
        GraphNode node;
        double distance;

        NodeDistance(GraphNode node, double distance) {
            this.node = node;
            this.distance = distance;
        }
    }
}
