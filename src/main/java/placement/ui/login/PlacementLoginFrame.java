package placement.ui.login;

import placement.dao.UserDAO;
import placement.ui.placement.PlacementDashboardFrame;

import javax.swing.*;
import java.awt.*;

public class PlacementLoginFrame extends JFrame {

    private JTextField usernameField;

    private JPasswordField passwordField;

    private final UserDAO userDAO =
            new UserDAO();


    public PlacementLoginFrame() {

        setTitle(
                "Placement Cell Login - Smart Placement Management System"
        );

        setSize(500, 500);

        setMinimumSize(
                new Dimension(450, 450)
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
                new JPanel();

        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        30, 20, 20, 20
                )
        );

        JLabel titleLabel =
                new JLabel(
                        "PLACEMENT CELL LOGIN"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        headerPanel.add(titleLabel);

        add(
                headerPanel,
                BorderLayout.NORTH
        );


        // ==========================================
        // FORM
        // ==========================================

        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );

        formPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 40, 20, 40
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(10, 10, 10, 10);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // USERNAME

        gbc.gridx = 0;
        gbc.gridy = 0;

        formPanel.add(
                new JLabel("Username:"),
                gbc
        );


        gbc.gridx = 1;

        usernameField =
                new JTextField(20);

        formPanel.add(
                usernameField,
                gbc
        );


        // PASSWORD

        gbc.gridx = 0;
        gbc.gridy = 1;

        formPanel.add(
                new JLabel("Password:"),
                gbc
        );


        gbc.gridx = 1;

        passwordField =
                new JPasswordField(20);

        formPanel.add(
                passwordField,
                gbc
        );


        // LOGIN BUTTON

        gbc.gridx = 0;
        gbc.gridy = 2;

        gbc.gridwidth = 2;

        JButton loginButton =
                new JButton("LOGIN");

        formPanel.add(
                loginButton,
                gbc
        );


        // BACK BUTTON

        gbc.gridy = 3;

        JButton backButton =
                new JButton("BACK");

        formPanel.add(
                backButton,
                gbc
        );


        add(
                formPanel,
                BorderLayout.CENTER
        );


        // ==========================================
        // FOOTER
        // ==========================================

        JLabel footerLabel =
                new JLabel(
                        "Placement Cell Management Portal",
                        SwingConstants.CENTER
                );

        footerLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 10, 20, 10
                )
        );

        add(
                footerLabel,
                BorderLayout.SOUTH
        );


        // ==========================================
        // EVENTS
        // ==========================================

        loginButton.addActionListener(
                e -> login()
        );

        backButton.addActionListener(e -> {

            LoginFrame loginFrame =
                    new LoginFrame();

            loginFrame.setVisible(true);

            dispose();
        });
    }


    // ==========================================
    // LOGIN
    // ==========================================

    private void login() {

        String username =
                usernameField
                        .getText()
                        .trim();

        String password =
                new String(
                        passwordField
                                .getPassword()
                );


        if (username.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Login Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        boolean valid =
                userDAO.validatePlacementLogin(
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


            PlacementDashboardFrame dashboard =
                    new PlacementDashboardFrame(
                            username
                    );

            dashboard.setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Placement Cell credentials.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}