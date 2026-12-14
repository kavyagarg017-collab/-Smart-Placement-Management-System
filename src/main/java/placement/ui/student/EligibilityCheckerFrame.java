package placement.ui.student;

import placement.dao.EligibilityDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EligibilityCheckerFrame extends JFrame {

    private JComboBox<String> companyComboBox;

    private JTable resultTable;

    private DefaultTableModel tableModel;

    private JLabel overallResultLabel;

    private final EligibilityDAO eligibilityDAO =
            new EligibilityDAO();

    private final String username;


    public EligibilityCheckerFrame(String username) {

        this.username = username;

        setTitle(
                "Smart Eligibility Checker - Smart Placement Management System"
        );

        setSize(1000, 700);

        setMinimumSize(
                new Dimension(800, 600)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(true);

        createUI();

        loadCompanies();
    }


    private void createUI() {

        setLayout(
                new BorderLayout(10, 10)
        );


        // ==========================================
        // HEADER
        // ==========================================

        JPanel headerPanel =
                new JPanel(new BorderLayout());

        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 20, 10, 20
                )
        );

        JLabel titleLabel =
                new JLabel(
                        "SMART ELIGIBILITY CHECKER"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        headerPanel.add(
                titleLabel,
                BorderLayout.WEST
        );

        add(
                headerPanel,
                BorderLayout.NORTH
        );


        // ==========================================
        // COMPANY SELECTION
        // ==========================================

        JPanel selectionPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                15,
                                10
                        )
                );

        selectionPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "SELECT COMPANY"
                )
        );

        JLabel companyLabel =
                new JLabel("Company / Job:");

        companyComboBox =
                new JComboBox<>();

        companyComboBox.setPreferredSize(
                new Dimension(350, 35)
        );

        JButton checkButton =
                new JButton("CHECK ELIGIBILITY");

        selectionPanel.add(companyLabel);

        selectionPanel.add(
                companyComboBox
        );

        selectionPanel.add(
                checkButton
        );


        // ==========================================
        // RESULT TABLE
        // ==========================================

        String[] columns = {

                "Criteria",
                "Required",
                "Student Value",
                "Result",
                "Reason"
        };

        tableModel =
                new DefaultTableModel(
                        columns,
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

        resultTable =
                new JTable(tableModel);

        resultTable.setRowHeight(32);

        resultTable.getTableHeader()
                .setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                13
                        )
                );

        resultTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_LAST_COLUMN
        );


        JScrollPane tableScrollPane =
                new JScrollPane(
                        resultTable
                );


        // ==========================================
        // OVERALL RESULT
        // ==========================================

        overallResultLabel =
                new JLabel(
                        "Select a company and click CHECK ELIGIBILITY"
                );

        overallResultLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        overallResultLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        JPanel resultPanel =
                new JPanel(
                        new BorderLayout(10, 10)
                );

        resultPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 15, 15, 15
                )
        );

        resultPanel.add(
                selectionPanel,
                BorderLayout.NORTH
        );

        resultPanel.add(
                tableScrollPane,
                BorderLayout.CENTER
        );

        resultPanel.add(
                overallResultLabel,
                BorderLayout.SOUTH
        );


        add(
                resultPanel,
                BorderLayout.CENTER
        );


        // ==========================================
        // CLOSE BUTTON
        // ==========================================

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );

        JButton closeButton =
                new JButton("CLOSE");

        bottomPanel.add(closeButton);

        add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        // ==========================================
        // EVENTS
        // ==========================================

        checkButton.addActionListener(
                e -> checkEligibility()
        );

        closeButton.addActionListener(
                e -> dispose()
        );
    }


    // ==========================================
    // LOAD COMPANIES
    // ==========================================

    private void loadCompanies() {

        companyComboBox.removeAllItems();

        List<Object[]> requirements =
                eligibilityDAO.getCompanyRequirements();

        for (Object[] requirement : requirements) {

            String company =
                    String.valueOf(requirement[2]);

            String role =
                    String.valueOf(requirement[3]);

            companyComboBox.addItem(
                    company + " - " + role
            );
        }
    }


    // ==========================================
    // CHECK ELIGIBILITY
    // ==========================================

    private void checkEligibility() {

        int selectedIndex =
                companyComboBox.getSelectedIndex();

        if (selectedIndex == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a company.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        List<Object[]> requirements =
                eligibilityDAO.getCompanyRequirements();

        if (selectedIndex >= requirements.size()) {
            return;
        }

        Object[] requirement =
                requirements.get(selectedIndex);


        Object[] student =
                eligibilityDAO.getStudentDetails(username);

        if (student == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student profile not found.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }


        String department =
                student[1] == null
                        ? ""
                        : student[1].toString();

        int graduationYear =
                student[2] == null
                        ? 0
                        : ((Number) student[2]).intValue();

        double tenth =
                ((Number) student[3]).doubleValue();

        double twelfth =
                ((Number) student[4]).doubleValue();

        double cgpa =
                ((Number) student[5]).doubleValue();

        int activeBacklogs =
                ((Number) student[6]).intValue();

        int totalBacklogs =
                ((Number) student[7]).intValue();


        double minCGPA =
                ((Number) requirement[4])
                        .doubleValue();

        double minTenth =
                ((Number) requirement[5])
                        .doubleValue();

        double minTwelfth =
                ((Number) requirement[6])
                        .doubleValue();

        int maxActiveBacklogs =
                ((Number) requirement[7])
                        .intValue();

        int maxTotalBacklogs =
                ((Number) requirement[8])
                        .intValue();


        String graduationYearRequired =
                requirement[9] == null
                        ? "Any"
                        : requirement[9].toString();


        String eligibleDepartments =
                requirement[10] == null
                        ? ""
                        : requirement[10].toString();


        String requiredSkills =
                requirement[11] == null
                        ? ""
                        : requirement[11].toString();


        tableModel.setRowCount(0);


        boolean cgpaPass =
                cgpa >= minCGPA;

        boolean tenthPass =
                tenth >= minTenth;

        boolean twelfthPass =
                twelfth >= minTwelfth;

        boolean activeBacklogPass =
                activeBacklogs <= maxActiveBacklogs;

        boolean totalBacklogPass =
                totalBacklogs <= maxTotalBacklogs;

        boolean departmentPass =
                checkDepartment(
                        department,
                        eligibleDepartments
                );

        boolean graduationPass =
                checkGraduationYear(
                        graduationYear,
                        graduationYearRequired
                );

        List<String> studentSkills =
                eligibilityDAO.getStudentSkills(
                        username
                );

        boolean skillPass =
                checkSkills(
                        studentSkills,
                        requiredSkills
                );


        addResult(
                "CGPA",
                String.valueOf(minCGPA),
                String.valueOf(cgpa),
                cgpaPass,
                cgpaPass
                        ? "CGPA requirement satisfied"
                        : "CGPA is below required minimum"
        );


        addResult(
                "10th Percentage",
                String.valueOf(minTenth) + "%",
                String.valueOf(tenth) + "%",
                tenthPass,
                tenthPass
                        ? "10th percentage requirement satisfied"
                        : "10th percentage is below requirement"
        );


        addResult(
                "12th Percentage",
                String.valueOf(minTwelfth) + "%",
                String.valueOf(twelfth) + "%",
                twelfthPass,
                twelfthPass
                        ? "12th percentage requirement satisfied"
                        : "12th percentage is below requirement"
        );


        addResult(
                "Active Backlogs",
                "Maximum " + maxActiveBacklogs,
                String.valueOf(activeBacklogs),
                activeBacklogPass,
                activeBacklogPass
                        ? "Active backlog requirement satisfied"
                        : "Too many active backlogs"
        );


        addResult(
                "Total Backlogs",
                "Maximum " + maxTotalBacklogs,
                String.valueOf(totalBacklogs),
                totalBacklogPass,
                totalBacklogPass
                        ? "Total backlog requirement satisfied"
                        : "Total backlogs exceed company limit"
        );


        addResult(
                "Department",
                eligibleDepartments.isEmpty()
                        ? "All Departments"
                        : eligibleDepartments,
                department,
                departmentPass,
                departmentPass
                        ? "Department is eligible"
                        : "Department is not eligible"
        );


        addResult(
                "Graduation Year",
                graduationYearRequired,
                String.valueOf(graduationYear),
                graduationPass,
                graduationPass
                        ? "Graduation year requirement satisfied"
                        : "Graduation year does not match"
        );


        addResult(
                "Required Skills",
                requiredSkills.isEmpty()
                        ? "No specific skills"
                        : requiredSkills,
                studentSkills.toString(),
                skillPass,
                skillPass
                        ? "Required skills are available"
                        : "One or more required skills are missing"
        );


        boolean overallEligible =
                cgpaPass
                        && tenthPass
                        && twelfthPass
                        && activeBacklogPass
                        && totalBacklogPass
                        && departmentPass
                        && graduationPass
                        && skillPass;


        if (overallEligible) {

            overallResultLabel.setText(
                    "ELIGIBLE FOR THIS COMPANY"
            );

        } else {

            overallResultLabel.setText(
                    "NOT ELIGIBLE FOR THIS COMPANY"
            );
        }
    }


    // ==========================================
    // ADD RESULT ROW
    // ==========================================

    private void addResult(
            String criteria,
            String required,
            String studentValue,
            boolean pass,
            String reason
    ) {

        tableModel.addRow(
                new Object[]{

                        criteria,

                        required,

                        studentValue,

                        pass
                                ? "PASS"
                                : "FAIL",

                        reason
                }
        );
    }


    // ==========================================
    // DEPARTMENT CHECK
    // ==========================================

    private boolean checkDepartment(
            String studentDepartment,
            String eligibleDepartments
    ) {

        if (eligibleDepartments == null
                || eligibleDepartments.trim().isEmpty()) {

            return true;
        }

        String student =
                studentDepartment
                        .trim()
                        .toLowerCase();

        String[] departments =
                eligibleDepartments.split(",");

        for (String department : departments) {

            if (student.equals(
                    department.trim().toLowerCase()
            )) {

                return true;
            }
        }

        return false;
    }


    // ==========================================
    // GRADUATION YEAR CHECK
    // ==========================================

    private boolean checkGraduationYear(
            int studentYear,
            String requiredYear
    ) {

        if (requiredYear == null
                || requiredYear.equals("Any")) {

            return true;
        }

        try {

            int required =
                    Integer.parseInt(
                            requiredYear
                    );

            return studentYear == required;

        } catch (Exception e) {

            return false;
        }
    }


    // ==========================================
    // SKILL CHECK
    // ==========================================

    private boolean checkSkills(
            List<String> studentSkills,
            String requiredSkills
    ) {

        if (requiredSkills == null
                || requiredSkills.trim().isEmpty()) {

            return true;
        }

        String[] required =
                requiredSkills.split(",");

        for (String requiredSkill : required) {

            String requiredName =
                    requiredSkill
                            .trim()
                            .toLowerCase();

            boolean found = false;

            for (String studentSkill :
                    studentSkills) {

                if (studentSkill
                        .trim()
                        .equalsIgnoreCase(
                                requiredName
                        )) {

                    found = true;
                    break;
                }
            }

            if (!found) {

                return false;
            }
        }

        return true;
    }
}