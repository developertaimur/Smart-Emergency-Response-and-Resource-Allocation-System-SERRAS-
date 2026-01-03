package utils;

/**
 * Constants used throughout the application
 */
public class Constants {

    // Priority Levels (lower number = higher priority)
    public static final int PRIORITY_CRITICAL = 1;
    public static final int PRIORITY_HIGH = 2;
    public static final int PRIORITY_MEDIUM = 3;
    public static final int PRIORITY_LOW = 4;

    // Emergency Types
    public static final String TYPE_MEDICAL = "Medical";
    public static final String TYPE_FIRE = "Fire";
    public static final String TYPE_POLICE = "Police";
    public static final String TYPE_ACCIDENT = "Accident";
    public static final String TYPE_DISASTER = "Disaster";

    // Vehicle Types
    public static final String VEHICLE_AMBULANCE = "Ambulance";
    public static final String VEHICLE_FIRE_TRUCK = "Fire Truck";
    public static final String VEHICLE_POLICE_CAR = "Police Car";
    public static final String VEHICLE_RESCUE = "Rescue Unit";

    // Request Status
    public static final String STATUS_PENDING = "Pending";
    public static final String STATUS_DISPATCHED = "Dispatched";
    public static final String STATUS_IN_PROGRESS = "In Progress";
    public static final String STATUS_COMPLETED = "Completed";
    public static final String STATUS_CANCELLED = "Cancelled";

    // Vehicle Status
    public static final String VEHICLE_AVAILABLE = "Available";
    public static final String VEHICLE_DISPATCHED = "Dispatched";
    public static final String VEHICLE_BUSY = "Busy";
    public static final String VEHICLE_MAINTENANCE = "Maintenance";

    // Priority Labels
    public static String getPriorityLabel(int priority) {
        switch (priority) {
            case PRIORITY_CRITICAL:
                return "Critical";
            case PRIORITY_HIGH:
                return "High";
            case PRIORITY_MEDIUM:
                return "Medium";
            case PRIORITY_LOW:
                return "Low";
            default:
                return "Unknown";
        }
    }

    // Get priority value from label
    public static int getPriorityValue(String label) {
        switch (label) {
            case "Critical":
                return PRIORITY_CRITICAL;
            case "High":
                return PRIORITY_HIGH;
            case "Medium":
                return PRIORITY_MEDIUM;
            case "Low":
                return PRIORITY_LOW;
            default:
                return PRIORITY_LOW;
        }
    }
}
