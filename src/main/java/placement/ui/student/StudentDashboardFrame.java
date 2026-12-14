package placement.ui.student;

import javax.swing.*;
import java.awt.*;
import placement.ui.student.StudentProfileFrame;
public class StudentDashboardFrame extends JFrame {

    private String username;

    public StudentDashboardFrame(String username) {

        this.username = username;

        setTitle(
                "Student Dashboard - Smart Placement Management System"
        );

        setSize(1200, 750);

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

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        // ================= HEADER =================

        JPanel headerPanel =
                new JPanel(new BorderLayout());

        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 20, 15, 20
                )
        );

        JLabel titleLabel =
                new JLabel(
                        "Student Dashboard"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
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
                        16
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

        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );

        // ================= SIDEBAR =================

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
                createMenuButton("Dashboard");

        JButton profileButton =
                createMenuButton("My Profile");

        profileButton.addActionListener(e -> {

            StudentProfileFrame profileFrame =
                    new StudentProfileFrame(username);

            profileFrame.setVisible(true);
        });

        JButton skillsButton =
                createMenuButton("Skills");

        JButton linksButton =
                createMenuButton("Developer Links");

        JButton projectsButton =
                createMenuButton("Projects");

        JButton certificatesButton =
                createMenuButton("Certificates");

        JButton achievementsButton =
                createMenuButton("Achievements");

        JButton companiesButton =
                createMenuButton("Companies");

        JButton eligibilityButton =
                createMenuButton("Eligibility Checker");

        JButton applicationsButton =
                createMenuButton("Applications");

        JButton progressButton =
                createMenuButton("Placement Progress");

        JButton logoutButton =
                createMenuButton("Logout");

        sidebar.add(dashboardButton);
        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(profileButton);
        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(skillsButton);
        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(linksButton);
        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(projectsButton);
        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(certificatesButton);
        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(achievementsButton);
        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(companiesButton);
        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(eligibilityButton);
        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(applicationsButton);
        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(progressButton);

        sidebar.add(Box.createVerticalGlue());

        sidebar.add(logoutButton);

        mainPanel.add(
                sidebar,
                BorderLayout.WEST
        );

        // ================= CENTER =================

        JPanel centerPanel =
                new JPanel(
                        new GridBagLayout()
                );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(15, 15, 15, 15);

        gbc.fill =
                GridBagConstraints.BOTH;

        gbc.weightx = 1;
        gbc.weighty = 1;

        JPanel profileCard =
                createCard(
                        "My Profile",
                        "View and update your personal and academic information."
                );

        JPanel eligibilityCard =
                createCard(
                        "Company Eligibility",
                        "Check whether you are eligible for different placement companies."
                );

        JPanel skillsCard =
                createCard(
                        "Skills",
                        "Manage your technical and professional skills."
                );

        JPanel applicationCard =
                createCard(
                        "Applications",
                        "Track your placement applications and application status."
                );

        gbc.gridx = 0;
        gbc.gridy = 0;

        centerPanel.add(
                profileCard,
                gbc
        );

        gbc.gridx = 1;

        centerPanel.add(
                eligibilityCard,
                gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 1;

        centerPanel.add(
                skillsCard,
                gbc
        );

        gbc.gridx = 1;

        centerPanel.add(
                applicationCard,
                gbc
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        centerPanel
                );

        scrollPane.setBorder(null);

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // ================= BUTTON EVENTS =================
        progressButton.addActionListener(e -> {

            PlacementProgressFrame progressFrame =
                    new PlacementProgressFrame(username);

            progressFrame.setVisible(true);
        });
        applicationsButton.addActionListener(e -> {

            StudentApplicationsFrame applicationsFrame =
                    new StudentApplicationsFrame(username);

            applicationsFrame.setVisible(true);
        });
        eligibilityButton.addActionListener(e -> {

            EligibilityCheckerFrame eligibilityFrame =
                    new EligibilityCheckerFrame(username);

            eligibilityFrame.setVisible(true);
        });
        companiesButton.addActionListener(e -> {

            StudentCompaniesFrame companiesFrame =
                    new StudentCompaniesFrame(username);

            companiesFrame.setVisible(true);
        });
        achievementsButton.addActionListener(e -> {

            StudentAchievementsFrame achievementsFrame =
                    new StudentAchievementsFrame(username);

            achievementsFrame.setVisible(true);
        });
        projectsButton.addActionListener(e -> {

            StudentProjectsFrame projectsFrame =
                    new StudentProjectsFrame(username);

            projectsFrame.setVisible(true);
        });
        certificatesButton.addActionListener(e -> {

            CertificatesFrame certificatesFrame =
                    new CertificatesFrame(username);

            certificatesFrame.setVisible(true);
        });
        skillsButton.addActionListener(e -> {

            StudentSkillsFrame skillsFrame =
                    new StudentSkillsFrame(username);

            skillsFrame.setVisible(true);
        });
        linksButton.addActionListener(e -> {

            StudentLinksFrame linksFrame =
                    new StudentLinksFrame(username);

            linksFrame.setVisible(true);
        });

        logoutButton.addActionListener(e -> {

            int choice =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to logout?",
                            "Logout",
                            JOptionPane.YES_NO_OPTION
                    );

            if (choice ==
                    JOptionPane.YES_OPTION) {

                new placement.ui.login.LoginFrame()
                        .setVisible(true);

                dispose();
            }
        });

        add(mainPanel);
    }

    private JButton createMenuButton(
            String text) {

        JButton button =
                new JButton(text);

        button.setMaximumSize(
                new Dimension(
                        200,
                        45
                )
        );

        button.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        return button;
    }

    private JPanel createCard(
            String title,
            String description) {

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
                                Color.LIGHT_GRAY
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
                        20
                )
        );

        JLabel descriptionLabel =
                new JLabel(
                        "<html>" +
                                description +
                                "</html>"
                );

        descriptionLabel.setFont(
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
                descriptionLabel,
                BorderLayout.CENTER
        );

        return card;
    }
}