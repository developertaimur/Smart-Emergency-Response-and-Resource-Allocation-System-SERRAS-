package gui;

import system.*;
import utils.Constants;
import models.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Dispatch Panel for control center operations
 */
public class DispatchPanel extends JPanel {
    private DispatchManager dispatchManager;
    private RequestManager requestManager;
    private DashboardPanel dashboardPanel;

    private JTable priorityQueueTable;
    private DefaultTableModel tableModel;
    private JTextArea outputArea;

    public DispatchPanel(DispatchManager dispatchManager, RequestManager requestManager,
            DashboardPanel dashboardPanel) {
        this.dispatchManager = dispatchManager;
        this.requestManager = requestManager;
        this.dashboardPanel = dashboardPanel;

        setLayout(new BorderLayout(20, 20));
        setBackground(StyleHelper.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents();
        updatePriorityQueue();
    }

    private void initComponents() {
        // Title
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(StyleHelper.BACKGROUND);
        JLabel titleLabel = StyleHelper.createTitleLabel("🚑 Dispatch Control Center");
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Priority Queue Table
        JPanel tableCard = StyleHelper.createTitledCardPanel("Priority Queue (AVL Tree)");
        tableCard.setLayout(new BorderLayout(10, 10));

        String[] columns = { "Request ID", "Type", "Priority", "Location", "Time", "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        priorityQueueTable = new JTable(tableModel);
        priorityQueueTable.setFont(StyleHelper.FONT_REGULAR);
        priorityQueueTable.setRowHeight(30);
        priorityQueueTable.getTableHeader().setFont(StyleHelper.FONT_LABEL);

        JScrollPane scrollPane = new JScrollPane(priorityQueueTable);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        // Control buttons
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        controlPanel.setBackground(Color.WHITE);

        JButton dispatchHighestBtn = StyleHelper.createSuccessButton("⚡ Dispatch Highest Priority");
        dispatchHighestBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        dispatchHighestBtn.addActionListener(e -> dispatchHighestPriority());

        JButton refreshBtn = StyleHelper.createPrimaryButton("🔄 Refresh Queue");
        refreshBtn.addActionListener(e -> updatePriorityQueue());

        JButton clearOutputBtn = StyleHelper.createWarningButton("🗑️ Clear Output");
        clearOutputBtn.addActionListener(e -> outputArea.setText(""));

        controlPanel.add(dispatchHighestBtn);
        controlPanel.add(refreshBtn);
        controlPanel.add(clearOutputBtn);

        tableCard.add(controlPanel, BorderLayout.SOUTH);

        add(tableCard, BorderLayout.CENTER);

        // Output area
        JPanel outputCard = StyleHelper.createTitledCardPanel("Dispatch Results");
        outputCard.setLayout(new BorderLayout());
        outputArea = StyleHelper.createStyledTextArea();
        outputArea.setEditable(false);
        outputArea.setRows(8);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputCard.add(outputScroll, BorderLayout.CENTER);

        add(outputCard, BorderLayout.SOUTH);
    }

    private void dispatchHighestPriority() {
        String result = dispatchManager.processHighestPriorityRequest();
        outputArea.append("\n" + "=".repeat(60) + "\n");
        outputArea.append(result + "\n");
        outputArea.setCaretPosition(outputArea.getDocument().getLength());

        updatePriorityQueue();
        if (dashboardPanel != null) {
            dashboardPanel.updateDashboard();
        }
    }

    public void updatePriorityQueue() {
        tableModel.setRowCount(0);
        List<EmergencyRequest> requests = requestManager.getAllRequestsInPriorityOrder();

        for (EmergencyRequest req : requests) {
            if (req.getStatus().equals(Constants.STATUS_PENDING)) {
                tableModel.addRow(new Object[] {
                        req.getRequestId(),
                        req.getEmergencyType(),
                        req.getPriorityLabel(),
                        req.getLocation(),
                        req.getFormattedTimestamp(),
                        req.getStatus()
                });
            }
        }
    }
}
