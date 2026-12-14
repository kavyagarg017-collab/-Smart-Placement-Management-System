package placement.ui.login;
import placement.ui.login.StudentLoginFrame;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private static final Color BACKGROUND = new Color(245, 247, 250);
    private static final Color PRIMARY = new Color(45, 55, 72);
    private static final Color SECONDARY = new Color(74, 85, 104);
    public LoginFrame() {

        setTitle("Smart Placement Management System");

        // Allows maximize, minimize, restore and manual resizing
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        createUI();
    }

    private void createUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);

        // =========================
        // HEADER
        // =========================

        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(PRIMARY);
        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(35, 20, 35, 20)
        );

        JLabel titleLabel = new JLabel(
                "SMART PLACEMENT MANAGEMENT SYSTEM"
        );

        titleLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 30)
        );

        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel(
                "Intelligent Placement & Eligibility Management"
        );

        subtitleLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 16)
        );

        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitleLabel);

        // =========================
        // CENTER PANEL
        // =========================

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(BACKGROUND);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JPanel loginPanel = new JPanel();

        loginPanel.setLayout(new BoxLayout(
                loginPanel,
                BoxLayout.Y_AXIS
        ));

        loginPanel.setBackground(Color.WHITE);

        loginPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 230)
                        ),
                        BorderFactory.createEmptyBorder(
                                35, 50, 35, 50
                        )
                )
        );

        JLabel loginTitle = new JLabel("SELECT LOGIN TYPE");

        loginTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 22)
        );

        loginTitle.setForeground(PRIMARY);
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginPanel.add(loginTitle);
        loginPanel.add(Box.createVerticalStrut(30));

        // =========================
        // STUDENT BUTTON
        // =========================

        JButton studentButton =
                createLoginButton("STUDENT LOGIN");

        studentButton.addActionListener(e -> {

            StudentLoginFrame studentLogin =
                    new StudentLoginFrame();

            studentLogin.setVisible(true);

            dispose();
        });

        // =========================
        // PLACEMENT CELL BUTTON
        // =========================

        JButton placementButton =
                createLoginButton("PLACEMENT CELL LOGIN");
        placementButton.addActionListener(e -> {

            PlacementLoginFrame placementLogin =
                    new PlacementLoginFrame();

            placementLogin.setVisible(true);

            dispose();
        });
        placementButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    this,
                    "Placement Cell Login selected.",
                    "Placement Cell Login",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        loginPanel.add(studentButton);
        loginPanel.add(Box.createVerticalStrut(18));
        loginPanel.add(placementButton);

        // =========================
        // CREATE ACCOUNT
        // =========================

        JLabel newStudentLabel =
                new JLabel("New student?");

        newStudentLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        newStudentLabel.setForeground(SECONDARY);
        newStudentLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        loginPanel.add(Box.createVerticalStrut(30));
        loginPanel.add(newStudentLabel);

        JButton createAccountButton =
                new JButton("CREATE STUDENT ACCOUNT");

        createAccountButton.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        createAccountButton.setFocusPainted(false);
        createAccountButton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        createAccountButton.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    this,
                    "Student registration will be added here.",
                    "Create Account",
                    JOptionPane.INFORMATION_MESSAGE
            );

        });

        loginPanel.add(Box.createVerticalStrut(8));
        loginPanel.add(createAccountButton);

        gbc.gridx = 0;
        gbc.gridy = 0;

        centerPanel.add(loginPanel, gbc);

        // =========================
        // FOOTER
        // =========================

        JLabel footerLabel = new JLabel(
                "Placement Cell • Student Career Management System"
        );

        footerLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        footerLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        12, 10, 12, 10
                )
        );

        footerLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        footerLabel.setForeground(SECONDARY);

        // =========================
        // ADD EVERYTHING
        // =========================

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footerLabel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JButton createLoginButton(String text) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(SECONDARY);

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setPreferredSize(
                new Dimension(330, 55)
        );

        button.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        55
                )
        );

        button.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        return button;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            LoginFrame frame =
                    new LoginFrame();

            frame.setVisible(true);
        });
    }
}