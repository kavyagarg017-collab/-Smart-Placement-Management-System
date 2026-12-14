package placement.ui.student;

import placement.dao.StudentProjectsDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentProjectsFrame extends JFrame {

    private final String username;

    private JTextField projectNameField;
    private JTextArea descriptionArea;
    private JTextField technologiesField;
    private JTextField roleField;
    private JTextField teamSizeField;
    private JTextField githubField;
    private JTextField liveDemoField;

    private JTable projectsTable;
    private DefaultTableModel tableModel;

    private StudentProjectsDAO projectsDAO;


    // ================= CONSTRUCTOR =================

    public StudentProjectsFrame(String username) {

        this.username = username;

        projectsDAO =
                new StudentProjectsDAO();

        setTitle(
                "Projects - Smart Placement Management System"
        );

        setSize(1250, 750);

        setMinimumSize(
                new Dimension(900, 600)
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
                new JLabel("MY PROJECTS");

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        JLabel subtitleLabel =
                new JLabel(
                        "Manage your academic and personal projects"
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
                        "Project Details"
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(6, 8, 6, 8);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // Project Name

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Project Name:"),
                gbc
        );

        projectNameField =
                new JTextField();

        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                projectNameField,
                gbc);


                // Technologies

                gbc.gridx = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Technologies:"),
                gbc
        );

        technologiesField =
                new JTextField();

        gbc.gridx = 3;
        gbc.weightx = 1;

        formPanel.add(
                technologiesField,
                gbc
        );


        // Role

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Your Role:"),
                gbc
        );

        roleField =
                new JTextField();

        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                roleField,
                gbc
        );


        // Team Size

        gbc.gridx = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Team Size:"),
                gbc
        );

        teamSizeField =
                new JTextField();

        gbc.gridx = 3;
        gbc.weightx = 1;

        formPanel.add(
                teamSizeField,
                gbc
        );


        // Description

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Description:"),
                gbc
        );

        descriptionArea =
                new JTextArea(4, 20);

        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        JScrollPane descriptionScroll =
                new JScrollPane(
                        descriptionArea
                );

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1;

        formPanel.add(
                descriptionScroll,
                gbc
        );


        // GitHub

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("GitHub URL:"),
                gbc
        );

        githubField =
                new JTextField();

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1;

        formPanel.add(
                githubField,
                gbc
        );


        // Live Demo

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Live Demo URL:"),
                gbc
        );

        liveDemoField =
                new JTextField();

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1;

        formPanel.add(
                liveDemoField,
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
                new JButton("ADD PROJECT");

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
        gbc.gridy = 5;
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
                                "Project Name",
                                "Description",
                                "Technologies",
                                "Role",
                                "Team Size",
                                "GitHub",
                                "Live Demo"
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


        projectsTable =
                new JTable(tableModel);

        projectsTable.setRowHeight(30);

        projectsTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        projectsTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );


        JScrollPane tableScroll =
                new JScrollPane(
                        projectsTable
                );

        tableScroll.setBorder(
                BorderFactory.createTitledBorder(
                        "My Projects"
                )
        );


        mainPanel.add(
                tableScroll,
                BorderLayout.CENTER
        );


        // ================= ACTIONS =================

        addButton.addActionListener(
                e -> addProject()
        );

        updateButton.addActionListener(
                e -> updateProject()
        );

        deleteButton.addActionListener(
                e -> deleteProject()
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        closeButton.addActionListener(
                e -> dispose()
        );


        // ================= TABLE SELECTION =================

        projectsTable
                .getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        int row =
                                projectsTable
                                        .getSelectedRow();

                        if (row >= 0) {

                            projectNameField.setText(
                                    getValue(row, 1)
                            );

                            descriptionArea.setText(
                                    getValue(row, 2)
                            );

                            technologiesField.setText(
                                    getValue(row, 3)
                            );

                            roleField.setText(
                                    getValue(row, 4)
                            );

                            teamSizeField.setText(
                                    getValue(row, 5)
                            );

                            githubField.setText(
                                    getValue(row, 6)
                            );

                            liveDemoField.setText(
                                    getValue(row, 7)
                            );
                        }
                    }
                });


        add(mainPanel);

        loadProjects();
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

    private void loadProjects() {

        tableModel.setRowCount(0);

        List<Object[]> projects =
                projectsDAO
                        .getProjects(username);

        for (Object[] project : projects) {

            tableModel.addRow(project);
        }
    }


    // ================= VALIDATION =================

    private boolean validateFields() {

        String projectName =
                projectNameField
                        .getText()
                        .trim();

        String teamSizeText =
                teamSizeField
                        .getText()
                        .trim();


        if (projectName.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Project name is required.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        if (teamSizeText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter team size.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        try {

            int teamSize =
                    Integer.parseInt(
                            teamSizeText
                    );

            if (teamSize <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Team size must be greater than 0.",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );

                return false;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Team size must be a number.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        return true;
    }


    // ================= ADD =================

    private void addProject() {

        if (!validateFields()) {
            return;
        }


        int teamSize =
                Integer.parseInt(
                        teamSizeField
                                .getText()
                                .trim()
                );


        boolean success =
                projectsDAO.addProject(

                        username,

                        projectNameField
                                .getText()
                                .trim(),

                        descriptionArea
                                .getText()
                                .trim(),

                        technologiesField
                                .getText()
                                .trim(),

                        roleField
                                .getText()
                                .trim(),

                        teamSize,

                        githubField
                                .getText()
                                .trim(),

                        liveDemoField
                                .getText()
                                .trim()
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Project added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadProjects();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to add project.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= UPDATE =================

    private void updateProject() {

        int row =
                projectsTable
                        .getSelectedRow();


        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a project to update.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        if (!validateFields()) {
            return;
        }


        int projectId =
                Integer.parseInt(
                        getValue(row, 0)
                );


        int teamSize =
                Integer.parseInt(
                        teamSizeField
                                .getText()
                                .trim()
                );


        boolean success =
                projectsDAO.updateProject(

                        projectId,

                        projectNameField
                                .getText()
                                .trim(),

                        descriptionArea
                                .getText()
                                .trim(),

                        technologiesField
                                .getText()
                                .trim(),

                        roleField
                                .getText()
                                .trim(),

                        teamSize,

                        githubField
                                .getText()
                                .trim(),

                        liveDemoField
                                .getText()
                                .trim()
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Project updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadProjects();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to update project.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= DELETE =================

    private void deleteProject() {

        int row =
                projectsTable
                        .getSelectedRow();


        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a project to delete.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        String projectName =
                getValue(row, 1);


        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete project: "
                                + projectName
                                + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (choice != JOptionPane.YES_OPTION) {
            return;
        }


        int projectId =
                Integer.parseInt(
                        getValue(row, 0)
                );


        boolean success =
                projectsDAO.deleteProject(
                        projectId
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Project deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadProjects();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to delete project.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= CLEAR =================

    private void clearFields() {

        projectNameField.setText("");
        descriptionArea.setText("");
        technologiesField.setText("");
        roleField.setText("");
        teamSizeField.setText("");
        githubField.setText("");
        liveDemoField.setText("");

        projectsTable.clearSelection();
    }
}