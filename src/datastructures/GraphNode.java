package datastructures;

import java.util.*;


public class GraphNode {
    private String id;
    private String name;
    private List<Edge> edges;

    public GraphNode(String id, String name) {
        this.id = id;
        this.name = name;
        this.edges = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public void addEdge(Edge edge) {
        edges.add(edge);
    }

    public void removeEdge(GraphNode destination) {
        edges.removeIf(edge -> edge.getDestination().equals(destination));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        GraphNode other = (GraphNode) obj;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return name + " (" + id + ")";
    }
}
