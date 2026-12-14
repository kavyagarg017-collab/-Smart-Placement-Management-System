package placement.ui.login;

import placement.dao.StudentDAO;

import javax.swing.*;
import java.awt.*;

public class StudentRegistrationFrame extends JFrame {

    private JTextField nameField;
    private JTextField registrationField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextField departmentField;
    private JTextField tenthField;
    private JTextField twelfthField;
    private JTextField cgpaField;
    private JTextField backlogField;

    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    // Gender checkboxes
    private JCheckBox maleCheckBox;
    private JCheckBox femaleCheckBox;
    private JCheckBox otherCheckBox;

    public StudentRegistrationFrame() {

        setTitle("Create Student Account - Smart Placement Management System");

        setSize(700, 750);
        setMinimumSize(new Dimension(600, 650));

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);

        createUI();
    }

    private void createUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        // ---------------- HEADER ----------------

        JPanel headerPanel = new JPanel();

        headerPanel.setLayout(
                new BoxLayout(headerPanel, BoxLayout.Y_AXIS)
        );

        JLabel titleLabel =
                new JLabel("Create Student Account");

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        titleLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel subtitleLabel =
                new JLabel(
                        "Enter your academic and personal details"
                );

        subtitleLabel.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        subtitleLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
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

        // ---------------- FORM ----------------

        JPanel formPanel =
                new JPanel(new GridBagLayout());

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(7, 7, 7, 7);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1;

        int row = 0;

        nameField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Full Name:"
                );

        registrationField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Registration Number:"
                );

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

        // ---------------- GENDER ----------------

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

        // ---------------- OTHER FIELDS ----------------

        departmentField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Department:"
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

        backlogField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Active Backlogs:"
                );

        passwordField =
                new JPasswordField();

        addComponent(
                formPanel,
                gbc,
                row++,
                "Password:",
                passwordField
        );

        confirmPasswordField =
                new JPasswordField();

        addComponent(
                formPanel,
                gbc,
                row++,
                "Confirm Password:",
                confirmPasswordField
        );

        JScrollPane scrollPane =
                new JScrollPane(formPanel);

        scrollPane.setBorder(null);

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // ---------------- BUTTONS ----------------

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                15,
                                5
                        )
                );

        JButton registerButton =
                new JButton("CREATE ACCOUNT");

        JButton cancelButton =
                new JButton("CANCEL");

        registerButton.setPreferredSize(
                new Dimension(180, 40)
        );

        cancelButton.setPreferredSize(
                new Dimension(120, 40)
        );

        buttonPanel.add(registerButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // ---------------- EVENTS ----------------

        registerButton.addActionListener(
                e -> registerStudent()
        );

        cancelButton.addActionListener(
                e -> dispose()
        );

        add(mainPanel);
    }

    // ---------------- ADD TEXT FIELD ----------------

    private JTextField addField(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label) {

        JTextField field =
                new JTextField();

        addComponent(
                panel,
                gbc,
                row,
                label,
                field
        );

        return field;
    }

    // ---------------- ADD COMPONENT ----------------

    private void addComponent(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label,
            JComponent component) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.3;

        panel.add(
                new JLabel(label),
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 0.7;

        panel.add(
                component,
                gbc
        );
    }

    // ---------------- REGISTER STUDENT ----------------

    private void registerStudent() {

        String name =
                nameField.getText().trim();

        String registrationNo =
                registrationField.getText().trim();

        String email =
                emailField.getText().trim();

        String phone =
                phoneField.getText().trim();

        String department =
                departmentField.getText().trim();

        String tenthText =
                tenthField.getText().trim();

        String twelfthText =
                twelfthField.getText().trim();

        String cgpaText =
                cgpaField.getText().trim();

        String backlogText =
                backlogField.getText().trim();

        String password =
                new String(
                        passwordField.getPassword()
                );

        String confirmPassword =
                new String(
                        confirmPasswordField.getPassword()
                );

        // ---------------- GENDER ----------------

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

        // ---------------- GENDER VALIDATION ----------------

        if (genderCount != 1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select exactly one gender.",
                    "Gender Selection",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // ---------------- EMPTY FIELD VALIDATION ----------------

        if (name.isEmpty()
                || registrationNo.isEmpty()
                || email.isEmpty()
                || phone.isEmpty()
                || department.isEmpty()
                || tenthText.isEmpty()
                || twelfthText.isEmpty()
                || cgpaText.isEmpty()
                || backlogText.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // ---------------- PASSWORD VALIDATION ----------------

        if (!password.equals(confirmPassword)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Passwords do not match.",
                    "Password Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        try {

            double tenth =
                    Double.parseDouble(tenthText);

            double twelfth =
                    Double.parseDouble(twelfthText);

            double cgpa =
                    Double.parseDouble(cgpaText);

            int backlogs =
                    Integer.parseInt(backlogText);

            // ---------------- RANGE VALIDATION ----------------

            if (tenth < 0 || tenth > 100) {

                throw new IllegalArgumentException(
                        "10th percentage must be between 0 and 100."
                );
            }

            if (twelfth < 0 || twelfth > 100) {

                throw new IllegalArgumentException(
                        "12th percentage must be between 0 and 100."
                );
            }

            if (cgpa < 0 || cgpa > 10) {

                throw new IllegalArgumentException(
                        "CGPA must be between 0 and 10."
                );
            }

            if (backlogs < 0) {

                throw new IllegalArgumentException(
                        "Backlogs cannot be negative."
                );
            }

            // ---------------- DAO ----------------

            StudentDAO studentDAO =
                    new StudentDAO();

            boolean success =
                    studentDAO.registerStudent(
                            name,
                            registrationNo,
                            email,
                            phone,
                            department,
                            tenth,
                            twelfth,
                            cgpa,
                            backlogs,
                            password,
                            gender
                    );

            // ---------------- RESULT ----------------

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student account created successfully!",
                        "Registration Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration failed.\n" +
                                "Registration number or username may already exist.",
                        "Registration Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers for percentage, CGPA and backlogs.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Invalid Input",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // ---------------- MAIN ----------------

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            StudentRegistrationFrame frame =
                    new StudentRegistrationFrame();

            frame.setVisible(true);
        });
    }
}