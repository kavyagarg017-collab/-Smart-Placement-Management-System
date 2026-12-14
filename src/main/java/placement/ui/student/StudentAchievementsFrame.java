package placement.ui.student;

import placement.dao.StudentAchievementsDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentAchievementsFrame extends JFrame {

    private final String username;

    private JComboBox<String> typeCombo;
    private JTextField titleField;
    private JTextField organizerField;
    private JTextField dateField;
    private JTextField positionField;
    private JTextArea descriptionArea;

    private JTable achievementsTable;
    private DefaultTableModel tableModel;

    private StudentAchievementsDAO achievementsDAO;


    // ================= CONSTRUCTOR =================

    public StudentAchievementsFrame(String username) {

        this.username = username;

        achievementsDAO =
                new StudentAchievementsDAO();

        setTitle(
                "Achievements - Smart Placement Management System"
        );

        setSize(1200, 720);

        setMinimumSize(
                new Dimension(850, 550)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(true);


        // ================= MAIN PANEL =================

        JPanel mainPanel =
                new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );


        // ================= HEADER =================

        JLabel titleLabel =
                new JLabel("ACHIEVEMENTS & HACKATHONS");

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        27
                )
        );

        JLabel subtitleLabel =
                new JLabel(
                        "Record hackathons, competitions and achievements"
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


        // ================= FORM =================

        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );

        formPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Achievement Details"
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(6, 8, 6, 8);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // Type

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Type:"),
                gbc
        );


        typeCombo =
                new JComboBox<>(
                        new String[]{
                                "Hackathon",
                                "Competition",
                                "Academic",
                                "Workshop",
                                "Sports",
                                "Other"
                        }
                );

        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                typeCombo,
                gbc
        );


        // Title

        gbc.gridx = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Title:"),
                gbc
        );


        titleField =
                new JTextField();

        gbc.gridx = 3;
        gbc.weightx = 1;

        formPanel.add(
                titleField,
                gbc
        );


        // Organizer

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Organizer:"),
                gbc
        );


        organizerField =
                new JTextField();

        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                organizerField,
                gbc
        );


        // Date

        gbc.gridx = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Date:"),
                gbc
        );


        dateField =
                new JTextField();

        dateField.setToolTipText(
                "Format: YYYY-MM-DD"
        );

        gbc.gridx = 3;
        gbc.weightx = 1;

        formPanel.add(
                dateField,
                gbc
        );


        // Position

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Position / Result:"),
                gbc
        );


        positionField =
                new JTextField();

        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                positionField,
                gbc
        );


        // Description

        gbc.gridx = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Description:"),
                gbc
        );


        descriptionArea =
                new JTextArea(3, 20);

        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        JScrollPane descriptionScroll =
                new JScrollPane(
                        descriptionArea
                );

        gbc.gridx = 3;
        gbc.weightx = 1;

        formPanel.add(
                descriptionScroll,
                gbc
        );


        // ================= BUTTONS =================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT
                        )
                );

        JButton addButton =
                new JButton("ADD");

        JButton updateButton =
                new JButton("UPDATE");

        JButton deleteButton =
                new JButton("DELETE");

        JButton clearButton =
                new JButton("CLEAR");

        JButton closeButton =
                new JButton("CLOSE");


        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(closeButton);


        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 4;
        gbc.weightx = 1;

        formPanel.add(
                buttonPanel,
                gbc
        );


        mainPanel.add(
                formPanel,
                BorderLayout.NORTH
        );


        // ================= TABLE =================

        tableModel =
                new DefaultTableModel(
                        new Object[]{
                                "ID",
                                "Type",
                                "Title",
                                "Organizer",
                                "Date",
                                "Position",
                                "Description"
                        },
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };


        achievementsTable =
                new JTable(tableModel);

        achievementsTable.setRowHeight(30);

        achievementsTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        achievementsTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );


        JScrollPane tableScroll =
                new JScrollPane(
                        achievementsTable
                );

        tableScroll.setBorder(
                BorderFactory.createTitledBorder(
                        "My Achievements"
                )
        );


        mainPanel.add(
                tableScroll,
                BorderLayout.CENTER
        );


        // ================= BUTTON ACTIONS =================

        addButton.addActionListener(
                e -> addAchievement()
        );

        updateButton.addActionListener(
                e -> updateAchievement()
        );

        deleteButton.addActionListener(
                e -> deleteAchievement()
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        closeButton.addActionListener(
                e -> dispose()
        );


        // ================= TABLE SELECTION =================

        achievementsTable
                .getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        int row =
                                achievementsTable
                                        .getSelectedRow();

                        if (row >= 0) {

                            typeCombo.setSelectedItem(
                                    getValue(row, 1)
                            );

                            titleField.setText(
                                    getValue(row, 2)
                            );

                            organizerField.setText(
                                    getValue(row, 3)
                            );

                            dateField.setText(
                                    getValue(row, 4)
                            );

                            positionField.setText(
                                    getValue(row, 5)
                            );

                            descriptionArea.setText(
                                    getValue(row, 6)
                            );
                        }
                    }
                });


        add(mainPanel);

        loadAchievements();
    }


    // ================= GET VALUE =================

    private String getValue(
            int row,
            int column) {

        Object value =
                tableModel.getValueAt(
                        row,
                        column
                );

        return value == null
                ? ""
                : value.toString();
    }


    // ================= LOAD =================

    private void loadAchievements() {

        tableModel.setRowCount(0);

        List<Object[]> achievements =
                achievementsDAO
                        .getAchievements(username);

        for (Object[] achievement :
                achievements) {

            tableModel.addRow(
                    achievement
            );
        }
    }


    // ================= VALIDATION =================

    private boolean validateFields() {

        String title =
                titleField
                        .getText()
                        .trim();

        String date =
                dateField
                        .getText()
                        .trim();


        if (title.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Title is required.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        if (!date.isEmpty()) {

            try {

                java.sql.Date.valueOf(date);

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Date must be in YYYY-MM-DD format.",
                        "Invalid Date",
                        JOptionPane.WARNING_MESSAGE
                );

                return false;
            }
        }

        return true;
    }


    // ================= ADD =================

    private void addAchievement() {

        if (!validateFields()) {
            return;
        }


        boolean success =
                achievementsDAO.addAchievement(

                        username,

                        typeCombo
                                .getSelectedItem()
                                .toString(),

                        titleField
                                .getText()
                                .trim(),

                        organizerField
                                .getText()
                                .trim(),

                        dateField
                                .getText()
                                .trim(),

                        positionField
                                .getText()
                                .trim(),

                        descriptionArea
                                .getText()
                                .trim()
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Achievement added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadAchievements();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to add achievement.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= UPDATE =================

    private void updateAchievement() {

        int row =
                achievementsTable
                        .getSelectedRow();


        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an achievement to update.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        if (!validateFields()) {
            return;
        }


        int achievementId =
                Integer.parseInt(
                        getValue(row, 0)
                );


        boolean success =
                achievementsDAO.updateAchievement(

                        achievementId,

                        typeCombo
                                .getSelectedItem()
                                .toString(),

                        titleField
                                .getText()
                                .trim(),

                        organizerField
                                .getText()
                                .trim(),

                        dateField
                                .getText()
                                .trim(),

                        positionField
                                .getText()
                                .trim(),

                        descriptionArea
                                .getText()
                                .trim()
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Achievement updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadAchievements();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to update achievement.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= DELETE =================

    private void deleteAchievement() {

        int row =
                achievementsTable
                        .getSelectedRow();


        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an achievement to delete.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        String title =
                getValue(row, 2);


        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete achievement: "
                                + title
                                + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (choice != JOptionPane.YES_OPTION) {
            return;
        }


        int achievementId =
                Integer.parseInt(
                        getValue(row, 0)
                );


        boolean success =
                achievementsDAO.deleteAchievement(
                        achievementId
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Achievement deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadAchievements();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to delete achievement.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= CLEAR =================

    private void clearFields() {

        typeCombo.setSelectedIndex(0);
        titleField.setText("");
        organizerField.setText("");
        dateField.setText("");
        positionField.setText("");
        descriptionArea.setText("");

        achievementsTable.clearSelection();
    }
}