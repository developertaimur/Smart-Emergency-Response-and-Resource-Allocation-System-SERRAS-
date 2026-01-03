package system;

import models.EmergencyRequest;
import models.EmergencyVehicle;
import models.DispatchLog;
import utils.Constants;
import java.util.List;

/**
 * Dispatch Manager - Core component for emergency response coordination
 */
public class DispatchManager {
    private RequestManager requestManager;
    private VehicleManager vehicleManager;
    private RouteCalculator routeCalculator;
    private LogManager logManager;
    private CityNetwork cityNetwork;

    public DispatchManager(RequestManager requestManager, VehicleManager vehicleManager,
            RouteCalculator routeCalculator, LogManager logManager, CityNetwork cityNetwork) {
        this.requestManager = requestManager;
        this.vehicleManager = vehicleManager;
        this.routeCalculator = routeCalculator;
        this.logManager = logManager;
        this.cityNetwork = cityNetwork;
    }

    /**
     * Process the highest priority emergency request
     */
    public String processHighestPriorityRequest() {
        // Get the highest priority request
        EmergencyRequest request = requestManager.getHighestPriorityRequest();

        if (request == null) {
            return "No pending requests to process.";
        }

        // Find suitable vehicle type
        String vehicleType = vehicleManager.getSuitableVehicleType(request.getEmergencyType());

        // Get destination node ID
        String destinationNodeId = cityNetwork.getNodeIdForSector(request.getLocation());
        if (destinationNodeId == null) {
            return "Error: Invalid location - " + request.getLocation();
        }

        // Find nearest available vehicle
        EmergencyVehicle vehicle = vehicleManager.findNearestAvailableVehicle(
                vehicleType, destinationNodeId, cityNetwork.getGraph());

        // If no specific type available, try any vehicle
        if (vehicle == null) {
            vehicle = vehicleManager.findAnyAvailableVehicle(destinationNodeId, cityNetwork.getGraph());
        }

        if (vehicle == null) {
            return "Error: No available vehicles to dispatch.";
        }

        // Calculate route
        List<String> route = routeCalculator.calculateRoute(vehicle.getCurrentLocation(), destinationNodeId);

        if (route.isEmpty()) {
            return "Error: No route available from " + vehicle.getCurrentLocation() + " to " + destinationNodeId;
        }

        double distance = routeCalculator.getRouteDistance(route);
        int estimatedTime = routeCalculator.estimateArrivalTime(route);

        // Update request
        request.setStatus(Constants.STATUS_DISPATCHED);
        request.setAssignedVehicleId(vehicle.getVehicleId());
        requestManager.assignVehicleToRequest(request.getRequestId(), vehicle.getVehicleId());
        requestManager.updateRequestStatus(request.getRequestId(), Constants.STATUS_DISPATCHED);

        // Update vehicle
        vehicle.dispatch(request.getRequestId(), destinationNodeId);

        // Remove from priority queue
        requestManager.processNextRequest();

        // Log the dispatch
        DispatchLog log = logManager.addLog(
                request.getRequestId(),
                request.getEmergencyType(),
                request.getPriorityLabel(),
                vehicle.getVehicleId(),
                vehicle.getVehicleType(),
                route,
                distance,
                estimatedTime,
                "Dispatched successfully");

        // Build result message
        StringBuilder result = new StringBuilder();
        result.append("✓ DISPATCH SUCCESSFUL\n\n");
        result.append("Request: ").append(request.getRequestId()).append("\n");
        result.append("Type: ").append(request.getEmergencyType()).append("\n");
        result.append("Priority: ").append(request.getPriorityLabel()).append("\n");
        result.append("Location: ").append(request.getLocation()).append("\n\n");
        result.append("Dispatched: ").append(vehicle.getVehicleId()).append(" (").append(vehicle.getVehicleType())
                .append(")\n");
        result.append("Route: ").append(routeCalculator.getRouteDescription(route)).append("\n");
        result.append("Distance: ").append(String.format("%.2f km", distance)).append("\n");
        result.append("Estimated Time: ").append(estimatedTime).append(" minutes");

        return result.toString();
    }

    /**
     * Manually dispatch a specific request
     */
    public String dispatchRequest(String requestId) {
        EmergencyRequest request = requestManager.getRequest(requestId);

        if (request == null) {
            return "Error: Request not found - " + requestId;
        }

        if (!request.getStatus().equals(Constants.STATUS_PENDING)) {
            return "Error: Request is not pending (current status: " + request.getStatus() + ")";
        }

        // Similar logic to processHighestPriorityRequest
        String vehicleType = vehicleManager.getSuitableVehicleType(request.getEmergencyType());
        String destinationNodeId = cityNetwork.getNodeIdForSector(request.getLocation());

        if (destinationNodeId == null) {
            return "Error: Invalid location - " + request.getLocation();
        }

        EmergencyVehicle vehicle = vehicleManager.findNearestAvailableVehicle(
                vehicleType, destinationNodeId, cityNetwork.getGraph());

        if (vehicle == null) {
            vehicle = vehicleManager.findAnyAvailableVehicle(destinationNodeId, cityNetwork.getGraph());
        }

        if (vehicle == null) {
            return "Error: No available vehicles to dispatch.";
        }

        List<String> route = routeCalculator.calculateRoute(vehicle.getCurrentLocation(), destinationNodeId);

        if (route.isEmpty()) {
            return "Error: No route available.";
        }

        double distance = routeCalculator.getRouteDistance(route);
        int estimatedTime = routeCalculator.estimateArrivalTime(route);

        request.setStatus(Constants.STATUS_DISPATCHED);
        request.setAssignedVehicleId(vehicle.getVehicleId());
        vehicle.dispatch(request.getRequestId(), destinationNodeId);

        logManager.addLog(
                request.getRequestId(),
                request.getEmergencyType(),
                request.getPriorityLabel(),
                vehicle.getVehicleId(),
                vehicle.getVehicleType(),
                route,
                distance,
                estimatedTime,
                "Manual dispatch");

        return "Successfully dispatched " + vehicle.getVehicleId() + " for request " + requestId;
    }

    /**
     * Complete a request (vehicle arrived and handled emergency)
     */
    public void completeRequest(String requestId) {
        EmergencyRequest request = requestManager.getRequest(requestId);
        if (request != null) {
            request.setStatus(Constants.STATUS_COMPLETED);

            String vehicleId = request.getAssignedVehicleId();
            if (vehicleId != null) {
                EmergencyVehicle vehicle = vehicleManager.getVehicle(vehicleId);
                if (vehicle != null) {
                    vehicle.complete();
                }
            }
        }
    }
}
