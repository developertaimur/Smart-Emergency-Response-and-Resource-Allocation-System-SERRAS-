package gui;

import system.LogManager;
import models.DispatchLog;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Log Panel for viewing dispatch history and logs
 */
public class LogPanel extends JPanel {
    private LogManager logManager;

    private JTable logTable;
    private DefaultTableModel tableModel;
    private JTextArea detailArea;

    public LogPanel(LogManager logManager) {
        this.logManager = logManager;

        setLayout(new BorderLayout(20, 20));
        setBackground(StyleHelper.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents();
        updateLogs();
    }

    private void initComponents() {
        // Title
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(StyleHelper.BACKGROUND);
        JLabel titleLabel = StyleHelper.createTitleLabel("📋 Dispatch Logs");
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Table
        JPanel tableCard = StyleHelper.createTitledCardPanel("Dispatch History");
        tableCard.setLayout(new BorderLayout(10, 10));

        String[] columns = { "Log ID", "Request ID", "Type", "Priority", "Vehicle", "Distance", "ETA", "Time" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        logTable = new JTable(tableModel);
        logTable.setFont(StyleHelper.FONT_REGULAR);
        logTable.setRowHeight(28);
        logTable.getTableHeader().setFont(StyleHelper.FONT_LABEL);

        logTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showLogDetails();
            }
        });

        JScrollPane scrollPane = new JScrollPane(logTable);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnPanel.setBackground(Color.WHITE);

        JButton refreshBtn = StyleHelper.createPrimaryButton("🔄 Refresh");
        refreshBtn.addActionListener(e -> updateLogs());

        JButton exportBtn = StyleHelper.createSuccessButton("💾 Export to File");
        exportBtn.addActionListener(e -> exportLogs());

        JButton statsBtn = StyleHelper.createWarningButton("📊 Show Statistics");
        statsBtn.addActionListener(e -> showStatistics());

        btnPanel.add(refreshBtn);
        btnPanel.add(exportBtn);
        btnPanel.add(statsBtn);

        tableCard.add(btnPanel, BorderLayout.SOUTH);

        add(tableCard, BorderLayout.CENTER);

        // Detail area
        JPanel detailCard = StyleHelper.createTitledCardPanel("Log Details");
        detailCard.setLayout(new BorderLayout());
        detailArea = StyleHelper.createStyledTextArea();
        detailArea.setEditable(false);
        detailArea.setRows(6);
        detailArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane detailScroll = new JScrollPane(detailArea);
        detailCard.add(detailScroll, BorderLayout.CENTER);

        add(detailCard, BorderLayout.SOUTH);
    }

    public void updateLogs() {
        tableModel.setRowCount(0);
        List<DispatchLog> logs = logManager.getAllLogs();

        for (DispatchLog log : logs) {
            tableModel.addRow(new Object[] {
                    log.getLogId(),
                    log.getRequestId(),
                    log.getEmergencyType(),
                    log.getPriority(),
                    log.getVehicleId(),
                    String.format("%.2f km", log.getEstimatedDistance()),
                    log.getEstimatedTime() + " min",
                    log.getFormattedTimestamp()
            });
        }
    }

    private void showLogDetails() {
        int selectedRow = logTable.getSelectedRow();
        if (selectedRow >= 0) {
            List<DispatchLog> logs = logManager.getAllLogs();
            if (selectedRow < logs.size()) {
                DispatchLog log = logs.get(selectedRow);
                detailArea.setText(log.toDetailedString());
            }
        }
    }

    private void exportLogs() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSelectedFile(new java.io.File("dispatch_logs.txt"));

        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String filename = fileChooser.getSelectedFile().getAbsolutePath();
            logManager.exportLogsToFile(filename);
            JOptionPane.showMessageDialog(this,
                    "Logs exported successfully to:\n" + filename,
                    "Export Successful",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showStatistics() {
        String stats = logManager.getStatistics();
        JTextArea statsArea = new JTextArea(stats);
        statsArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        statsArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(statsArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));

        JOptionPane.showMessageDialog(this,
                scrollPane,
                "Log Statistics",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
