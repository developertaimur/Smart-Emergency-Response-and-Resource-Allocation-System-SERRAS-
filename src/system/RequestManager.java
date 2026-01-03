package system;

import datastructures.HashTable;
import datastructures.AVLTree;
import models.EmergencyRequest;
import java.util.List;

/**
 * Request Manager for handling emergency request storage and retrieval
 */
public class RequestManager {
    private HashTable requestHashTable;
    private AVLTree priorityQueue;
    private int requestCounter;

    public RequestManager() {
        this.requestHashTable = new HashTable();
        this.priorityQueue = new AVLTree();
        this.requestCounter = 1;
    }

    /**
     * Generate a unique request ID
     */
    private String generateRequestId() {
        return String.format("ER-%04d", requestCounter++);
    }

    /**
     * Submit a new emergency request
     */
    public EmergencyRequest submitRequest(String emergencyType, int priorityValue, String location,
            String description) {
        String requestId = generateRequestId();
        EmergencyRequest request = new EmergencyRequest(requestId, emergencyType, priorityValue, location, description);

        // Store in hash table for fast lookup
        requestHashTable.insert(requestId, request);

        // Add to AVL tree for priority-based processing
        priorityQueue.insert(request);

        return request;
    }

    /**
     * Get the highest priority pending request
     */
    public EmergencyRequest getHighestPriorityRequest() {
        return priorityQueue.peekHighestPriority();
    }

    /**
     * Remove and return the highest priority request
     */
    public EmergencyRequest processNextRequest() {
        EmergencyRequest request = priorityQueue.removeHighestPriority();
        if (request != null) {
            // Update in hash table
            EmergencyRequest stored = requestHashTable.search(request.getRequestId());
            if (stored != null) {
                stored.setStatus(request.getStatus());
            }
        }
        return request;
    }

    /**
     * Get a request by ID
     */
    public EmergencyRequest getRequest(String requestId) {
        return requestHashTable.search(requestId);
    }

    /**
     * Update request status
     */
    public void updateRequestStatus(String requestId, String newStatus) {
        EmergencyRequest request = requestHashTable.search(requestId);
        if (request != null) {
            request.setStatus(newStatus);
        }
    }

    /**
     * Assign a vehicle to a request
     */
    public void assignVehicleToRequest(String requestId, String vehicleId) {
        EmergencyRequest request = requestHashTable.search(requestId);
        if (request != null) {
            request.setAssignedVehicleId(vehicleId);
        }
    }

    /**
     * Get all requests in priority order
     */
    public List<EmergencyRequest> getAllRequestsInPriorityOrder() {
        return priorityQueue.getAllRequestsInOrder();
    }

    /**
     * Get all requests
     */
    public List<EmergencyRequest> getAllRequests() {
        return requestHashTable.getAllRequests();
    }

    /**
     * Get number of pending requests
     */
    public int getPendingRequestsCount() {
        return priorityQueue.getSize();
    }

    /**
     * Get hash table statistics
     */
    public String getHashTableStats() {
        return requestHashTable.getStatistics();
    }
}
