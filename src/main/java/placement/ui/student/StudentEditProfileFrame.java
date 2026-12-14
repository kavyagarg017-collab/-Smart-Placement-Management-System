package placement.ui.student;

import placement.dao.StudentProfileDAO;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class StudentEditProfileFrame extends JFrame {

    private final String username;

    private JTextField emailField;
    private JTextField phoneField;
    private JTextField departmentField;
    private JTextField sectionField;
    private JTextField batchYearField;
    private JTextField tenthField;
    private JTextField twelfthField;
    private JTextField cgpaField;
    private JTextField activeBacklogsField;
    private JTextField totalBacklogsField;

    // Gender checkboxes
    private JCheckBox maleCheckBox;
    private JCheckBox femaleCheckBox;
    private JCheckBox otherCheckBox;

    public StudentEditProfileFrame(String username) {

        this.username = username;

        setTitle(
                "Edit Profile - Smart Placement Management System"
        );

        setSize(750, 700);

        setMinimumSize(
                new Dimension(600, 600)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(true);

        createUI();

        loadStudentData();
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

        JPanel headerPanel =
                new JPanel();

        headerPanel.setLayout(
                new BoxLayout(
                        headerPanel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel titleLabel =
                new JLabel("Edit Student Profile");

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        JLabel subtitleLabel =
                new JLabel(
                        "Update your academic and contact information"
                );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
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

        // ================= FORM =================

        JPanel formPanel =
                new JPanel(new GridBagLayout());

        formPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Student Information"
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(7, 10, 7, 10);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1;

        int row = 0;

        emailField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Email:"
                );

        phoneField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Phone:"
                );

        // ================= GENDER =================

        JPanel genderPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                5,
                                0
                        )
                );

        maleCheckBox =
                new JCheckBox("Male");

        femaleCheckBox =
                new JCheckBox("Female");

        otherCheckBox =
                new JCheckBox("Other");

        genderPanel.add(maleCheckBox);
        genderPanel.add(femaleCheckBox);
        genderPanel.add(otherCheckBox);

        addComponent(
                formPanel,
                gbc,
                row++,
                "Gender:",
                genderPanel
        );

        // ================= OTHER FIELDS =================

        departmentField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Department:"
                );

        sectionField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Section:"
                );

        batchYearField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Batch Year:"
                );

        tenthField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "10th Percentage:"
                );

        twelfthField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "12th Percentage:"
                );

        cgpaField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "CGPA:"
                );

        activeBacklogsField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Active Backlogs:"
                );

        totalBacklogsField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Total Backlogs:"
                );

        JScrollPane scrollPane =
                new JScrollPane(formPanel);

        scrollPane.setBorder(null);

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // ================= BUTTONS =================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                15,
                                5
                        )
                );

        JButton saveButton =
                new JButton("SAVE CHANGES");

        JButton cancelButton =
                new JButton("CANCEL");

        saveButton.setPreferredSize(
                new Dimension(160, 40)
        );

        cancelButton.setPreferredSize(
                new Dimension(120, 40)
        );

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // ================= EVENTS =================

        saveButton.addActionListener(
                e -> saveChanges()
        );

        cancelButton.addActionListener(
                e -> dispose()
        );

        add(mainPanel);
    }

    // ================= ADD TEXT FIELD =================

    private JTextField addField(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label) {

        JLabel labelComponent =
                new JLabel(label);

        labelComponent.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.35;

        panel.add(
                labelComponent,
                gbc
        );

        JTextField field =
                new JTextField();

        gbc.gridx = 1;
        gbc.weightx = 0.65;

        panel.add(
                field,
                gbc
        );

        return field;
    }

    // ================= ADD COMPONENT =================

    private void addComponent(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label,
            JComponent component) {

        JLabel labelComponent =
                new JLabel(label);

        labelComponent.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.35;

        panel.add(
                labelComponent,
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 0.65;

        panel.add(
                component,
                gbc
        );
    }

    // ================= LOAD DATA =================

    private void loadStudentData() {

        try {

            StudentProfileDAO dao =
                    new StudentProfileDAO();

            ResultSet rs =
                    dao.getStudentProfile(username);

            if (rs.next()) {

                emailField.setText(
                        safeValue(
                                rs.getString("email")
                        )
                );

                phoneField.setText(
                        safeValue(
                                rs.getString("phone")
                        )
                );

                // ================= LOAD GENDER =================

                String gender =
                        safeValue(
                                rs.getString("gender")
                        );

                if (gender.equalsIgnoreCase("Male")) {

                    maleCheckBox.setSelected(true);

                } else if (
                        gender.equalsIgnoreCase("Female")) {

                    femaleCheckBox.setSelected(true);

                } else if (
                        gender.equalsIgnoreCase("Other")) {

                    otherCheckBox.setSelected(true);
                }

                departmentField.setText(
                        safeValue(
                                rs.getString("department")
                        )
                );

                sectionField.setText(
                        safeValue(
                                rs.getString("section")
                        )
                );

                int batchYear =
                        rs.getInt("batch_year");

                if (rs.wasNull()) {

                    batchYearField.setText("");

                } else {

                    batchYearField.setText(
                            String.valueOf(batchYear)
                    );
                }

                tenthField.setText(
                        safeValue(
                                rs.getString(
                                        "tenth_percentage"
                                )
                        )
                );

                twelfthField.setText(
                        safeValue(
                                rs.getString(
                                        "twelfth_percentage"
                                )
                        )
                );

                cgpaField.setText(
                        safeValue(
                                rs.getString("cgpa")
                        )
                );

                activeBacklogsField.setText(
                        String.valueOf(
                                rs.getInt(
                                        "active_backlogs"
                                )
                        )
                );

                totalBacklogsField.setText(
                        String.valueOf(
                                rs.getInt(
                                        "total_backlogs"
                                )
                        )
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Student profile not found.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                dispose();
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load student information.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String safeValue(String value) {

        return value == null ? "" : value;
    }

    // ================= SAVE DATA =================

    private void saveChanges() {

        try {

            String email =
                    emailField.getText().trim();

            String phone =
                    phoneField.getText().trim();

            // ================= GET GENDER =================

            int genderCount = 0;

            String gender = "";

            if (maleCheckBox.isSelected()) {
                gender = "Male";
                genderCount++;
            }

            if (femaleCheckBox.isSelected()) {
                gender = "Female";
                genderCount++;
            }

            if (otherCheckBox.isSelected()) {
                gender = "Other";
                genderCount++;
            }

            // ================= GENDER VALIDATION =================

            if (genderCount != 1) {

                showError(
                        "Please select exactly one gender."
                );

                return;
            }

            String department =
                    departmentField.getText().trim();

            String section =
                    sectionField.getText().trim();

            int batchYear =
                    Integer.parseInt(
                            batchYearField.getText().trim()
                    );

            double tenth =
                    Double.parseDouble(
                            tenthField.getText().trim()
                    );

            double twelfth =
                    Double.parseDouble(
                            twelfthField.getText().trim()
                    );

            double cgpa =
                    Double.parseDouble(
                            cgpaField.getText().trim()
                    );

            int activeBacklogs =
                    Integer.parseInt(
                            activeBacklogsField
                                    .getText()
                                    .trim()
                    );

            int totalBacklogs =
                    Integer.parseInt(
                            totalBacklogsField
                                    .getText()
                                    .trim()
                    );

            // ================= VALIDATION =================

            if (tenth < 0 || tenth > 100) {

                showError(
                        "10th percentage must be between 0 and 100."
                );

                return;
            }

            if (twelfth < 0 || twelfth > 100) {

                showError(
                        "12th percentage must be between 0 and 100."
                );

                return;
            }

            if (cgpa < 0 || cgpa > 10) {

                showError(
                        "CGPA must be between 0 and 10."
                );

                return;
            }

            if (activeBacklogs < 0 ||
                    totalBacklogs < 0) {

                showError(
                        "Backlogs cannot be negative."
                );

                return;
            }

            if (activeBacklogs > totalBacklogs) {

                showError(
                        "Active backlogs cannot be greater than total backlogs."
                );

                return;
            }

            // ================= DAO =================

            StudentProfileDAO dao =
                    new StudentProfileDAO();

            boolean updated =
                    dao.updateStudentProfile(
                            username,
                            email,
                            phone,
                            gender,
                            department,
                            section,
                            batchYear,
                            tenth,
                            twelfth,
                            cgpa,
                            activeBacklogs,
                            totalBacklogs
                    );

            // ================= RESULT =================

            if (updated) {

                JOptionPane.showMessageDialog(
                        this,
                        "Profile updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No changes were saved.",
                        "Update Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException e) {

            showError(
                    "Please enter valid numbers in the academic fields."
            );

        } catch (Exception e) {

            e.printStackTrace();

            showError(
                    "Unable to update profile."
            );
        }
    }

    // ================= ERROR MESSAGE =================

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Invalid Information",
                JOptionPane.WARNING_MESSAGE
        );
    }
}