package placement.ui.placement;

import placement.dao.PlacementEligibilityDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PlacementEligibilityFrame extends JFrame {

    private JComboBox<ComboItem> companyCombo;

    private JComboBox<ComboItem> requirementCombo;

    private JComboBox<String> resultFilter;

    private JTable studentTable;

    private DefaultTableModel tableModel;

    private JLabel requirementLabel;

    private JLabel eligibleCountLabel;

    private JLabel totalCountLabel;

    private final PlacementEligibilityDAO eligibilityDAO =
            new PlacementEligibilityDAO();


    public PlacementEligibilityFrame(
            String username
    ) {

        setTitle(
                "Placement Eligibility Checker"
        );

        setSize(
                1450,
                800
        );

        setMinimumSize(
                new Dimension(
                        1100,
                        650
                )
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(true);

        buildUI();

        loadCompanies();
    }


    // =========================================================
    // BUILD UI
    // =========================================================

    private void buildUI() {

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout(
                                12,
                                12
                        )
                );

        mainPanel.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );


        // =====================================================
        // HEADER
        // =====================================================

        JPanel headerPanel =
                new JPanel(
                        new BorderLayout()
                );


        JPanel titlePanel =
                new JPanel();

        titlePanel.setLayout(
                new BoxLayout(
                        titlePanel,
                        BoxLayout.Y_AXIS
                )
        );


        JLabel title =
                new JLabel(
                        "PLACEMENT ELIGIBILITY CHECKER"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );


        JLabel subtitle =
                new JLabel(
                        "Find students eligible for a selected company and job role"
                );

        subtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        titlePanel.add(title);

        titlePanel.add(
                Box.createVerticalStrut(5)
        );

        titlePanel.add(subtitle);


        headerPanel.add(
                titlePanel,
                BorderLayout.WEST
        );


        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );


        // =====================================================
        // SELECTION PANEL
        // =====================================================

        JPanel selectionPanel =
                new JPanel(
                        new GridBagLayout()
                );

        selectionPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Select Company & Job Role"
                )
        );


        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        7,
                        7,
                        7,
                        7
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1;


        companyCombo =
                new JComboBox<>();


        requirementCombo =
                new JComboBox<>();


        resultFilter =
                new JComboBox<>(
                        new String[]{
                                "ALL STUDENTS",
                                "ELIGIBLE ONLY",
                                "NOT ELIGIBLE ONLY"
                        }
                );


        JButton checkButton =
                new JButton(
                        "CHECK ELIGIBILITY"
                );


        JButton refreshButton =
                new JButton(
                        "REFRESH"
                );


        // Company

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        selectionPanel.add(
                new JLabel("Company:"),
                gbc
        );


        gbc.gridx = 1;
        gbc.weightx = 1;

        selectionPanel.add(
                companyCombo,
                gbc
        );


        // Requirement

        gbc.gridx = 2;
        gbc.weightx = 0;

        selectionPanel.add(
                new JLabel("Job Role:"),
                gbc
        );


        gbc.gridx = 3;
        gbc.weightx = 1;

        selectionPanel.add(
                requirementCombo,
                gbc
        );


        // Filter

        gbc.gridx = 4;
        gbc.weightx = 0;

        selectionPanel.add(
                new JLabel("Show:"),
                gbc
        );


        gbc.gridx = 5;
        gbc.weightx = 1;

        selectionPanel.add(
                resultFilter,
                gbc
        );


        // Buttons

        gbc.gridx = 6;
        gbc.weightx = 0;

        selectionPanel.add(
                checkButton,
                gbc
        );


        gbc.gridx = 7;

        selectionPanel.add(
                refreshButton,
                gbc
        );


        JPanel topCenter =
                new JPanel(
                        new BorderLayout(
                                0,
                                10
                        )
                );


        topCenter.add(
                selectionPanel,
                BorderLayout.NORTH
        );


        // =====================================================
        // REQUIREMENT SUMMARY
        // =====================================================

        JPanel requirementPanel =
                new JPanel(
                        new BorderLayout()
                );


        requirementPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Selected Requirement"
                )
        );


        requirementLabel =
                new JLabel(
                        "Select a company and job role."
                );


        requirementLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        requirementPanel.add(
                requirementLabel,
                BorderLayout.CENTER
        );


        topCenter.add(
                requirementPanel,
                BorderLayout.CENTER
        );


        mainPanel.add(
                topCenter,
                BorderLayout.NORTH
        );


        // =====================================================
        // TABLE
        // =====================================================

        String[] columns = {

                "Student ID",

                "Registration No",

                "Student Name",

                "Department",

                "Batch",

                "10th %",

                "12th %",

                "CGPA",

                "Active BL",

                "Total BL",

                "Skills",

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


        studentTable =
                new JTable(
                        tableModel
                );


        studentTable.setRowHeight(
                28
        );


        studentTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );


        studentTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        JScrollPane scrollPane =
                new JScrollPane(
                        studentTable
                );


        scrollPane.setBorder(
                BorderFactory.createTitledBorder(
                        "Student Eligibility Results"
                )
        );


        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // =====================================================
        // BOTTOM
        // =====================================================

        JPanel bottomPanel =
                new JPanel(
                        new BorderLayout()
                );


        JPanel countPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT
                        )
                );


        totalCountLabel =
                new JLabel(
                        "Total Students: 0"
                );


        eligibleCountLabel =
                new JLabel(
                        "Eligible: 0"
                );


        countPanel.add(
                totalCountLabel
        );


        countPanel.add(
                Box.createHorizontalStrut(25)
        );


        countPanel.add(
                eligibleCountLabel
        );


        bottomPanel.add(
                countPanel,
                BorderLayout.WEST
        );


        JButton closeButton =
                new JButton(
                        "CLOSE"
                );


        closeButton.addActionListener(
                e -> dispose()
        );


        JPanel closePanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );


        closePanel.add(
                closeButton
        );


        bottomPanel.add(
                closePanel,
                BorderLayout.EAST
        );


        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        setContentPane(
                mainPanel
        );


        // =====================================================
        // LISTENERS
        // =====================================================

        companyCombo.addActionListener(
                e -> loadRequirements()
        );


        requirementCombo.addActionListener(
                e -> updateRequirementSummary()
        );


        checkButton.addActionListener(
                e -> checkEligibility()
        );


        refreshButton.addActionListener(
                e -> {

                    loadCompanies();

                    checkEligibility();
                }
        );


        resultFilter.addActionListener(
                e -> checkEligibility()
        );
    }


    // =========================================================
    // LOAD COMPANIES
    // =========================================================

    private void loadCompanies() {

        companyCombo.removeAllItems();


        List<Object[]> companies =
                eligibilityDAO.getCompanies();


        for (
                Object[] company :
                companies
        ) {

            companyCombo.addItem(
                    new ComboItem(
                            ((Number)
                                    company[0])
                                    .intValue(),

                            String.valueOf(
                                    company[1]
                            )
                    )
            );
        }


        if (
                companyCombo.getItemCount() > 0
        ) {

            companyCombo.setSelectedIndex(0);
        }
    }


    // =========================================================
    // LOAD REQUIREMENTS
    // =========================================================

    private void loadRequirements() {

        requirementCombo.removeAllItems();


        ComboItem company =
                (ComboItem)
                        companyCombo
                                .getSelectedItem();


        if (company == null) {

            requirementLabel.setText(
                    "Select a company and job role."
            );

            return;
        }


        List<Object[]> requirements =
                eligibilityDAO.getRequirements(
                        company.id
                );


        for (
                Object[] requirement :
                requirements
        ) {

            String label =
                    String.valueOf(
                            requirement[1]
                    )
                            + " | CTC: "
                            + String.valueOf(
                            requirement[11]
                    )
                            + " | Vacancies: "
                            + String.valueOf(
                            requirement[12]
                    );


            requirementCombo.addItem(
                    new ComboItem(
                            ((Number)
                                    requirement[0])
                                    .intValue(),
                            label
                    )
            );
        }


        if (
                requirementCombo.getItemCount()
                        > 0
        ) {

            requirementCombo.setSelectedIndex(
                    0
            );

        } else {

            requirementLabel.setText(
                    "No requirements found for this company."
            );
        }
    }


    // =========================================================
    // REQUIREMENT SUMMARY
    // =========================================================

    private void updateRequirementSummary() {

        ComboItem company =
                (ComboItem)
                        companyCombo
                                .getSelectedItem();


        ComboItem requirement =
                (ComboItem)
                        requirementCombo
                                .getSelectedItem();


        if (
                company == null
                        ||
                        requirement == null
        ) {

            requirementLabel.setText(
                    "Select a company and job role."
            );

            return;
        }


        List<Object[]> requirements =
                eligibilityDAO.getRequirements(
                        company.id
                );


        for (
                Object[] data :
                requirements
        ) {

            int id =
                    ((Number)
                            data[0])
                            .intValue();


            if (
                    id != requirement.id
            ) {

                continue;
            }


            String summary =
                    "<html>"
                            + "<b>Job Role:</b> "
                            + safe(data[1])
                            + " &nbsp;&nbsp; "
                            + "<b>Minimum CGPA:</b> "
                            + safe(data[2])
                            + " &nbsp;&nbsp; "
                            + "<b>10th:</b> "
                            + safe(data[3])
                            + "% &nbsp;&nbsp; "
                            + "<b>12th:</b> "
                            + safe(data[4])
                            + "% &nbsp;&nbsp; "
                            + "<b>Max Active BL:</b> "
                            + safe(data[5])
                            + " &nbsp;&nbsp; "
                            + "<b>Max Total BL:</b> "
                            + safe(data[6])
                            + " &nbsp;&nbsp; "
                            + "<b>Graduation:</b> "
                            + safe(data[7])
                            + " &nbsp;&nbsp; "
                            + "<b>Departments:</b> "
                            + safe(data[8])
                            + " &nbsp;&nbsp; "
                            + "<b>Required Skills:</b> "
                            + safe(data[9])
                            + "</html>";


            requirementLabel.setText(
                    summary
            );


            break;
        }
    }


    // =========================================================
    // CHECK ELIGIBILITY
    // =========================================================

    private void checkEligibility() {

        tableModel.setRowCount(0);


        ComboItem company =
                (ComboItem)
                        companyCombo
                                .getSelectedItem();


        ComboItem requirement =
                (ComboItem)
                        requirementCombo
                                .getSelectedItem();


        if (
                company == null
                        ||
                        requirement == null
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a company and job role.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        Object[] selectedRequirement =
                findRequirement(
                        company.id,
                        requirement.id
                );


        if (
                selectedRequirement == null
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Requirement details could not be loaded.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }


        List<Object[]> students =
                eligibilityDAO.getStudents();


        int eligibleCount = 0;


        for (
                Object[] student :
                students
        ) {

            EligibilityResult result =
                    evaluateStudent(
                            student,
                            selectedRequirement
                    );


            if (
                    result.eligible
            ) {

                eligibleCount++;
            }


            tableModel.addRow(
                    new Object[]{

                            student[0],

                            student[1],

                            student[2],

                            student[5],

                            student[7],

                            student[8],

                            student[9],

                            student[10],

                            student[11],

                            student[12],

                            student[13],

                            result.eligible
                                    ? "ELIGIBLE"
                                    : "NOT ELIGIBLE",

                            result.reason
                    }
            );
        }


        totalCountLabel.setText(
                "Total Students: "
                        + students.size()
        );


        eligibleCountLabel.setText(
                "Eligible: "
                        + eligibleCount
        );


        applyCurrentFilter();
    }


    // =========================================================
    // EVALUATE STUDENT
    // =========================================================

    private EligibilityResult evaluateStudent(
            Object[] student,
            Object[] requirement
    ) {

        List<String> failed =
                new ArrayList<>();


        // -----------------------------------------------------
        // CGPA
        // -----------------------------------------------------

        double studentCgpa =
                numberValue(
                        student[10]
                );


        double minimumCgpa =
                numberValue(
                        requirement[2]
                );


        if (
                studentCgpa <
                        minimumCgpa
        ) {

            failed.add(
                    "CGPA below minimum"
            );
        }


        // -----------------------------------------------------
        // 10TH
        // -----------------------------------------------------

        double tenth =
                numberValue(
                        student[8]
                );


        double minimumTenth =
                numberValue(
                        requirement[3]
                );


        if (
                tenth <
                        minimumTenth
        ) {

            failed.add(
                    "10th percentage below minimum"
            );
        }


        // -----------------------------------------------------
        // 12TH
        // -----------------------------------------------------

        double twelfth =
                numberValue(
                        student[9]
                );


        double minimumTwelfth =
                numberValue(
                        requirement[4]
                );


        if (
                twelfth <
                        minimumTwelfth
        ) {

            failed.add(
                    "12th percentage below minimum"
            );
        }


        // -----------------------------------------------------
        // ACTIVE BACKLOGS
        // -----------------------------------------------------

        int activeBacklogs =
                ((Number)
                        student[11])
                        .intValue();


        int maximumActive =
                ((Number)
                        requirement[5])
                        .intValue();


        if (
                activeBacklogs >
                        maximumActive
        ) {

            failed.add(
                    "Active backlogs exceed limit"
            );
        }


        // -----------------------------------------------------
        // TOTAL BACKLOGS
        // -----------------------------------------------------

        int totalBacklogs =
                ((Number)
                        student[12])
                        .intValue();


        int maximumTotal =
                ((Number)
                        requirement[6])
                        .intValue();


        if (
                totalBacklogs >
                        maximumTotal
        ) {

            failed.add(
                    "Total backlogs exceed limit"
            );
        }


        // -----------------------------------------------------
        // DEPARTMENT
        // -----------------------------------------------------

        String studentDepartment =
                safe(
                        student[5]
                );


        String allowedDepartments =
                safe(
                        requirement[8]
                );


        if (
                !allowedDepartments
                        .isEmpty()
                        &&
                        !allowedDepartments
                                .equalsIgnoreCase(
                                        "Not Provided"
                                )
        ) {

            boolean departmentMatch =
                    false;


            String[] departments =
                    allowedDepartments
                            .split(",");


            for (
                    String department :
                    departments
            ) {

                if (
                        department
                                .trim()
                                .equalsIgnoreCase(
                                        studentDepartment
                                )
                ) {

                    departmentMatch = true;

                    break;
                }
            }


            if (!departmentMatch) {

                failed.add(
                        "Department not eligible"
                );
            }
        }


        // -----------------------------------------------------
        // GRADUATION YEAR
        // -----------------------------------------------------

        Object requiredYearObject =
                requirement[7];


        if (
                requiredYearObject != null
        ) {

            int requiredYear =
                    ((Number)
                            requiredYearObject)
                            .intValue();


            int studentYear =
                    student[7] == null
                            ? 0
                            : ((Number)
                            student[7])
                            .intValue();


            if (
                    studentYear !=
                            requiredYear
            ) {

                failed.add(
                        "Graduation year does not match"
                );
            }
        }


        // -----------------------------------------------------
        // REQUIRED SKILLS
        // -----------------------------------------------------

        String requiredSkills =
                safe(
                        requirement[9]
                );


        String studentSkills =
                safe(
                        student[13]
                );


        if (
                !requiredSkills
                        .isEmpty()
                        &&
                        !requiredSkills
                                .equalsIgnoreCase(
                                        "Not Provided"
                                )
        ) {

            List<String> studentSkillList =
                    new ArrayList<>();


            if (
                    !studentSkills
                            .equalsIgnoreCase(
                                    "Not Provided"
                            )
            ) {

                studentSkillList.addAll(
                        Arrays.asList(
                                studentSkills
                                        .split(",")
                        )
                );
            }


            for (
                    String requiredSkill :
                    requiredSkills
                            .split(",")
            ) {

                boolean found =
                        false;


                for (
                        String studentSkill :
                        studentSkillList
                ) {

                    if (
                            studentSkill
                                    .trim()
                                    .equalsIgnoreCase(
                                            requiredSkill
                                                    .trim()
                                    )
                    ) {

                        found = true;

                        break;
                    }
                }


                if (!found) {

                    failed.add(
                            "Missing skill: "
                                    + requiredSkill
                                    .trim()
                    );
                }
            }
        }


        boolean eligible =
                failed.isEmpty();


        String reason;


        if (eligible) {

            reason =
                    "All eligibility criteria satisfied.";

        } else {

            reason =
                    String.join(
                            "; ",
                            failed
                    );
        }


        return new EligibilityResult(
                eligible,
                reason
        );
    }


    // =========================================================
    // FIND REQUIREMENT
    // =========================================================

    private Object[] findRequirement(
            int companyId,
            int requirementId
    ) {

        List<Object[]> requirements =
                eligibilityDAO.getRequirements(
                        companyId
                );


        for (
                Object[] requirement :
                requirements
        ) {

            int id =
                    ((Number)
                            requirement[0])
                            .intValue();


            if (
                    id == requirementId
            ) {

                return requirement;
            }
        }


        return null;
    }


    // =========================================================
    // FILTER
    // =========================================================

    private void applyCurrentFilter() {

        String selected =
                String.valueOf(
                        resultFilter
                                .getSelectedItem()
                );

        if (
                selected.equals(
                        "ALL STUDENTS"
                )
        ) {

            return;
        }


        for (
                int i =
                studentTable
                        .getRowCount()
                        - 1;
                i >= 0;
                i--
        ) {

            String result =
                    String.valueOf(
                            studentTable
                                    .getValueAt(
                                            i,
                                            11
                                    )
                    );


            boolean keep =
                    selected.equals(
                            "ELIGIBLE ONLY"
                    )
                            &&
                            result.equals(
                                    "ELIGIBLE"
                            )
                            ||
                            selected.equals(
                                    "NOT ELIGIBLE ONLY"
                            )
                                    &&
                                    result.equals(
                                            "NOT ELIGIBLE"
                                    );


            if (!keep) {

                tableModel.removeRow(i);
            }
        }
    }


    // =========================================================
    // NUMBER HELPER
    // =========================================================

    private double numberValue(
            Object value
    ) {

        if (value == null) {

            return 0;
        }


        if (value instanceof Number) {

            return ((Number)
                    value)
                    .doubleValue();
        }


        try {

            return Double.parseDouble(
                    String.valueOf(
                            value
                    )
            );

        } catch (Exception e) {

            return 0;
        }
    }


    // =========================================================
    // SAFE STRING
    // =========================================================

    private String safe(
            Object value
    ) {

        if (value == null) {

            return "";
        }


        String text =
                String.valueOf(
                        value
                ).trim();


        if (text.isEmpty()) {

            return "";
        }


        return text;
    }


    // =========================================================
    // RESULT CLASS
    // =========================================================

    private static class EligibilityResult {

        boolean eligible;

        String reason;


        EligibilityResult(
                boolean eligible,
                String reason
        ) {

            this.eligible = eligible;

            this.reason = reason;
        }
    }


    // =========================================================
    // COMBO ITEM
    // =========================================================

    private static class ComboItem {

        int id;

        String text;


        ComboItem(
                int id,
                String text
        ) {

            this.id = id;

            this.text = text;
        }


        @Override
        public String toString() {

            return text;
        }
    }
}