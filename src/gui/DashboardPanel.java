package gui;

import models.EmergencyRequest;
import system.*;
import utils.Constants;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;


public class DashboardPanel extends JPanel {
    private RequestManager requestManager;
    private VehicleManager vehicleManager;
    private LogManager logManager;

    private JLabel totalRequestsLabel;
    private JLabel pendingRequestsLabel;
    private JLabel availableVehiclesLabel;
    private JLabel totalLogsLabel;
    private JTable requestTable;
    private DefaultTableModel tableModel;
    private JTextArea statsArea;

    public DashboardPanel(RequestManager requestManager, VehicleManager vehicleManager, LogManager logManager) {
        this.requestManager = requestManager;
        this.vehicleManager = vehicleManager;
        this.logManager = logManager;

        setLayout(new BorderLayout(20, 20));
        setBackground(StyleHelper.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents();
        updateDashboard();
    }

    private void initComponents() {
        // Title
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(StyleHelper.BACKGROUND);
        JLabel titleLabel = StyleHelper.createTitleLabel("📊 System Dashboard");
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Main content
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(StyleHelper.BACKGROUND);

        // Statistics cards
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setBackground(StyleHelper.BACKGROUND);

        totalRequestsLabel = new JLabel("0");
        pendingRequestsLabel = new JLabel("0");
        availableVehiclesLabel = new JLabel("0");
        totalLogsLabel = new JLabel("0");

        statsPanel.add(createStatCard("Total Requests", totalRequestsLabel, StyleHelper.PRIMARY_COLOR));
        statsPanel.add(createStatCard("Pending", pendingRequestsLabel, StyleHelper.WARNING_COLOR));
        statsPanel.add(createStatCard("Available Vehicles", availableVehiclesLabel, StyleHelper.SECONDARY_COLOR));
        statsPanel.add(createStatCard("Total Logs", totalLogsLabel, StyleHelper.ACCENT_COLOR));

        mainPanel.add(statsPanel, BorderLayout.NORTH);

        // Active requests table
        JPanel tablePanel = StyleHelper.createTitledCardPanel("Active Emergency Requests");
        tablePanel.setLayout(new BorderLayout(10, 10));

        String[] columns = { "Request ID", "Type", "Priority", "Location", "Status", "Vehicle" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        requestTable = new JTable(tableModel);
        requestTable.setFont(StyleHelper.FONT_REGULAR);
        requestTable.setRowHeight(30);
        requestTable.getTableHeader().setFont(StyleHelper.FONT_LABEL);

        JScrollPane scrollPane = new JScrollPane(requestTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        JButton refreshBtn = StyleHelper.createPrimaryButton("🔄 Refresh");
        refreshBtn.addActionListener(e -> updateDashboard());
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(refreshBtn);
        tablePanel.add(btnPanel, BorderLayout.SOUTH);

        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // Stats area
        JPanel statsInfoPanel = StyleHelper.createTitledCardPanel("System Statistics");
        statsInfoPanel.setLayout(new BorderLayout());
        statsArea = new JTextArea(5, 30);
        statsArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        statsArea.setEditable(false);
        JScrollPane statsScroll = new JScrollPane(statsArea);
        statsInfoPanel.add(statsScroll, BorderLayout.CENTER);

        mainPanel.add(statsInfoPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createStatCard(String title, JLabel valueLabel, Color color) {
        JPanel card = StyleHelper.createCardPanel();
        card.setLayout(new BorderLayout(10, 10));
        card.setBackground(color);

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(StyleHelper.FONT_SMALL);
        titleLbl.setForeground(Color.WHITE);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(titleLbl, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    public void updateDashboard() {
    
        totalRequestsLabel.setText(String.valueOf(requestManager.getAllRequests().size()));
        pendingRequestsLabel.setText(String.valueOf(requestManager.getPendingRequestsCount()));
        availableVehiclesLabel.setText(String.valueOf(vehicleManager.getAvailableVehiclesCount()));
        totalLogsLabel.setText(String.valueOf(logManager.getLogsCount()));

        
        tableModel.setRowCount(0);
        List<EmergencyRequest> requests = requestManager.getAllRequests();
        for (EmergencyRequest req : requests) {
            tableModel.addRow(new Object[] {
                    req.getRequestId(),
                    req.getEmergencyType(),
                    req.getPriorityLabel(),
                    req.getLocation(),
                    req.getStatus(),
                    req.getAssignedVehicleId() != null ? req.getAssignedVehicleId() : "None"
            });
        }

        
        statsArea.setText(requestManager.getHashTableStats() + "\n\n" + logManager.getStatistics());
    }
}
