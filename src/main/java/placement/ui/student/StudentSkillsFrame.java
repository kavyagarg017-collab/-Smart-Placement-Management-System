package placement.ui.student;

import placement.dao.StudentSkillsDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentSkillsFrame extends JFrame {

    private final String username;

    private JTextField skillNameField;
    private JComboBox<String> skillLevelCombo;

    private JTable skillsTable;
    private DefaultTableModel tableModel;

    private StudentSkillsDAO skillsDAO;


    // ================= CONSTRUCTOR =================

    public StudentSkillsFrame(String username) {

        this.username = username;

        skillsDAO = new StudentSkillsDAO();

        setTitle(
                "My Skills - Smart Placement Management System"
        );

        setSize(850, 600);

        setMinimumSize(
                new Dimension(700, 500)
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
                new JLabel("MY SKILLS");

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        JLabel subtitleLabel =
                new JLabel(
                        "Add and manage your technical skills"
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


        // ================= INPUT PANEL =================

        JPanel inputPanel =
                new JPanel(
                        new GridBagLayout()
                );

        inputPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Add / Edit Skill"
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(8, 8, 8, 8);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // Skill name

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        inputPanel.add(
                new JLabel("Skill Name:"),
                gbc
        );


        skillNameField =
                new JTextField();

        gbc.gridx = 1;
        gbc.weightx = 1;

        inputPanel.add(
                skillNameField,
                gbc
        );


        // Skill level

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        inputPanel.add(
                new JLabel("Skill Level:"),
                gbc
        );


        skillLevelCombo =
                new JComboBox<>(
                        new String[]{
                                "Beginner",
                                "Intermediate",
                                "Advanced"
                        }
                );

        gbc.gridx = 1;
        gbc.weightx = 1;

        inputPanel.add(
                skillLevelCombo,
                gbc
        );


        // Buttons

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT
                        )
                );

        JButton addButton =
                new JButton("ADD SKILL");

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
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1;

        inputPanel.add(
                buttonPanel,
                gbc
        );


        mainPanel.add(
                inputPanel,
                BorderLayout.NORTH
        );


        // ================= TABLE =================

        tableModel =
                new DefaultTableModel(
                        new Object[]{
                                "Skill ID",
                                "Skill Name",
                                "Skill Level"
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


        skillsTable =
                new JTable(tableModel);

        skillsTable.setRowHeight(30);

        skillsTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        JScrollPane scrollPane =
                new JScrollPane(skillsTable);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder(
                        "Your Skills"
                )
        );


        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // ================= BUTTON ACTIONS =================

        addButton.addActionListener(
                e -> addSkill()
        );

        updateButton.addActionListener(
                e -> updateSkill()
        );

        deleteButton.addActionListener(
                e -> deleteSkill()
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        closeButton.addActionListener(
                e -> dispose()
        );


        // ================= TABLE SELECTION =================

        skillsTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        int selectedRow =
                                skillsTable.getSelectedRow();

                        if (selectedRow >= 0) {

                            String skillName =
                                    tableModel
                                            .getValueAt(
                                                    selectedRow,
                                                    1
                                            )
                                            .toString();

                            String skillLevel =
                                    tableModel
                                            .getValueAt(
                                                    selectedRow,
                                                    2
                                            )
                                            .toString();

                            skillNameField.setText(
                                    skillName
                            );

                            skillLevelCombo.setSelectedItem(
                                    skillLevel
                            );
                        }
                    }
                });


        add(mainPanel);


        // Load existing skills

        loadSkills();
    }


    // ================= LOAD SKILLS =================

    private void loadSkills() {

        tableModel.setRowCount(0);

        List<Object[]> skills =
                skillsDAO.getSkills(username);

        for (Object[] skill : skills) {

            tableModel.addRow(skill);
        }
    }


    // ================= ADD SKILL =================

    private void addSkill() {

        String skillName =
                skillNameField
                        .getText()
                        .trim();

        String skillLevel =
                skillLevelCombo
                        .getSelectedItem()
                        .toString();


        if (skillName.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a skill name.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        boolean success =
                skillsDAO.addSkill(
                        username,
                        skillName,
                        skillLevel
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Skill added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadSkills();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "This skill already exists or could not be added.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= UPDATE SKILL =================

    private void updateSkill() {

        int selectedRow =
                skillsTable.getSelectedRow();


        if (selectedRow < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a skill to update.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        String skillName =
                skillNameField
                        .getText()
                        .trim();

        String skillLevel =
                skillLevelCombo
                        .getSelectedItem()
                        .toString();


        if (skillName.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Skill name cannot be empty.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        int skillId =
                Integer.parseInt(
                        tableModel
                                .getValueAt(
                                        selectedRow,
                                        0
                                )
                                .toString()
                );


        boolean success =
                skillsDAO.updateSkill(
                        skillId,
                        skillName,
                        skillLevel
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Skill updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadSkills();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to update skill.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= DELETE SKILL =================

    private void deleteSkill() {

        int selectedRow =
                skillsTable.getSelectedRow();


        if (selectedRow < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a skill to delete.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        int skillId =
                Integer.parseInt(
                        tableModel
                                .getValueAt(
                                        selectedRow,
                                        0
                                )
                                .toString()
                );


        String skillName =
                tableModel
                        .getValueAt(
                                selectedRow,
                                1
                        )
                        .toString();


        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete skill: "
                                + skillName
                                + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (choice != JOptionPane.YES_OPTION) {
            return;
        }


        boolean success =
                skillsDAO.deleteSkill(skillId);


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Skill deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadSkills();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to delete skill.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= CLEAR =================

    private void clearFields() {

        skillNameField.setText("");

        skillLevelCombo.setSelectedIndex(0);

        skillsTable.clearSelection();
    }
}