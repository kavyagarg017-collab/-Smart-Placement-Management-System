package placement.ui.placement;

import placement.dao.PlacementStudentDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PlacementStudentsFrame extends JFrame {

    private JTextField searchField;
    private JComboBox<String> departmentCombo;
    private JTextField batchField;
    private JTextField minCgpaField;

    private JTable studentTable;
    private DefaultTableModel tableModel;

    private final PlacementStudentDAO studentDAO =
            new PlacementStudentDAO();

    private final String username;


    public PlacementStudentsFrame(String username) {

        this.username = username;

        setTitle("Student Management - Placement Cell");

        setSize(1400, 800);
        setMinimumSize(new Dimension(1000, 650));

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setResizable(true);

        buildUI();

        loadDepartments();
        loadStudents();
    }


    // =========================================================
    // BUILD UI
    // =========================================================

    private void buildUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // -----------------------------------------------------
        // HEADER
        // -----------------------------------------------------

        JPanel headerPanel = new JPanel(new BorderLayout());

        JLabel titleLabel =
                new JLabel("STUDENT MANAGEMENT");

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        JLabel subtitleLabel =
                new JLabel("View, search and manage student records");

        subtitleLabel.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(
                new BoxLayout(titlePanel, BoxLayout.Y_AXIS)
        );

        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitleLabel);

        headerPanel.add(titlePanel, BorderLayout.WEST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);


        // -----------------------------------------------------
        // FILTER PANEL
        // -----------------------------------------------------

        JPanel filterPanel = new JPanel(
                new GridBagLayout()
        );

        filterPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Search & Filters"
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets = new Insets(7, 7, 7, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;


        // Search

        gbc.gridx = 0;
        gbc.gridy = 0;

        filterPanel.add(
                new JLabel("Search:"),
                gbc
        );

        searchField = new JTextField(18);

        gbc.gridx = 1;
        gbc.weightx = 1;

        filterPanel.add(searchField, gbc);


        // Department

        gbc.gridx = 2;
        gbc.weightx = 0;

        filterPanel.add(
                new JLabel("Department:"),
                gbc
        );

        departmentCombo =
                new JComboBox<>();

        departmentCombo.addItem(
                "ALL DEPARTMENTS"
        );

        gbc.gridx = 3;

        filterPanel.add(
                departmentCombo,
                gbc
        );


        // Batch

        gbc.gridx = 4;

        filterPanel.add(
                new JLabel("Batch:"),
                gbc
        );

        batchField =
                new JTextField(8);

        gbc.gridx = 5;

        filterPanel.add(
                batchField,
                gbc
        );


        // Minimum CGPA

        gbc.gridx = 6;

        filterPanel.add(
                new JLabel("Min CGPA:"),
                gbc
        );

        minCgpaField =
                new JTextField(6);

        gbc.gridx = 7;

        filterPanel.add(
                minCgpaField,
                gbc
        );


        // Filter button

        JButton filterButton =
                new JButton("SEARCH");

        filterButton.addActionListener(
                e -> loadStudents()
        );

        gbc.gridx = 8;

        filterPanel.add(
                filterButton,
                gbc
        );


        // Reset button

        JButton resetButton =
                new JButton("RESET");

        resetButton.addActionListener(e -> {

            searchField.setText("");
            batchField.setText("");
            minCgpaField.setText("");

            if (departmentCombo.getItemCount() > 0) {
                departmentCombo.setSelectedIndex(0);
            }

            loadStudents();
        });

        gbc.gridx = 9;

        filterPanel.add(
                resetButton,
                gbc
        );


        JPanel topPanel =
                new JPanel(new BorderLayout(0, 10));

        topPanel.add(
                filterPanel,
                BorderLayout.CENTER
        );

        mainPanel.add(
                topPanel,
                BorderLayout.NORTH
        );


        // -----------------------------------------------------
        // TABLE
        // -----------------------------------------------------

        String[] columns = {
                "ID",
                "Registration No.",
                "Name",
                "Email",
                "Phone",
                "Department",
                "Section",
                "Batch",
                "10th %",
                "12th %",
                "CGPA",
                "Active BL",
                "Total BL"
        };


        tableModel =
                new DefaultTableModel(columns, 0) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };


        studentTable =
                new JTable(tableModel);

        studentTable.setRowHeight(28);
        studentTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );

        studentTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        // Double click

        studentTable.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            java.awt.event.MouseEvent e
                    ) {

                        if (e.getClickCount() == 2
                                && SwingUtilities.isLeftMouseButton(e)) {

                            viewSelectedStudent();
                        }
                    }
                }
        );


        JScrollPane tableScroll =
                new JScrollPane(studentTable);

        tableScroll.setBorder(
                BorderFactory.createTitledBorder(
                        "Student Records"
                )
        );

        mainPanel.add(
                tableScroll,
                BorderLayout.CENTER
        );


        // -----------------------------------------------------
        // BOTTOM BUTTONS
        // -----------------------------------------------------

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                10,
                                5
                        )
                );


        JButton viewButton =
                new JButton("VIEW FULL DETAILS");

        viewButton.addActionListener(
                e -> viewSelectedStudent()
        );


        JButton addButton =
                new JButton("ADD STUDENT");

        addButton.addActionListener(e -> {

            new placement.ui.login.StudentRegistrationFrame()
                    .setVisible(true);

        });


        JButton deleteButton =
                new JButton("DELETE STUDENT");

        deleteButton.addActionListener(
                e -> deleteSelectedStudent()
        );


        JButton refreshButton =
                new JButton("REFRESH");

        refreshButton.addActionListener(
                e -> loadStudents()
        );


        JButton closeButton =
                new JButton("CLOSE");

        closeButton.addActionListener(
                e -> dispose()
        );


        bottomPanel.add(addButton);
        bottomPanel.add(viewButton);
        bottomPanel.add(deleteButton);
        bottomPanel.add(refreshButton);
        bottomPanel.add(closeButton);


        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        setContentPane(mainPanel);
    }


    // =========================================================
    // LOAD DEPARTMENTS
    // =========================================================

    private void loadDepartments() {

        List<String> departments =
                studentDAO.getDepartments();

        for (String department : departments) {

            departmentCombo.addItem(department);
        }
    }


    // =========================================================
    // LOAD STUDENTS
    // =========================================================

    private void loadStudents() {

        tableModel.setRowCount(0);

        String search =
                searchField.getText();

        String department =
                (String) departmentCombo.getSelectedItem();

        String batch =
                batchField.getText();

        String minCgpa =
                minCgpaField.getText();


        List<Object[]> students =
                studentDAO.getStudents(
                        search,
                        department,
                        batch,
                        minCgpa
                );


        for (Object[] student : students) {

            tableModel.addRow(student);
        }


        if (students.isEmpty()) {

            // No popup here because it becomes annoying
            // when the user is typing filters.
        }
    }


    // =========================================================
    // VIEW STUDENT
    // =========================================================

    private void viewSelectedStudent() {

        int selectedRow =
                studentTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student first.",
                    "No Student Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        int studentId =
                ((Number) tableModel.getValueAt(
                        selectedRow,
                        0
                )).intValue();


        new StudentDetailsDialog(
                this,
                studentId
        ).setVisible(true);
    }


    // =========================================================
    // DELETE STUDENT
    // =========================================================

    private void deleteSelectedStudent() {

        int selectedRow =
                studentTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student first.",
                    "No Student Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        int studentId =
                ((Number) tableModel.getValueAt(
                        selectedRow,
                        0
                )).intValue();


        String studentName =
                String.valueOf(
                        tableModel.getValueAt(
                                selectedRow,
                                2
                        )
                );


        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete\n\n"
                                + studentName
                                + "\n\n"
                                + "This will also remove the student's "
                                + "skills, projects, certificates, "
                                + "achievements and links.",
                        "Confirm Student Deletion",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );


        if (choice != JOptionPane.YES_OPTION) {
            return;
        }


        boolean deleted =
                studentDAO.deleteStudent(studentId);


        if (deleted) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student deleted successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadStudents();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to delete the student.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =========================================================
    // STUDENT DETAILS DIALOG
    // =========================================================

    private class StudentDetailsDialog
            extends JDialog {

        private final int studentId;

        public StudentDetailsDialog(
                Frame parent,
                int studentId
        ) {

            super(
                    parent,
                    "Complete Student Details",
                    true
            );

            this.studentId = studentId;

            setSize(900, 700);
            setMinimumSize(
                    new Dimension(700, 550)
            );

            setLocationRelativeTo(parent);

            buildDetailsUI();
        }


        private void buildDetailsUI() {

            JPanel mainPanel =
                    new JPanel(new BorderLayout(10, 10));

            mainPanel.setBorder(
                    new EmptyBorder(
                            15,
                            15,
                            15,
                            15
                    )
            );


            Object[] student =
                    studentDAO.getStudentDetails(
                            studentId
                    );


            if (student == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student details could not be found."
                );

                dispose();
                return;
            }


            // -------------------------------------------------
            // PROFILE TAB
            // -------------------------------------------------

            JPanel profilePanel =
                    new JPanel(
                            new GridLayout(
                                    0,
                                    2,
                                    10,
                                    10
                            )
                    );

            profilePanel.setBorder(
                    new EmptyBorder(15, 15, 15, 15)
            );


            addProfileRow(
                    profilePanel,
                    "Student ID",
                    student[0]
            );

            addProfileRow(
                    profilePanel,
                    "Registration Number",
                    student[2]
            );

            addProfileRow(
                    profilePanel,
                    "Name",
                    student[3]
            );

            addProfileRow(
                    profilePanel,
                    "Email",
                    student[4]
            );

            addProfileRow(
                    profilePanel,
                    "Phone",
                    student[5]
            );

            addProfileRow(
                    profilePanel,
                    "Department",
                    student[6]
            );

            addProfileRow(
                    profilePanel,
                    "Section",
                    student[7]
            );

            addProfileRow(
                    profilePanel,
                    "Batch Year",
                    student[8]
            );

            addProfileRow(
                    profilePanel,
                    "10th Percentage",
                    student[9]
            );

            addProfileRow(
                    profilePanel,
                    "12th Percentage",
                    student[10]
            );

            addProfileRow(
                    profilePanel,
                    "CGPA",
                    student[11]
            );

            addProfileRow(
                    profilePanel,
                    "Active Backlogs",
                    student[12]
            );

            addProfileRow(
                    profilePanel,
                    "Total Backlogs",
                    student[13]
            );


            JTabbedPane tabs =
                    new JTabbedPane();

            tabs.addTab(
                    "PROFILE",
                    new JScrollPane(profilePanel)
            );


            // -------------------------------------------------
            // LINKS
            // -------------------------------------------------

            JTextArea linksArea =
                    createTextArea();

            List<String[]> links =
                    studentDAO.getStudentLinks(
                            studentId
                    );


            if (links.isEmpty()) {

                linksArea.setText(
                        "No developer links provided."
                );

            } else {

                for (String[] link : links) {

                    linksArea.append(
                            link[0]
                                    + " : "
                                    + link[1]
                                    + "\n\n"
                    );
                }
            }


            tabs.addTab(
                    "DEVELOPER LINKS",
                    new JScrollPane(linksArea)
            );


            // -------------------------------------------------
            // SKILLS
            // -------------------------------------------------

            JTextArea skillsArea =
                    createTextArea();

            List<String[]> skills =
                    studentDAO.getSkills(
                            studentId
                    );


            if (skills.isEmpty()) {

                skillsArea.setText(
                        "No skills provided."
                );

            } else {

                for (String[] skill : skills) {

                    skillsArea.append(
                            "Skill: "
                                    + skill[0]
                                    + "\n"
                                    + "Level: "
                                    + skill[1]
                                    + "\n\n"
                    );
                }
            }


            tabs.addTab(
                    "SKILLS",
                    new JScrollPane(skillsArea)
            );


            // -------------------------------------------------
            // PROJECTS
            // -------------------------------------------------

            JTextArea projectsArea =
                    createTextArea();

            List<String[]> projects =
                    studentDAO.getProjects(
                            studentId
                    );


            if (projects.isEmpty()) {

                projectsArea.setText(
                        "No projects provided."
                );

            } else {

                for (String[] project : projects) {

                    projectsArea.append(
                            "PROJECT: "
                                    + project[0]
                                    + "\n\n"
                                    + "Description: "
                                    + project[1]
                                    + "\n"
                                    + "Technologies: "
                                    + project[2]
                                    + "\n"
                                    + "Role: "
                                    + project[3]
                                    + "\n"
                                    + "Team Size: "
                                    + project[4]
                                    + "\n"
                                    + "GitHub: "
                                    + project[5]
                                    + "\n"
                                    + "Live Demo: "
                                    + project[6]
                                    + "\n"
                                    + "\n-------------------------\n\n"
                    );
                }
            }


            tabs.addTab(
                    "PROJECTS",
                    new JScrollPane(projectsArea)
            );


            // -------------------------------------------------
            // CERTIFICATES
            // -------------------------------------------------

            JTextArea certificatesArea =
                    createTextArea();

            List<String[]> certificates =
                    studentDAO.getCertificates(
                            studentId
                    );


            if (certificates.isEmpty()) {

                certificatesArea.setText(
                        "No certificates provided."
                );

            } else {

                for (String[] certificate :
                        certificates) {

                    certificatesArea.append(
                            "Certificate: "
                                    + certificate[0]
                                    + "\n"
                                    + "Platform: "
                                    + certificate[1]
                                    + "\n"
                                    + "Issuer: "
                                    + certificate[2]
                                    + "\n"
                                    + "Issue Date: "
                                    + certificate[3]
                                    + "\n"
                                    + "Credential ID: "
                                    + certificate[4]
                                    + "\n"
                                    + "URL: "
                                    + certificate[5]
                                    + "\n"
                                    + "\n-------------------------\n\n"
                    );
                }
            }


            tabs.addTab(
                    "CERTIFICATES",
                    new JScrollPane(
                            certificatesArea
                    )
            );


            // -------------------------------------------------
            // ACHIEVEMENTS
            // -------------------------------------------------

            JTextArea achievementsArea =
                    createTextArea();

            List<String[]> achievements =
                    studentDAO.getAchievements(
                            studentId
                    );


            if (achievements.isEmpty()) {

                achievementsArea.setText(
                        "No achievements provided."
                );

            } else {

                for (String[] achievement :
                        achievements) {

                    achievementsArea.append(
                            "Type: "
                                    + achievement[0]
                                    + "\n"
                                    + "Title: "
                                    + achievement[1]
                                    + "\n"
                                    + "Organizer: "
                                    + achievement[2]
                                    + "\n"
                                    + "Date: "
                                    + achievement[3]
                                    + "\n"
                                    + "Position: "
                                    + achievement[4]
                                    + "\n"
                                    + "Description: "
                                    + achievement[5]
                                    + "\n"
                                    + "\n-------------------------\n\n"
                    );
                }
            }


            tabs.addTab(
                    "ACHIEVEMENTS",
                    new JScrollPane(
                            achievementsArea
                    )
            );


            mainPanel.add(
                    tabs,
                    BorderLayout.CENTER
            );


            JButton closeButton =
                    new JButton("CLOSE");

            closeButton.addActionListener(
                    e -> dispose()
            );


            JPanel bottomPanel =
                    new JPanel(
                            new FlowLayout(
                                    FlowLayout.RIGHT
                            )
                    );

            bottomPanel.add(closeButton);


            mainPanel.add(
                    bottomPanel,
                    BorderLayout.SOUTH
            );


            setContentPane(mainPanel);
        }


        private void addProfileRow(
                JPanel panel,
                String label,
                Object value
        ) {

            JLabel labelComponent =
                    new JLabel(label + ":");

            labelComponent.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            14
                    )
            );

            JLabel valueComponent =
                    new JLabel(
                            value == null
                                    ? "Not Provided"
                                    : String.valueOf(value)
                    );

            panel.add(labelComponent);
            panel.add(valueComponent);
        }


        private JTextArea createTextArea() {

            JTextArea area =
                    new JTextArea();

            area.setEditable(false);
            area.setLineWrap(true);
            area.setWrapStyleWord(true);

            area.setFont(
                    new Font(
                            "Arial",
                            Font.PLAIN,
                            14
                    )
            );

            area.setBorder(
                    new EmptyBorder(
                            15,
                            15,
                            15,
                            15
                    )
            );

            return area;
        }
    }
}