package placement.ui.student;

import placement.dao.StudentCompaniesDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class StudentCompaniesFrame extends JFrame {

    private JTable companyTable;
    private DefaultTableModel tableModel;

    private JTextArea detailsArea;

    private final StudentCompaniesDAO companyDAO =
            new StudentCompaniesDAO();

    public StudentCompaniesFrame(String username) {

        setTitle("Companies - Smart Placement Management System");

        setSize(1250, 750);
        setMinimumSize(new Dimension(900, 600));

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setResizable(true);

        createUI();

        loadCompanies();
    }

    private void createUI() {

        setLayout(new BorderLayout(10, 10));

        // ==============================
        // HEADER
        // ==============================

        JPanel headerPanel = new JPanel(new BorderLayout());

        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 20, 15, 20
                )
        );

        JLabel titleLabel =
                new JLabel("AVAILABLE COMPANIES");

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        headerPanel.add(
                titleLabel,
                BorderLayout.WEST
        );

        add(
                headerPanel,
                BorderLayout.NORTH
        );


        // ==============================
        // TABLE
        // ==============================

        String[] columns = {

                "Company ID",
                "Company",
                "Industry",
                "Job Role",
                "CTC",
                "Vacancies",
                "Min CGPA",
                "Min 10th",
                "Min 12th",
                "Max Active BL",
                "Max Total BL",
                "Graduation Year"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {
                return false;
            }
        };

        companyTable = new JTable(tableModel);

        companyTable.setRowHeight(28);

        companyTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        companyTable.getTableHeader()
                .setFont(
                        new Font("Arial", Font.BOLD, 13)
                );

        companyTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );

        JScrollPane tableScrollPane =
                new JScrollPane(companyTable);

        add(
                tableScrollPane,
                BorderLayout.CENTER
        );


        // ==============================
        // DETAILS PANEL
        // ==============================

        JPanel detailsPanel =
                new JPanel(new BorderLayout(10, 10));

        detailsPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "COMPANY DETAILS"
                )
        );

        detailsArea = new JTextArea();

        detailsArea.setEditable(false);

        detailsArea.setLineWrap(true);

        detailsArea.setWrapStyleWord(true);

        detailsArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        detailsArea.setMargin(
                new Insets(10, 10, 10, 10)
        );

        JScrollPane detailsScrollPane =
                new JScrollPane(detailsArea);

        detailsPanel.add(
                detailsScrollPane,
                BorderLayout.CENTER
        );


        // ==============================
        // BUTTONS
        // ==============================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                10,
                                10
                        )
                );

        JButton viewButton =
                new JButton("VIEW DETAILS");

        JButton closeButton =
                new JButton("CLOSE");


        buttonPanel.add(viewButton);

        buttonPanel.add(closeButton);


        detailsPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        // ==============================
        // BOTTOM
        // ==============================

        JPanel bottomPanel =
                new JPanel(new BorderLayout());

        bottomPanel.add(
                detailsPanel,
                BorderLayout.CENTER
        );

        add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        // ==============================
        // EVENTS
        // ==============================

        viewButton.addActionListener(e ->
                showSelectedCompany()
        );

        closeButton.addActionListener(e ->
                dispose()
        );

        companyTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        showSelectedCompany();
                    }

                });
    }


    // ==========================================
    // LOAD COMPANIES
    // ==========================================

    private void loadCompanies() {

        tableModel.setRowCount(0);

        List<Object[]> companies =
                companyDAO.getActiveCompanies();

        for (Object[] company : companies) {

            tableModel.addRow(new Object[]{

                    company[0],
                    company[1],
                    company[2],
                    company[9],
                    company[20],
                    company[21],
                    company[11],
                    company[12],
                    company[13],
                    company[14],
                    company[15],
                    company[16]
            });
        }

        setColumnWidths();
    }


    // ==========================================
    // COLUMN WIDTHS
    // ==========================================

    private void setColumnWidths() {

        int[] widths = {

                80,
                180,
                130,
                180,
                100,
                90,
                90,
                90,
                90,
                110,
                110,
                120
        };

        for (int i = 0; i < widths.length; i++) {

            companyTable
                    .getColumnModel()
                    .getColumn(i)
                    .setPreferredWidth(widths[i]);
        }
    }


    // ==========================================
    // SHOW DETAILS
    // ==========================================

    private void showSelectedCompany() {

        int selectedRow =
                companyTable.getSelectedRow();

        if (selectedRow == -1) {

            detailsArea.setText(
                    "Select a company to view its complete details."
            );

            return;
        }

        List<Object[]> companies =
                companyDAO.getActiveCompanies();

        if (selectedRow >= companies.size()) {
            return;
        }

        Object[] company =
                companies.get(selectedRow);

        String companyName =
                String.valueOf(company[1]);

        String industry =
                String.valueOf(company[2]);

        String website =
                String.valueOf(company[3]);

        String hrName =
                String.valueOf(company[4]);

        String hrEmail =
                String.valueOf(company[5]);

        String hrPhone =
                String.valueOf(company[6]);

        String location =
                String.valueOf(company[7]);

        String jobRole =
                String.valueOf(company[9]);

        String jobDescription =
                String.valueOf(company[10]);

        String minCGPA =
                String.valueOf(company[11]);

        String min10 =
                String.valueOf(company[12]);

        String min12 =
                String.valueOf(company[13]);

        String maxActiveBacklogs =
                String.valueOf(company[14]);

        String maxTotalBacklogs =
                String.valueOf(company[15]);

        String graduationYear =
                String.valueOf(company[16]);

        String departments =
                String.valueOf(company[17]);

        String requiredSkills =
                String.valueOf(company[18]);

        String preferredSkills =
                String.valueOf(company[19]);

        BigDecimal ctc =
                (BigDecimal) company[20];

        String vacancies =
                String.valueOf(company[21]);


        StringBuilder details =
                new StringBuilder();

        details.append("COMPANY: ")
                .append(companyName)
                .append("\n\n");

        details.append("INDUSTRY: ")
                .append(industry)
                .append("\n");

        details.append("LOCATION: ")
                .append(location)
                .append("\n");

        details.append("WEBSITE: ")
                .append(website)
                .append("\n\n");


        details.append("JOB ROLE: ")
                .append(jobRole)
                .append("\n");

        details.append("JOB DESCRIPTION:\n")
                .append(jobDescription)
                .append("\n\n");


        details.append("CTC: ")
                .append(ctc)
                .append("\n");

        details.append("VACANCIES: ")
                .append(vacancies)
                .append("\n\n");


        details.append("ELIGIBILITY REQUIREMENTS\n")
                .append("------------------------------\n");

        details.append("Minimum CGPA: ")
                .append(minCGPA)
                .append("\n");

        details.append("Minimum 10th Percentage: ")
                .append(min10)
                .append("\n");

        details.append("Minimum 12th Percentage: ")
                .append(min12)
                .append("\n");

        details.append("Maximum Active Backlogs: ")
                .append(maxActiveBacklogs)
                .append("\n");

        details.append("Maximum Total Backlogs: ")
                .append(maxTotalBacklogs)
                .append("\n");

        details.append("Graduation Year: ")
                .append(graduationYear)
                .append("\n");

        details.append("Eligible Departments: ")
                .append(departments)
                .append("\n\n");


        details.append("REQUIRED SKILLS\n")
                .append("------------------------------\n");

        details.append(requiredSkills)
                .append("\n\n");


        details.append("PREFERRED SKILLS\n")
                .append("------------------------------\n");

        details.append(preferredSkills)
                .append("\n\n");


        details.append("HR CONTACT\n")
                .append("------------------------------\n");

        details.append("HR Name: ")
                .append(hrName)
                .append("\n");

        details.append("HR Email: ")
                .append(hrEmail)
                .append("\n");

        details.append("HR Phone: ")
                .append(hrPhone);


        detailsArea.setText(
                details.toString()
        );

        detailsArea.setCaretPosition(0);
    }
}