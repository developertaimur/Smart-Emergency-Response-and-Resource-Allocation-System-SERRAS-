package system;

import models.EmergencyVehicle;
import utils.Constants;
import datastructures.Graph;
import java.util.*;

/**
 * Vehicle Manager for handling emergency vehicle fleet
 */
public class VehicleManager {
    private Map<String, EmergencyVehicle> vehicles;

    public VehicleManager() {
        this.vehicles = new HashMap<>();
        initializeVehicles();
    }

    /**
     * Initialize the emergency vehicle fleet
     */
    private void initializeVehicles() {
        // Ambulances
        vehicles.put("AMB-01", new EmergencyVehicle("AMB-01", Constants.VEHICLE_AMBULANCE, "N1"));
        vehicles.put("AMB-02", new EmergencyVehicle("AMB-02", Constants.VEHICLE_AMBULANCE, "N3"));
        vehicles.put("AMB-03", new EmergencyVehicle("AMB-03", Constants.VEHICLE_AMBULANCE, "N7"));
        vehicles.put("AMB-04", new EmergencyVehicle("AMB-04", Constants.VEHICLE_AMBULANCE, "N4"));

        // Fire Trucks
        vehicles.put("FIRE-01", new EmergencyVehicle("FIRE-01", Constants.VEHICLE_FIRE_TRUCK, "N2"));
        vehicles.put("FIRE-02", new EmergencyVehicle("FIRE-02", Constants.VEHICLE_FIRE_TRUCK, "N6"));
        vehicles.put("FIRE-03", new EmergencyVehicle("FIRE-03", Constants.VEHICLE_FIRE_TRUCK, "N8"));

        // Police Cars
        vehicles.put("POL-01", new EmergencyVehicle("POL-01", Constants.VEHICLE_POLICE_CAR, "N1"));
        vehicles.put("POL-02", new EmergencyVehicle("POL-02", Constants.VEHICLE_POLICE_CAR, "N5"));
        vehicles.put("POL-03", new EmergencyVehicle("POL-03", Constants.VEHICLE_POLICE_CAR, "N9"));
        vehicles.put("POL-04", new EmergencyVehicle("POL-04", Constants.VEHICLE_POLICE_CAR, "N10"));

        // Rescue Units
        vehicles.put("RES-01", new EmergencyVehicle("RES-01", Constants.VEHICLE_RESCUE, "N3"));
        vehicles.put("RES-02", new EmergencyVehicle("RES-02", Constants.VEHICLE_RESCUE, "N11"));
    }

    /**
     * Get a vehicle by ID
     */
    public EmergencyVehicle getVehicle(String vehicleId) {
        return vehicles.get(vehicleId);
    }

    /**
     * Find the nearest available vehicle of a specific type
     */
    public EmergencyVehicle findNearestAvailableVehicle(String vehicleType, String destinationNodeId, Graph graph) {
        EmergencyVehicle nearest = null;
        double shortestDistance = Double.MAX_VALUE;

        for (EmergencyVehicle vehicle : vehicles.values()) {
            if (vehicle.isAvailable() && vehicle.getVehicleType().equals(vehicleType)) {
                List<String> route = graph.findShortestPath(vehicle.getCurrentLocation(), destinationNodeId);
                if (!route.isEmpty()) {
                    double distance = graph.calculatePathDistance(route);
                    if (distance < shortestDistance) {
                        shortestDistance = distance;
                        nearest = vehicle;
                    }
                }
            }
        }

        return nearest;
    }

    /**
     * Find any available vehicle (regardless of type)
     */
    public EmergencyVehicle findAnyAvailableVehicle(String destinationNodeId, Graph graph) {
        EmergencyVehicle nearest = null;
        double shortestDistance = Double.MAX_VALUE;

        for (EmergencyVehicle vehicle : vehicles.values()) {
            if (vehicle.isAvailable()) {
                List<String> route = graph.findShortestPath(vehicle.getCurrentLocation(), destinationNodeId);
                if (!route.isEmpty()) {
                    double distance = graph.calculatePathDistance(route);
                    if (distance < shortestDistance) {
                        shortestDistance = distance;
                        nearest = vehicle;
                    }
                }
            }
        }

        return nearest;
    }

    /**
     * Get suitable vehicle type for an emergency
     */
    public String getSuitableVehicleType(String emergencyType) {
        switch (emergencyType) {
            case Constants.TYPE_MEDICAL:
                return Constants.VEHICLE_AMBULANCE;
            case Constants.TYPE_FIRE:
                return Constants.VEHICLE_FIRE_TRUCK;
            case Constants.TYPE_POLICE:
            case Constants.TYPE_ACCIDENT:
                return Constants.VEHICLE_POLICE_CAR;
            case Constants.TYPE_DISASTER:
                return Constants.VEHICLE_RESCUE;
            default:
                return Constants.VEHICLE_AMBULANCE;
        }
    }

    /**
     * Get all vehicles
     */
    public Collection<EmergencyVehicle> getAllVehicles() {
        return vehicles.values();
    }

    /**
     * Get available vehicles count
     */
    public int getAvailableVehiclesCount() {
        int count = 0;
        for (EmergencyVehicle vehicle : vehicles.values()) {
            if (vehicle.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Get vehicles by status
     */
    public List<EmergencyVehicle> getVehiclesByStatus(String status) {
        List<EmergencyVehicle> result = new ArrayList<>();
        for (EmergencyVehicle vehicle : vehicles.values()) {
            if (vehicle.getStatus().equals(status)) {
                result.add(vehicle);
            }
        }
        return result;
    }
}
