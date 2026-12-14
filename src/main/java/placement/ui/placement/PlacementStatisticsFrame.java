package placement.ui.placement;

import placement.dao.PlacementStatisticsDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class PlacementStatisticsFrame extends JFrame {

    private JLabel totalStudentsLabel;
    private JLabel placedStudentsLabel;
    private JLabel placementPercentageLabel;
    private JLabel companiesLabel;
    private JLabel drivesLabel;
    private JLabel applicationsLabel;
    private JLabel highestPackageLabel;
    private JLabel averagePackageLabel;

    private JTable departmentTable;
    private JTable companyTable;
    private JTable fiveYearTable;

    private DefaultTableModel departmentModel;
    private DefaultTableModel companyModel;
    private DefaultTableModel fiveYearModel;

    private final PlacementStatisticsDAO statisticsDAO =
            new PlacementStatisticsDAO();


    public PlacementStatisticsFrame(
            String username
    ) {

        setTitle(
                "Placement Statistics & Analytics"
        );

        setSize(
                1450,
                850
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

        loadStatistics();
    }


    // =========================================================
    // BUILD UI
    // =========================================================

    private void buildUI() {

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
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
                        "PLACEMENT STATISTICS & ANALYTICS"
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
                        "Placement performance overview and analytics"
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


        JButton refreshButton =
                new JButton(
                        "REFRESH"
                );


        refreshButton.addActionListener(
                e -> loadStatistics()
        );


        headerPanel.add(
                refreshButton,
                BorderLayout.EAST
        );


        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );


        // =====================================================
        // CENTER
        // =====================================================

        JPanel centerPanel =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );


        centerPanel.add(
                createSummaryPanel(),
                BorderLayout.NORTH
        );


        centerPanel.add(
                createTabbedAnalytics(),
                BorderLayout.CENTER
        );


        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );


        // =====================================================
        // CLOSE
        // =====================================================

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );


        JButton closeButton =
                new JButton(
                        "CLOSE"
                );


        closeButton.addActionListener(
                e -> dispose()
        );


        bottomPanel.add(
                closeButton
        );


        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        setContentPane(
                mainPanel
        );
    }


    // =========================================================
    // SUMMARY CARDS
    // =========================================================

    private JPanel createSummaryPanel() {

        JPanel panel =
                new JPanel(
                        new GridLayout(
                                2,
                                4,
                                10,
                                10
                        )
                );


        totalStudentsLabel =
                createValueLabel("0");


        placedStudentsLabel =
                createValueLabel("0");


        placementPercentageLabel =
                createValueLabel("0%");


        companiesLabel =
                createValueLabel("0");


        drivesLabel =
                createValueLabel("0");


        applicationsLabel =
                createValueLabel("0");


        highestPackageLabel =
                createValueLabel("₹0");


        averagePackageLabel =
                createValueLabel("₹0");


        panel.add(
                createCard(
                        "TOTAL STUDENTS",
                        totalStudentsLabel
                )
        );


        panel.add(
                createCard(
                        "STUDENTS PLACED",
                        placedStudentsLabel
                )
        );


        panel.add(
                createCard(
                        "PLACEMENT %",
                        placementPercentageLabel
                )
        );


        panel.add(
                createCard(
                        "ACTIVE COMPANIES",
                        companiesLabel
                )
        );


        panel.add(
                createCard(
                        "PLACEMENT DRIVES",
                        drivesLabel
                )
        );


        panel.add(
                createCard(
                        "APPLICATIONS",
                        applicationsLabel
                )
        );


        panel.add(
                createCard(
                        "HIGHEST PACKAGE",
                        highestPackageLabel
                )
        );


        panel.add(
                createCard(
                        "AVERAGE PACKAGE",
                        averagePackageLabel
                )
        );


        return panel;
    }


    // =========================================================
    // CREATE CARD
    // =========================================================

    private JPanel createCard(
            String title,
            JLabel valueLabel
    ) {

        JPanel card =
                new JPanel(
                        new BorderLayout(
                                5,
                                5
                        )
                );


        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Color.GRAY
                        ),
                        new EmptyBorder(
                                10,
                                10,
                                10,
                                10
                        )
                )
        );


        JLabel titleLabel =
                new JLabel(
                        title,
                        SwingConstants.CENTER
                );


        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );


        card.add(
                titleLabel,
                BorderLayout.NORTH
        );


        card.add(
                valueLabel,
                BorderLayout.CENTER
        );


        return card;
    }


    private JLabel createValueLabel(
            String value
    ) {

        JLabel label =
                new JLabel(
                        value,
                        SwingConstants.CENTER
                );


        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );


        return label;
    }


    // =========================================================
    // TABS
    // =========================================================

    private JTabbedPane createTabbedAnalytics() {

        JTabbedPane tabs =
                new JTabbedPane();


        tabs.addTab(
                "Department Analysis",
                createDepartmentPanel()
        );


        tabs.addTab(
                "Company Analysis",
                createCompanyPanel()
        );


        tabs.addTab(
                "Five-Year Statistics",
                createFiveYearPanel()
        );


        return tabs;
    }


    // =========================================================
    // DEPARTMENT PANEL
    // =========================================================

    private JPanel createDepartmentPanel() {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );


        String[] columns = {

                "Department",

                "Total Students",

                "Students Placed",

                "Placement %"
        };


        departmentModel =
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


        departmentTable =
                new JTable(
                        departmentModel
                );


        departmentTable.setRowHeight(
                28
        );


        departmentTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS
        );


        panel.add(
                new JScrollPane(
                        departmentTable
                ),
                BorderLayout.CENTER
        );


        return panel;
    }


    // =========================================================
    // COMPANY PANEL
    // =========================================================

    private JPanel createCompanyPanel() {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );


        String[] columns = {

                "Company",

                "Applicants",

                "Selected Students",

                "Package"
        };


        companyModel =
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


        companyTable =
                new JTable(
                        companyModel
                );


        companyTable.setRowHeight(
                28
        );


        companyTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS
        );


        panel.add(
                new JScrollPane(
                        companyTable
                ),
                BorderLayout.CENTER
        );


        return panel;
    }


    // =========================================================
    // FIVE YEAR PANEL
    // =========================================================

    private JPanel createFiveYearPanel() {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );


        String[] columns = {

                "Academic Year",

                "Total Students",

                "Students Placed",

                "Placement %",

                "Highest Package",

                "Average Package",

                "Companies"
        };


        fiveYearModel =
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


        fiveYearTable =
                new JTable(
                        fiveYearModel
                );


        fiveYearTable.setRowHeight(
                28
        );


        fiveYearTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS
        );


        panel.add(
                new JScrollPane(
                        fiveYearTable
                ),
                BorderLayout.CENTER
        );


        return panel;
    }


    // =========================================================
    // LOAD STATISTICS
    // =========================================================

    private void loadStatistics() {

        loadOverall();

        loadDepartmentStatistics();

        loadCompanyStatistics();

        loadFiveYearStatistics();
    }


    // =========================================================
    // LOAD OVERALL
    // =========================================================

    private void loadOverall() {

        Object[] statistics =
                statisticsDAO
                        .getOverallStatistics();


        int totalStudents =
                ((Number)
                        statistics[0])
                        .intValue();


        int placedStudents =
                ((Number)
                        statistics[1])
                        .intValue();


        double placementPercentage =
                totalStudents == 0
                        ? 0
                        : placedStudents
                        * 100.0
                        / totalStudents;


        totalStudentsLabel.setText(
                String.valueOf(
                        totalStudents
                )
        );


        placedStudentsLabel.setText(
                String.valueOf(
                        placedStudents
                )
        );


        placementPercentageLabel.setText(
                String.format(
                        "%.2f%%",
                        placementPercentage
                )
        );


        companiesLabel.setText(
                String.valueOf(
                        statistics[2]
                )
        );


        drivesLabel.setText(
                String.valueOf(
                        statistics[3]
                )
        );


        applicationsLabel.setText(
                String.valueOf(
                        statistics[4]
                )
        );


        highestPackageLabel.setText(
                formatPackage(
                        statistics[5]
                )
        );


        averagePackageLabel.setText(
                formatPackage(
                        statistics[6]
                )
        );
    }


    // =========================================================
    // DEPARTMENT STATISTICS
    // =========================================================

    private void loadDepartmentStatistics() {

        departmentModel.setRowCount(0);


        List<Object[]> rows =
                statisticsDAO
                        .getDepartmentStatistics();


        for (
                Object[] row :
                rows
        ) {

            departmentModel.addRow(
                    new Object[]{

                            row[0],

                            row[1],

                            row[2],

                            String.format(
                                    "%.2f%%",
                                    ((Number)
                                            row[3])
                                            .doubleValue()
                            )
                    }
            );
        }
    }


    // =========================================================
    // COMPANY STATISTICS
    // =========================================================

    private void loadCompanyStatistics() {

        companyModel.setRowCount(0);


        List<Object[]> rows =
                statisticsDAO
                        .getCompanyStatistics();


        for (
                Object[] row :
                rows
        ) {

            companyModel.addRow(
                    new Object[]{

                            row[0],

                            row[1],

                            row[2],

                            formatPackage(
                                    row[3]
                            )
                    }
            );
        }
    }


    // =========================================================
    // FIVE YEAR STATISTICS
    // =========================================================

    private void loadFiveYearStatistics() {

        fiveYearModel.setRowCount(0);


        List<Object[]> rows =
                statisticsDAO
                        .getFiveYearStatistics();


        for (
                Object[] row :
                rows
        ) {

            fiveYearModel.addRow(
                    new Object[]{

                            row[0],

                            row[1],

                            row[2],

                            formatPercentage(
                                    row[3]
                            ),

                            formatPackage(
                                    row[4]
                            ),

                            formatPackage(
                                    row[5]
                            ),

                            row[6]
                    }
            );
        }
    }


    // =========================================================
    // FORMAT PACKAGE
    // =========================================================

    private String formatPackage(
            Object value
    ) {

        if (value == null) {

            return "₹0";
        }


        if (value instanceof BigDecimal) {

            return "₹"
                    + value.toString();
        }


        return "₹"
                + String.valueOf(
                value
        );
    }


    // =========================================================
    // FORMAT PERCENTAGE
    // =========================================================

    private String formatPercentage(
            Object value
    ) {

        if (value == null) {

            return "0%";
        }


        return String.format(
                "%.2f%%",
                ((Number)
                        value)
                        .doubleValue()
        );
    }
}