package placement.ui.student;

import placement.dao.PlacementProgressDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PlacementProgressFrame extends JFrame {

    private JTable progressTable;

    private DefaultTableModel tableModel;

    private JLabel totalApplicationsLabel;
    private JLabel shortlistedLabel;
    private JLabel interviewLabel;
    private JLabel selectedLabel;
    private JLabel rejectedLabel;

    private final String username;

    private final PlacementProgressDAO progressDAO =
            new PlacementProgressDAO();


    public PlacementProgressFrame(String username) {

        this.username = username;

        setTitle(
                "Placement Progress - Smart Placement Management System"
        );

        setSize(1100, 700);

        setMinimumSize(
                new Dimension(850, 550)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(true);

        createUI();

        loadProgress();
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
                        "PLACEMENT PROGRESS"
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
        // SUMMARY
        // ==========================================

        JPanel summaryPanel =
                new JPanel(
                        new GridLayout(
                                1,
                                5,
                                10,
                                10
                        )
                );

        summaryPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        5, 15, 5, 15
                )
        );


        totalApplicationsLabel =
                createSummaryLabel(
                        "Applications\n0"
                );

        shortlistedLabel =
                createSummaryLabel(
                        "Shortlisted\n0"
                );

        interviewLabel =
                createSummaryLabel(
                        "Interviews\n0"
                );

        selectedLabel =
                createSummaryLabel(
                        "Selected\n0"
                );

        rejectedLabel =
                createSummaryLabel(
                        "Rejected\n0"
                );


        summaryPanel.add(
                totalApplicationsLabel
        );

        summaryPanel.add(
                shortlistedLabel
        );

        summaryPanel.add(
                interviewLabel
        );

        summaryPanel.add(
                selectedLabel
        );

        summaryPanel.add(
                rejectedLabel
        );


        // ==========================================
        // TABLE
        // ==========================================

        String[] columns = {

                "Application ID",
                "Company",
                "Job Role",
                "CTC",
                "Drive Date",
                "Applied On",
                "Current Status"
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


        progressTable =
                new JTable(tableModel);

        progressTable.setRowHeight(30);

        progressTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        JScrollPane scrollPane =
                new JScrollPane(
                        progressTable
                );


        JPanel centerPanel =
                new JPanel(
                        new BorderLayout(10, 10)
                );

        centerPanel.add(
                summaryPanel,
                BorderLayout.NORTH
        );

        centerPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        add(
                centerPanel,
                BorderLayout.CENTER
        );


        // ==========================================
        // BOTTOM BUTTONS
        // ==========================================

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );


        JButton refreshButton =
                new JButton("REFRESH");

        JButton closeButton =
                new JButton("CLOSE");


        bottomPanel.add(
                refreshButton
        );

        bottomPanel.add(
                closeButton );


        add(
                bottomPanel,
                BorderLayout.SOUTH
        );


        // ==========================================
        // EVENTS
        // ==========================================

        refreshButton.addActionListener(
                e -> loadProgress()
        );

        closeButton.addActionListener(
                e -> dispose()
        );
    }


    // ==========================================
    // SUMMARY LABEL
    // ==========================================

    private JLabel createSummaryLabel(
            String text
    ) {

        JLabel label =
                new JLabel(
                        "<html><center>"
                                + text.replace(
                                "\n",
                                "<br>"
                        )
                                + "</center></html>"
                );

        label.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        label.setVerticalAlignment(
                SwingConstants.CENTER
        );

        label.setBorder(
                BorderFactory.createTitledBorder(
                        ""
                )
        );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        return label;
    }


    // ==========================================
    // LOAD PROGRESS
    // ==========================================

    private void loadProgress() {

        tableModel.setRowCount(0);

        List<Object[]> progress =
                progressDAO.getStudentProgress(
                        username
                );


        int total = 0;
        int shortlisted = 0;
        int interviews = 0;
        int selected = 0;
        int rejected = 0;


        for (Object[] row : progress) {

            tableModel.addRow(row);

            total++;


            String status =
                    String.valueOf(row[6]);


            switch (status) {

                case "SHORTLISTED":
                    shortlisted++;
                    break;

                case "ASSESSMENT":
                case "INTERVIEW":
                    interviews++;
                    break;

                case "SELECTED":
                    selected++;
                    break;

                case "REJECTED":
                    rejected++;
                    break;

                default:
                    break;
            }
        }


        totalApplicationsLabel.setText(
                "<html><center>"
                        + "Applications<br>"
                        + total
                        + "</center></html>"
        );


        shortlistedLabel.setText(
                "<html><center>"
                        + "Shortlisted<br>"
                        + shortlisted
                        + "</center></html>"
        );


        interviewLabel.setText(
                "<html><center>"
                        + "Interviews / Assessment<br>"
                        + interviews
                        + "</center></html>"
        );


        selectedLabel.setText(
                "<html><center>"
                        + "Selected<br>"
                        + selected
                        + "</center></html>"
        );


        rejectedLabel.setText(
                "<html><center>"
                        + "Rejected<br>"
                        + rejected
                        + "</center></html>"
        );
    }
}