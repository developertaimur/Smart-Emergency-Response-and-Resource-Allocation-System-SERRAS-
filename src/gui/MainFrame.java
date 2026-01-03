package gui;

import system.*;
import javax.swing.*;
import java.awt.*;

/**
 * Main Application Frame
 */
public class MainFrame extends JFrame {
    private RequestManager requestManager;
    private VehicleManager vehicleManager;
    private DispatchManager dispatchManager;
    private RouteCalculator routeCalculator;
    private LogManager logManager;
    private CityNetwork cityNetwork;

    private DashboardPanel dashboardPanel;
    private RequestPanel requestPanel;
    private DispatchPanel dispatchPanel;
    private LogPanel logPanel;

    public MainFrame() {
        initializeSystem();
        initializeGUI();
    }

    private void initializeSystem() {
        // Initialize all system components
        cityNetwork = new CityNetwork();
        requestManager = new RequestManager();
        vehicleManager = new VehicleManager();
        routeCalculator = new RouteCalculator(cityNetwork.getGraph());
        logManager = new LogManager();
        dispatchManager = new DispatchManager(requestManager, vehicleManager,
                routeCalculator, logManager, cityNetwork);
    }

    private void initializeGUI() {
        setTitle("SERRAS - Smart Emergency Response and Resource Allocation System");
        setSize(1400, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create panels
        dashboardPanel = new DashboardPanel(requestManager, vehicleManager, logManager);
        requestPanel = new RequestPanel(requestManager, cityNetwork, dashboardPanel);
        dispatchPanel = new DispatchPanel(dispatchManager, requestManager, dashboardPanel);
        logPanel = new LogPanel(logManager);

        // Create tabbed pane with modern style
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(StyleHelper.FONT_HEADING);
        tabbedPane.setBackground(StyleHelper.BACKGROUND);

        tabbedPane.addTab("📊 Dashboard", dashboardPanel);
        tabbedPane.addTab("🆘 Submit Request", requestPanel);
        tabbedPane.addTab("🚑 Dispatch Center", dispatchPanel);
        tabbedPane.addTab("📋 Logs", logPanel);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(StyleHelper.PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(getWidth(), 80));
        headerPanel.setLayout(new BorderLayout());

        JLabel appTitle = new JLabel("SERRAS");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        appTitle.setForeground(Color.WHITE);
        appTitle.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 0));

        JLabel subtitle = new JLabel("Smart Emergency Response & Resource Allocation System");
        subtitle.setFont(StyleHelper.FONT_REGULAR);
        subtitle.setForeground(new Color(255, 255, 255, 200));
        subtitle.setBorder(BorderFactory.createEmptyBorder(0, 30, 20, 0));

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(StyleHelper.PRIMARY_COLOR);
        titlePanel.add(appTitle, BorderLayout.NORTH);
        titlePanel.add(subtitle, BorderLayout.CENTER);

        headerPanel.add(titlePanel, BorderLayout.WEST);

        // Main layout
        setLayout(new BorderLayout());
        add(headerPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(StyleHelper.DARK_BACKGROUND);
        JLabel footerLabel = new JLabel("© 2025 SERRAS | Emergency Response System");
        footerLabel.setFont(StyleHelper.FONT_SMALL);
        footerLabel.setForeground(Color.WHITE);
        footerPanel.add(footerLabel);
        add(footerPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
