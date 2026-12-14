package placement.ui.placement;

import placement.ui.login.LoginFrame;

import javax.swing.*;
import java.awt.*;

public class PlacementDashboardFrame extends JFrame {

    private final String username;


    public PlacementDashboardFrame(
            String username
    ) {

        this.username = username;

        setTitle(
                "Placement Cell Dashboard - Smart Placement Management System"
        );

        setSize(1250, 750);

        setMinimumSize(
                new Dimension(950, 600)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setResizable(true);

        createUI();
    }


    private void createUI() {

        setLayout(
                new BorderLayout()
        );


        // ==========================================
        // HEADER
        // ==========================================

        JPanel headerPanel =
                new JPanel(
                        new BorderLayout()
                );

        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 20, 15, 20
                )
        );


        JLabel titleLabel =
                new JLabel(
                        "PLACEMENT CELL DASHBOARD"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );


        JLabel welcomeLabel =
                new JLabel(
                        "Welcome, " + username
                );

        welcomeLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );


        headerPanel.add(
                titleLabel,
                BorderLayout.WEST
        );

        headerPanel.add(
                welcomeLabel,
                BorderLayout.EAST
        );


        add(
                headerPanel,
                BorderLayout.NORTH
        );


        // ==========================================
        // SIDEBAR
        // ==========================================

        JPanel sidebar =
                new JPanel();

        sidebar.setLayout(
                new BoxLayout(
                        sidebar,
                        BoxLayout.Y_AXIS
                )
        );

        sidebar.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 10, 15, 10
                )
        );


        JButton dashboardButton =
                createMenuButton(
                        "Dashboard"
                );

        JButton studentsButton =
                createMenuButton(
                        "Students"
                );

        JButton companiesButton =
                createMenuButton(
                        "Companies"
                );

        JButton drivesButton =
                createMenuButton(
                        "Placement Drives"
                );

        JButton eligibilityButton =
                createMenuButton(
                        "Eligibility Checker"
                );

        JButton applicationsButton =
                createMenuButton(
                        "Applications"
                );

        JButton statisticsButton =
                createMenuButton(
                        "Placement Statistics"
                );

        JButton logoutButton =
                createMenuButton(
                        "Logout"
                );


        sidebar.add(dashboardButton);

        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(studentsButton);

        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(companiesButton);

        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(drivesButton);

        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(eligibilityButton);

        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(applicationsButton);

        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(statisticsButton);

        sidebar.add(Box.createVerticalGlue());

        sidebar.add(logoutButton);


        add(
                sidebar,
                BorderLayout.WEST
        );


        // ==========================================
        // CENTER
        // ==========================================

        JPanel centerPanel =
                new JPanel(
                        new GridBagLayout()
                );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        15,
                        15,
                        15,
                        15
                );

        gbc.fill =
                GridBagConstraints.BOTH;

        gbc.weightx = 1;

        gbc.weighty = 1;


        JPanel studentsCard =
                createCard(
                        "STUDENTS",
                        "Manage student profiles, academic details, skills and links."
                );


        JPanel companiesCard =
                createCard(
                        "COMPANIES",
                        "Add and manage companies and job requirements."
                );


        JPanel drivesCard =
                createCard(
                        "PLACEMENT DRIVES",
                        "Manage upcoming and ongoing placement drives."
                );


        JPanel statisticsCard =
                createCard(
                        "PLACEMENT STATISTICS",
                        "View placement performance and statistics."
                );


        gbc.gridx = 0;
        gbc.gridy = 0;

        centerPanel.add(
                studentsCard,
                gbc
        );


        gbc.gridx = 1;

        centerPanel.add(
                companiesCard,
                gbc
        );


        gbc.gridx = 0;
        gbc.gridy = 1;

        centerPanel.add(
                drivesCard,
                gbc
        );


        gbc.gridx = 1;

        centerPanel.add(
                statisticsCard,
                gbc
        );


        add(
                centerPanel,
                BorderLayout.CENTER
        );


        // ==========================================
        // EVENTS
        // ==========================================
        statisticsButton.addActionListener(e -> {

            PlacementStatisticsFrame frame =
                    new PlacementStatisticsFrame(
                            username
                    );

            frame.setVisible(true);
        });
        eligibilityButton.addActionListener(e -> {

            PlacementEligibilityFrame frame =
                    new PlacementEligibilityFrame(
                            username
                    );

            frame.setVisible(true);
        });
        applicationsButton.addActionListener(e -> {

            PlacementApplicationsFrame frame =
                    new PlacementApplicationsFrame(
                            username
                    );

            frame.setVisible(true);
        });
        drivesButton.addActionListener(e -> {

            PlacementDrivesFrame frame =
                    new PlacementDrivesFrame(username);

            frame.setVisible(true);
        });
        companiesButton.addActionListener(e -> {

            PlacementCompaniesFrame frame =
                    new PlacementCompaniesFrame(username);

            frame.setVisible(true);
        });
        studentsButton.addActionListener(e -> {

            PlacementStudentsFrame frame =
                    new PlacementStudentsFrame(username);

            frame.setVisible(true);
        });
        logoutButton.addActionListener(e -> {

            LoginFrame loginFrame =
                    new LoginFrame();

            loginFrame.setVisible(true);

            dispose();
        });
    }


    // ==========================================
    // MENU BUTTON
    // ==========================================

    private JButton createMenuButton(
            String text
    ) {

        JButton button =
                new JButton(text);

        button.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        button.setMaximumSize(
                new Dimension(
                        220,
                        45
                )
        );

        return button;
    }


    // ==========================================
    // CARD
    // ==========================================

    private JPanel createCard(
            String title,
            String description
    ) {

        JPanel card =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Color.GRAY
                        ),
                        BorderFactory.createEmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );


        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );


        JTextArea descriptionArea =
                new JTextArea(
                        description
                );

        descriptionArea.setEditable(false);

        descriptionArea.setLineWrap(true);

        descriptionArea.setWrapStyleWord(true);

        descriptionArea.setOpaque(false);

        descriptionArea.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        card.add(
                titleLabel,
                BorderLayout.NORTH
        );

        card.add(
                descriptionArea,
                BorderLayout.CENTER
        );


        return card;
    }
}