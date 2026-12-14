package placement.ui.login;
import placement.ui.student.StudentDashboardFrame;
import placement.dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class StudentLoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public StudentLoginFrame() {

        setTitle("Student Login - Smart Placement Management System");

        setSize(500, 500);
        setMinimumSize(new Dimension(450, 450));
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(true);

        createUI();
    }

    private void createUI() {

        JPanel mainPanel =
                new JPanel(new GridBagLayout());

        mainPanel.setBackground(
                new Color(245, 247, 250)
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(10, 30, 10, 30);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        JLabel title =
                new JLabel("STUDENT LOGIN");

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        26
                )
        );

        title.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        gbc.gridx = 0;
        gbc.gridy = 0;

        mainPanel.add(title, gbc);

        JLabel usernameLabel =
                new JLabel("Student Name");

        gbc.gridy++;

        mainPanel.add(usernameLabel, gbc);

        usernameField =
                new JTextField();

        gbc.gridy++;

        mainPanel.add(usernameField, gbc);

        JLabel passwordLabel =
                new JLabel("Password");

        gbc.gridy++;

        mainPanel.add(passwordLabel, gbc);

        passwordField =
                new JPasswordField();

        gbc.gridy++;

        mainPanel.add(passwordField, gbc);

        JButton loginButton =
                new JButton("LOGIN");

        loginButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        15
                )
        );

        loginButton.addActionListener(
                e -> login()
        );

        gbc.gridy++;

        mainPanel.add(loginButton, gbc);

        JButton createAccountButton =
                new JButton("CREATE ACCOUNT");

        createAccountButton.addActionListener(e -> {

            StudentRegistrationFrame registrationFrame =
                    new StudentRegistrationFrame();

            registrationFrame.setVisible(true);

        });

        gbc.gridy++;

        mainPanel.add(
                createAccountButton,
                gbc
        );

        add(mainPanel);
    }

    private void login() {

        String username =
                usernameField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Login Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        UserDAO userDAO = new UserDAO();

        boolean valid =
                userDAO.validateStudentLogin(
                        username,
                        password
                );

        if (valid) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login successful!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            StudentDashboardFrame dashboard =
                    new StudentDashboardFrame(username);

            dashboard.setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            StudentLoginFrame frame =
                    new StudentLoginFrame();

            frame.setVisible(true);
        });
    }
}