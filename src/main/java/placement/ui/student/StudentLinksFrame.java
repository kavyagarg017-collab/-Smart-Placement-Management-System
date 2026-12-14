package placement.ui.student;

import placement.dao.StudentLinksDAO;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class StudentLinksFrame extends JFrame {

    private final String username;

    private JTextField githubField;
    private JTextField linkedinField;
    private JTextField leetcodeField;
    private JTextField hackerrankField;
    private JTextField codechefField;
    private JTextField codeforcesField;
    private JTextField portfolioField;

    public StudentLinksFrame(String username) {

        this.username = username;

        setTitle(
                "Student Links - Smart Placement Management System"
        );

        setSize(750, 650);

        setMinimumSize(
                new Dimension(600, 550)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(true);

        createUI();

        loadLinks();
    }

    private void createUI() {

        JPanel mainPanel =
                new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 25, 20, 25
                )
        );

        // HEADER

        JLabel titleLabel =
                new JLabel("My Developer Links");

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        JLabel subtitleLabel =
                new JLabel(
                        "Add your coding, professional and portfolio links"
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

        // FORM

        JPanel formPanel =
                new JPanel(new GridBagLayout());

        formPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Online Profiles"
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(8, 10, 8, 10);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1;

        int row = 0;

        githubField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "GitHub:"
                );

        linkedinField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "LinkedIn:"
                );

        leetcodeField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "LeetCode:"
                );

        hackerrankField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "HackerRank:"
                );

        codechefField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "CodeChef:"
                );

        codeforcesField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Codeforces:"
                );

        portfolioField =
                addField(
                        formPanel,
                        gbc,
                        row++,
                        "Portfolio:"
                );

        JScrollPane scrollPane =
                new JScrollPane(formPanel);

        scrollPane.setBorder(null);

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // BUTTONS

        JButton saveButton =
                new JButton("SAVE LINKS");

        JButton cancelButton =
                new JButton("CANCEL");

        saveButton.setPreferredSize(
                new Dimension(140, 40)
        );

        cancelButton.setPreferredSize(
                new Dimension(120, 40)
        );

        saveButton.addActionListener(
                e -> saveLinks()
        );

        cancelButton.addActionListener(
                e -> dispose()
        );

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                15,
                                5
                        )
                );

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        add(mainPanel);
    }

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
        gbc.weightx = 0.3;

        panel.add(
                labelComponent,
                gbc
        );

        JTextField field =
                new JTextField();

        gbc.gridx = 1;
        gbc.weightx = 0.7;

        panel.add(
                field,
                gbc
        );

        return field;
    }

    private void loadLinks() {

        try {

            StudentLinksDAO dao =
                    new StudentLinksDAO();

            ResultSet rs =
                    dao.getStudentLinks(username);

            if (rs.next()) {

                githubField.setText(
                        safeValue(
                                rs.getString("github_url")
                        )
                );

                linkedinField.setText(
                        safeValue(
                                rs.getString("linkedin_url")
                        )
                );

                leetcodeField.setText(
                        safeValue(
                                rs.getString("leetcode_url")
                        )
                );

                hackerrankField.setText(
                        safeValue(
                                rs.getString("hackerrank_url")
                        )
                );

                codechefField.setText(
                        safeValue(
                                rs.getString("codechef_url")
                        )
                );

                codeforcesField.setText(
                        safeValue(
                                rs.getString("codeforces_url")
                        )
                );

                portfolioField.setText(
                        safeValue(
                                rs.getString("portfolio_url")
                        )
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load links.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String safeValue(String value) {

        return value == null ? "" : value;
    }

    private void saveLinks() {

        String github =
                githubField.getText().trim();

        String linkedin =
                linkedinField.getText().trim();

        String leetcode =
                leetcodeField.getText().trim();

        String hackerrank =
                hackerrankField.getText().trim();

        String codechef =
                codechefField.getText().trim();

        String codeforces =
                codeforcesField.getText().trim();

        String portfolio =
                portfolioField.getText().trim();

        try {

            StudentLinksDAO dao =
                    new StudentLinksDAO();

            boolean saved =
                    dao.saveStudentLinks(
                            username,
                            github,
                            linkedin,
                            leetcode,
                            hackerrank,
                            codechef,
                            codeforces,
                            portfolio
                    );

            if (saved) {

                JOptionPane.showMessageDialog(
                        this,
                        "Links saved successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to save links.",
                        "Save Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Database error while saving links.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}