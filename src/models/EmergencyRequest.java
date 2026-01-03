package models;

import utils.Constants;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class EmergencyRequest {
    private String requestId;
    private String emergencyType;
    private int priorityValue;
    private String location;
    private LocalDateTime timestamp;
    private String status;
    private String assignedVehicleId;
    private String description;

    public EmergencyRequest(String requestId, String emergencyType, int priorityValue, String location) {
        this.requestId = requestId;
        this.emergencyType = emergencyType;
        this.priorityValue = priorityValue;
        this.location = location;
        this.timestamp = LocalDateTime.now();
        this.status = Constants.STATUS_PENDING;
        this.assignedVehicleId = null;
        this.description = "";
    }

    public EmergencyRequest(String requestId, String emergencyType, int priorityValue, String location,
            String description) {
        this(requestId, emergencyType, priorityValue, location);
        this.description = description;
    }

    // Getters and Setters
    public String getRequestId() {
        return requestId;
    }

    public String getEmergencyType() {
        return emergencyType;
    }

    public int getPriorityValue() {
        return priorityValue;
    }

    public String getPriorityLabel() {
        return Constants.getPriorityLabel(priorityValue);
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getFormattedTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return timestamp.format(formatter);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAssignedVehicleId() {
        return assignedVehicleId;
    }

    public void setAssignedVehicleId(String vehicleId) {
        this.assignedVehicleId = vehicleId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s) at %s - Status: %s",
                requestId, emergencyType, getPriorityLabel(), location, getFormattedTimestamp(), status);
    }

    public String toDetailedString() {
        return String.format(
                "Request ID: %s\n" +
                        "Type: %s\n" +
                        "Priority: %s\n" +
                        "Location: %s\n" +
                        "Time: %s\n" +
                        "Status: %s\n" +
                        "Assigned Vehicle: %s\n" +
                        "Description: %s",
                requestId, emergencyType, getPriorityLabel(), location,
                getFormattedTimestamp(), status,
                (assignedVehicleId != null ? assignedVehicleId : "None"),
                (description.isEmpty() ? "N/A" : description));
    }
}
