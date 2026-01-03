package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Dispatch Log model for recording all dispatch decisions and actions
 */
public class DispatchLog {
    private String logId;
    private LocalDateTime timestamp;
    private String requestId;
    private String emergencyType;
    private String priority;
    private String vehicleId;
    private String vehicleType;
    private List<String> route;
    private double estimatedDistance;
    private int estimatedTime; // in minutes
    private String action;
    private String notes;

    public DispatchLog(String logId, String requestId, String emergencyType, String priority,
            String vehicleId, String vehicleType, List<String> route,
            double estimatedDistance, int estimatedTime, String action) {
        this.logId = logId;
        this.timestamp = LocalDateTime.now();
        this.requestId = requestId;
        this.emergencyType = emergencyType;
        this.priority = priority;
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.route = route;
        this.estimatedDistance = estimatedDistance;
        this.estimatedTime = estimatedTime;
        this.action = action;
        this.notes = "";
    }

    // Getters and Setters
    public String getLogId() {
        return logId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getFormattedTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return timestamp.format(formatter);
    }

    public String getRequestId() {
        return requestId;
    }

    public String getEmergencyType() {
        return emergencyType;
    }

    public String getPriority() {
        return priority;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public List<String> getRoute() {
        return route;
    }

    public String getRouteString() {
        if (route == null || route.isEmpty()) {
            return "N/A";
        }
        return String.join(" → ", route);
    }

    public double getEstimatedDistance() {
        return estimatedDistance;
    }

    public int getEstimatedTime() {
        return estimatedTime;
    }

    public String getAction() {
        return action;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - Dispatched %s (%s) to %s (%s priority)",
                getFormattedTimestamp(), logId, vehicleId, vehicleType, requestId, priority);
    }

    public String toDetailedString() {
        return String.format(
                "Log ID: %s\n" +
                        "Timestamp: %s\n" +
                        "Request ID: %s\n" +
                        "Emergency Type: %s\n" +
                        "Priority: %s\n" +
                        "Vehicle: %s (%s)\n" +
                        "Route: %s\n" +
                        "Distance: %.2f km\n" +
                        "Estimated Time: %d minutes\n" +
                        "Action: %s\n" +
                        "Notes: %s",
                logId, getFormattedTimestamp(), requestId, emergencyType, priority,
                vehicleId, vehicleType, getRouteString(), estimatedDistance,
                estimatedTime, action, (notes.isEmpty() ? "N/A" : notes));
    }
}
