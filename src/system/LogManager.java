package system;

import models.DispatchLog;
import java.util.*;
import java.io.*;
import java.time.format.DateTimeFormatter;

/**
 * Log Manager for recording and managing dispatch logs
 */
public class LogManager {
    private List<DispatchLog> logs;
    private int logCounter;

    public LogManager() {
        this.logs = new ArrayList<>();
        this.logCounter = 1;
    }

    /**
     * Generate a unique log ID
     */
    private String generateLogId() {
        return String.format("LOG-%05d", logCounter++);
    }

    /**
     * Add a new dispatch log
     */
    public DispatchLog addLog(String requestId, String emergencyType, String priority,
            String vehicleId, String vehicleType, List<String> route,
            double estimatedDistance, int estimatedTime, String action) {
        String logId = generateLogId();
        DispatchLog log = new DispatchLog(logId, requestId, emergencyType, priority,
                vehicleId, vehicleType, route, estimatedDistance, estimatedTime, action);
        logs.add(log);
        return log;
    }

    /**
     * Get all logs
     */
    public List<DispatchLog> getAllLogs() {
        return new ArrayList<>(logs);
    }

    /**
     * Get logs for a specific request
     */
    public List<DispatchLog> getLogsForRequest(String requestId) {
        List<DispatchLog> result = new ArrayList<>();
        for (DispatchLog log : logs) {
            if (log.getRequestId().equals(requestId)) {
                result.add(log);
            }
        }
        return result;
    }

    /**
     * Get logs for a specific vehicle
     */
    public List<DispatchLog> getLogsForVehicle(String vehicleId) {
        List<DispatchLog> result = new ArrayList<>();
        for (DispatchLog log : logs) {
            if (log.getVehicleId().equals(vehicleId)) {
                result.add(log);
            }
        }
        return result;
    }

    /**
     * Export logs to a file
     */
    public void exportLogsToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("=".repeat(80));
            writer.println("SMART EMERGENCY RESPONSE SYSTEM - DISPATCH LOGS");
            writer.println("=".repeat(80));
            writer.println();

            for (DispatchLog log : logs) {
                writer.println(log.toDetailedString());
                writer.println("-".repeat(80));
            }

            writer.println("\nTotal Logs: " + logs.size());

        } catch (IOException e) {
            System.err.println("Error exporting logs: " + e.getMessage());
        }
    }

    /**
     * Get log statistics
     */
    public String getStatistics() {
        Map<String, Integer> emergencyTypeCounts = new HashMap<>();
        Map<String, Integer> priorityCounts = new HashMap<>();

        for (DispatchLog log : logs) {
            emergencyTypeCounts.merge(log.getEmergencyType(), 1, Integer::sum);
            priorityCounts.merge(log.getPriority(), 1, Integer::sum);
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Total Logs: ").append(logs.size()).append("\n");
        sb.append("\nBy Emergency Type:\n");
        for (Map.Entry<String, Integer> entry : emergencyTypeCounts.entrySet()) {
            sb.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        sb.append("\nBy Priority:\n");
        for (Map.Entry<String, Integer> entry : priorityCounts.entrySet()) {
            sb.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        return sb.toString();
    }

    public int getLogsCount() {
        return logs.size();
    }
}
