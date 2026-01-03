package gui;

import models.EmergencyRequest;
import system.RequestManager;
import system.CityNetwork;
import utils.Constants;
import javax.swing.*;
import java.awt.*;

/**
 * Request Panel for citizens to submit emergency requests
 */
public class RequestPanel extends JPanel {
    private RequestManager requestManager;
    private CityNetwork cityNetwork;
    private DashboardPanel dashboardPanel;

    private JComboBox<String> typeComboBox;
    private JComboBox<String> priorityComboBox;
    private JComboBox<String> locationComboBox;
    private JTextArea descriptionArea;
    private JTextArea outputArea;

    public RequestPanel(RequestManager requestManager, CityNetwork cityNetwork, DashboardPanel dashboardPanel) {
        this.requestManager = requestManager;
        this.cityNetwork = cityNetwork;
        this.dashboardPanel = dashboardPanel;

        setLayout(new BorderLayout(20, 20));
        setBackground(StyleHelper.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents();
    }

    private void initComponents() {
        // Title
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(StyleHelper.BACKGROUND);
        JLabel titleLabel = StyleHelper.createTitleLabel("🆘 Submit Emergency Request");
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Form panel
        JPanel formCard = StyleHelper.createCardPanel();
        formCard.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.weightx = 1.0;

        // Emergency Type
        gbc.gridx = 0;
        gbc.gridy = 0;
        formCard.add(StyleHelper.createHeadingLabel("Emergency Type:"), gbc);

        gbc.gridx = 1;
        String[] types = { Constants.TYPE_MEDICAL, Constants.TYPE_FIRE, Constants.TYPE_POLICE,
                Constants.TYPE_ACCIDENT, Constants.TYPE_DISASTER };
        typeComboBox = StyleHelper.createStyledComboBox(types);
        formCard.add(typeComboBox, gbc);

        // Priority Level
        gbc.gridx = 0;
        gbc.gridy = 1;
        formCard.add(StyleHelper.createHeadingLabel("Priority Level:"), gbc);

        gbc.gridx = 1;
        String[] priorities = { "Critical", "High", "Medium", "Low" };
        priorityComboBox = StyleHelper.createStyledComboBox(priorities);
        formCard.add(priorityComboBox, gbc);

        // Location
        gbc.gridx = 0;
        gbc.gridy = 2;
        formCard.add(StyleHelper.createHeadingLabel("Location (Sector):"), gbc);

        gbc.gridx = 1;
        String[] locations = cityNetwork.getAllSectors().toArray(new String[0]);
        locationComboBox = StyleHelper.createStyledComboBox(locations);
        formCard.add(locationComboBox, gbc);

        // Description
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        formCard.add(StyleHelper.createHeadingLabel("Description:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        descriptionArea = StyleHelper.createStyledTextArea();
        descriptionArea.setRows(4);
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        formCard.add(descScroll, gbc);

        // Submit button
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton submitBtn = StyleHelper.createDangerButton("🚨 Submit Emergency Request");
        submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        submitBtn.addActionListener(e -> submitRequest());
        formCard.add(submitBtn, gbc);

        add(formCard, BorderLayout.CENTER);

        // Output area
        JPanel outputPanel = StyleHelper.createTitledCardPanel("Request Confirmation");
        outputPanel.setLayout(new BorderLayout());
        outputArea = StyleHelper.createStyledTextArea();
        outputArea.setEditable(false);
        outputArea.setRows(6);
        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputPanel.add(outputScroll, BorderLayout.CENTER);

        add(outputPanel, BorderLayout.SOUTH);
    }

    private void submitRequest() {
        String type = (String) typeComboBox.getSelectedItem();
        String priorityLabel = (String) priorityComboBox.getSelectedItem();
        String location = (String) locationComboBox.getSelectedItem();
        String description = descriptionArea.getText().trim();

        if (description.isEmpty()) {
            description = type + " emergency at " + location;
        }

        int priorityValue = Constants.getPriorityValue(priorityLabel);

        EmergencyRequest request = requestManager.submitRequest(type, priorityValue, location, description);

        outputArea.setText(
                "✓ REQUEST SUBMITTED SUCCESSFULLY!\n\n" +
                        request.toDetailedString() + "\n\n" +
                        "Your request has been added to the priority queue.\n" +
                        "Emergency services will be dispatched shortly.");

        // Clear form
        descriptionArea.setText("");

        // Update dashboard
        if (dashboardPanel != null) {
            dashboardPanel.updateDashboard();
        }

        JOptionPane.showMessageDialog(this,
                "Emergency request submitted: " + request.getRequestId(),
                "Request Submitted",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
