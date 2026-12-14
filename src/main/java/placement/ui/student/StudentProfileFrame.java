package placement.ui.student;

import placement.dao.StudentProfileDAO;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class StudentProfileFrame extends JFrame {

    private final String username;

    public StudentProfileFrame(String username) {

        this.username = username;

        setTitle(
                "My Profile - Smart Placement Management System"
        );

        setSize(800, 650);

        setMinimumSize(
                new Dimension(650, 550)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(true);

        createUI();
    }

    private void createUI() {

        JPanel mainPanel =
                new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 25, 20, 25
                )
        );

        // ================= HEADER =================

        JLabel titleLabel =
                new JLabel("My Profile");

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        JLabel subtitleLabel =
                new JLabel(
                        "Your personal and academic information"
                );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        JPanel headerPanel =
                new JPanel();

        headerPanel.setLayout(
                new BoxLayout(
                        headerPanel,
                        BoxLayout.Y_AXIS
                )
        );

        headerPanel.add(titleLabel);
        headerPanel.add(
                Box.createVerticalStrut(5)
        );
        headerPanel.add(subtitleLabel);

        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );

        // ================= PROFILE =================

        JPanel profilePanel =
                new JPanel(
                        new GridBagLayout()
                );

        profilePanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Student Information"
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(8, 10, 8, 10);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1;

        try {

            StudentProfileDAO dao =
                    new StudentProfileDAO();

            ResultSet rs =
                    dao.getStudentProfile(username);

            if (rs.next()) {

                int row = 0;

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "Student ID",
                        String.valueOf(
                                rs.getInt("student_id")
                        )
                );

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "Name",
                        rs.getString("name")
                );

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "Registration Number",
                        rs.getString("registration_no")
                );

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "Email",
                        rs.getString("email")
                );

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "Phone",
                        rs.getString("phone")
                );

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "Department",
                        rs.getString("department")
                );

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "Section",
                        rs.getString("section")
                );

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "Batch Year",
                        String.valueOf(
                                rs.getInt("batch_year")
                        )
                );

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "10th Percentage",
                        rs.getString("tenth_percentage")
                );

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "12th Percentage",
                        rs.getString("twelfth_percentage")
                );

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "CGPA",
                        rs.getString("cgpa")
                );

                addRow(
                        profilePanel,
                        gbc,
                        row++,
                        "Active Backlogs",
                        String.valueOf(
                                rs.getInt("active_backlogs")
                        )
                );

                addRow(
                        profilePanel,
                        gbc,
                        row,
                        "Total Backlogs",
                        String.valueOf(
                                rs.getInt("total_backlogs")
                        )
                );

            } else {

                JLabel noDataLabel =
                        new JLabel(
                                "Student profile not found."
                        );

                noDataLabel.setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                16
                        )
                );

                profilePanel.add(noDataLabel);
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load student profile.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        JScrollPane scrollPane =
                new JScrollPane(profilePanel);

        scrollPane.setBorder(null);

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // ================= BUTTONS =================

        JButton editButton =
                new JButton("EDIT PROFILE");

        JButton closeButton =
                new JButton("CLOSE");

        editButton.setPreferredSize(
                new Dimension(150, 40)
        );

        closeButton.setPreferredSize(
                new Dimension(120, 40)
        );

        editButton.addActionListener(e -> {

            StudentEditProfileFrame editFrame =
                    new StudentEditProfileFrame(username);

            editFrame.setVisible(true);

            dispose();
        });

        closeButton.addActionListener(
                e -> dispose()
        );

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                15,
                                5
                        )
                );

        bottomPanel.add(editButton);
        bottomPanel.add(closeButton);

        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

        add(mainPanel);
    }

    private void addRow(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label,
            String value) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.35;

        JLabel labelComponent =
                new JLabel(label + ":");

        labelComponent.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        panel.add(
                labelComponent,
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 0.65;

        JLabel valueComponent =
                new JLabel(
                        value == null
                                ? "-"
                                : value
                );

        valueComponent.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        panel.add(
                valueComponent,
                gbc
        );
    }
}