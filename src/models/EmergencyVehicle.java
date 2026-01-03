package models;

import utils.Constants;


public class EmergencyVehicle {
    private String vehicleId;
    private String vehicleType;
    private String currentLocation;
    private String status;
    private String assignedRequestId;

    public EmergencyVehicle(String vehicleId, String vehicleType, String currentLocation) {
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.currentLocation = currentLocation;
        this.status = Constants.VEHICLE_AVAILABLE;
        this.assignedRequestId = null;
    }

    // Getters and Setters
    public String getVehicleId() {
        return vehicleId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String location) {
        this.currentLocation = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAssignedRequestId() {
        return assignedRequestId;
    }

    public void setAssignedRequestId(String requestId) {
        this.assignedRequestId = requestId;
    }

    public boolean isAvailable() {
        return status.equals(Constants.VEHICLE_AVAILABLE);
    }

    public void dispatch(String requestId, String destination) {
        this.assignedRequestId = requestId;
        this.status = Constants.VEHICLE_DISPATCHED;
    }

    public void complete() {
        this.assignedRequestId = null;
        this.status = Constants.VEHICLE_AVAILABLE;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %s at %s",
                vehicleId, vehicleType, status, currentLocation);
    }

    public String toDetailedString() {
        return String.format(
                "Vehicle ID: %s\n" +
                        "Type: %s\n" +
                        "Location: %s\n" +
                        "Status: %s\n" +
                        "Assigned Request: %s",
                vehicleId, vehicleType, currentLocation, status,
                (assignedRequestId != null ? assignedRequestId : "None"));
    }
}
