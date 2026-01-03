package datastructures;

import java.util.*;


public class Edge {
    private GraphNode destination;
    private double weight;  // Distance or time
    private boolean isBlocked;
    
    public Edge(GraphNode destination, double weight) {
        this.destination = destination;
        this.weight = weight;
        this.isBlocked = false;
    }
    
    public GraphNode getDestination() {
        return destination;
    }
    
    public double getWeight() {
        return weight;
    }
    
    public void setWeight(double weight) {
        this.weight = weight;
    }
    
    public boolean isBlocked() {
        return isBlocked;
    }
    
    public void setBlocked(boolean blocked) {
        this.isBlocked = blocked;
    }
    
    @Override
    public String toString() {
        return "→ " + destination.getName() + " (" + weight + "km)" + (isBlocked ? " [BLOCKED]" : "");
    }
}
