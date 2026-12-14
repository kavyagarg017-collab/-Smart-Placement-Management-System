package placement.ui.placement;

import placement.dao.PlacementApplicationsDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PlacementApplicationsFrame extends JFrame {

    private JTextField searchField;

    private JComboBox<String> statusCombo;

    private JTable applicationTable;

    private DefaultTableModel tableModel;

    private final PlacementApplicationsDAO applicationDAO =
            new PlacementApplicationsDAO();


    public PlacementApplicationsFrame(
            String username
    ) {

        setTitle(
                "Placement Application Management"
        );

        setSize(
                1450,
                780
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

        loadApplications();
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


        // -----------------------------------------------------
        // HEADER
        // -----------------------------------------------------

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
                        "PLACEMENT APPLICATION MANAGEMENT"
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
                        "Track and manage student placement applications"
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


        // -----------------------------------------------------
        // FILTER PANEL
        // -----------------------------------------------------

        JPanel filterPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                10,
                                5
                        )
                );


        filterPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Search & Filter"
                )
        );


        filterPanel.add(
                new JLabel("Search:")
        );


        searchField =
                new JTextField(
                        22
                );


        filterPanel.add(
                searchField
        );


        filterPanel.add(
                new JLabel("Status:")
        );


        statusCombo =
                new JComboBox<>(
                        new String[]{
                                "ALL",
                                "APPLIED",
                                "SHORTLISTED",
                                "ASSESSMENT",
                                "INTERVIEW",
                                "SELECTED",
                                "REJECTED",
                                "WITHDRAWN"
                        }
                );


        filterPanel.add(
                statusCombo
        );


        JButton searchButton =
                new JButton(
                        "SEARCH"
                );


        searchButton.addActionListener(
                e -> loadApplications()
        );


        filterPanel.add(
                searchButton
        );


        JButton resetButton =
                new JButton(
                        "RESET"
                );


        resetButton.addActionListener(
                e -> {

                    searchField.setText("");

                    statusCombo.setSelectedIndex(
                            0
                    );

                    loadApplications();
                }
        );


        filterPanel.add(
                resetButton
        );


        JPanel topPanel =
                new JPanel(
                        new BorderLayout(
                                0,
                                10
                        )
                );


        topPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );


        topPanel.add(
                filterPanel,
                BorderLayout.SOUTH
        );


        mainPanel.add(
                topPanel,
                BorderLayout.NORTH
        );


        // -----------------------------------------------------
        // TABLE
        // -----------------------------------------------------

        String[] columns = {

                "Application ID",

                "Registration No",

                "Student Name",

                "Department",

                "Batch",

                "Company",

                "Job Role",

                "CTC",

                "Drive Date",

                "Venue",

                "Application Date",

                "Status"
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


        applicationTable =
                new JTable(
                        tableModel
                );


        applicationTable.setRowHeight(
                28
        );


        applicationTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );


        applicationTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        applicationTable.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            java.awt.event.MouseEvent e
                    ) {

                        if (
                                e.getClickCount() == 2
                        ) {

                            viewSelectedApplication();
                        }
                    }
                }
        );


        JScrollPane tableScroll =
                new JScrollPane(
                        applicationTable
                );


        tableScroll.setBorder(
                BorderFactory.createTitledBorder(
                        "Student Applications"
                )
        );


        mainPanel.add(
                tableScroll,
                BorderLayout.CENTER
        );


        // -----------------------------------------------------
        // BUTTONS
        // -----------------------------------------------------

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                10,
                                5
                        )
                );


        JButton viewButton =
                new JButton(
                        "VIEW DETAILS"
                );


        viewButton.addActionListener(
                e -> viewSelectedApplication()
        );


        JButton statusButton =
                new JButton(
                        "UPDATE STATUS"
                );


        statusButton.addActionListener(
                e -> updateSelectedStatus()
        );


        JButton refreshButton =
                new JButton(
                        "REFRESH"
                );


        refreshButton.addActionListener(
                e -> loadApplications()
        );


        JButton closeButton =
                new JButton(
                        "CLOSE"
                );


        closeButton.addActionListener(
                e -> dispose()
        );


        buttonPanel.add(
                viewButton
        );

        buttonPanel.add(
                statusButton
        );

        buttonPanel.add(
                refreshButton
        );

        buttonPanel.add(
                closeButton
        );


        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        setContentPane(
                mainPanel
        );
    }


    // =========================================================
    // LOAD APPLICATIONS
    // =========================================================

    private void loadApplications() {

        tableModel.setRowCount(0);


        String search =
                searchField
                        .getText()
                        .trim();


        String status =
                String.valueOf(
                        statusCombo
                                .getSelectedItem()
                );


        List<Object[]> applications =
                applicationDAO.getApplications(
                        search,
                        status
                );


        for (
                Object[] application :
                applications
        ) {

            tableModel.addRow(
                    new Object[]{

                            application[0],

                            application[2],

                            application[3],

                            application[4],

                            application[5],

                            application[7],

                            application[8],

                            application[9],

                            application[11],

                            application[13],

                            application[14],

                            application[15]
                    }
            );
        }
    }


    // =========================================================
    // VIEW APPLICATION
    // =========================================================

    private void viewSelectedApplication() {

        int row =
                applicationTable
                        .getSelectedRow();


        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an application first.",
                    "No Application Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        int applicationId =
                ((Number)
                        tableModel.getValueAt(
                                row,
                                0
                        )).intValue();


        showApplicationDetails(
                applicationId
        );
    }


    // =========================================================
    // APPLICATION DETAILS
    // =========================================================

    private void showApplicationDetails(
            int applicationId
    ) {

        Object[] application =
                applicationDAO.getApplication(
                        applicationId
                );


        if (application == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Application details not found.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }


        JDialog dialog =
                new JDialog(
                        this,
                        "Application Details",
                        true
                );


        dialog.setSize(
                850,
                700
        );


        dialog.setMinimumSize(
                new Dimension(
                        700,
                        550
                )
        );


        dialog.setLocationRelativeTo(
                this
        );


        JPanel mainPanel =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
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


        JPanel infoPanel =
                new JPanel(
                        new GridLayout(
                                0,
                                2,
                                10,
                                8
                        )
                );


        addInfo(
                infoPanel,
                "Application ID",
                application[0]
        );


        addInfo(
                infoPanel,
                "Registration No",
                application[2]
        );


        addInfo(
                infoPanel,
                "Student Name",
                application[3]
        );


        addInfo(
                infoPanel,
                "Email",
                application[4]
        );


        addInfo(
                infoPanel,
                "Phone",
                application[5]
        );


        addInfo(
                infoPanel,
                "Department",
                application[6]
        );


        addInfo(
                infoPanel,
                "Section",
                application[7]
        );


        addInfo(
                infoPanel,
                "Batch Year",
                application[8]
        );


        addInfo(
                infoPanel,
                "10th Percentage",
                application[9]
        );


        addInfo(
                infoPanel,
                "12th Percentage",
                application[10]
        );


        addInfo(
                infoPanel,
                "CGPA",
                application[11]
        );


        addInfo(
                infoPanel,
                "Active Backlogs",
                application[12]
        );


        addInfo(
                infoPanel,
                "Total Backlogs",
                application[13]
        );


        addInfo(
                infoPanel,
                "Company",
                application[15]
        );


        addInfo(
                infoPanel,
                "Industry",
                application[16]
        );


        addInfo(
                infoPanel,
                "Website",
                application[17]
        );


        addInfo(
                infoPanel,
                "HR Name",
                application[18]
        );


        addInfo(
                infoPanel,
                "HR Email",
                application[19]
        );


        addInfo(
                infoPanel,
                "HR Phone",
                application[20]
        );


        addInfo(
                infoPanel,
                "Location",
                application[21]
        );


        addInfo(
                infoPanel,
                "Job Role",
                application[22]
        );


        addInfo(
                infoPanel,
                "CTC",
                application[24]
        );


        addInfo(
                infoPanel,
                "Vacancies",
                application[25]
        );


        addInfo(
                infoPanel,
                "Drive Date",
                application[27]
        );


        addInfo(
                infoPanel,
                "Drive Time",
                application[28]
        );


        addInfo(
                infoPanel,
                "Venue",
                application[29]
        );


        addInfo(
                infoPanel,
                "Registration Deadline",
                application[30]
        );


        addInfo(
                infoPanel,
                "Application Date",
                application[31]
        );


        addInfo(
                infoPanel,
                "Current Status",
                application[32]
        );


        JScrollPane scrollPane =
                new JScrollPane(
                        infoPanel
                );


        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        JButton closeButton =
                new JButton(
                        "CLOSE"
                );


        closeButton.addActionListener(
                e -> dialog.dispose()
        );


        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );


        buttonPanel.add(
                closeButton
        );


        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        dialog.setContentPane(
                mainPanel
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // UPDATE STATUS
    // =========================================================

    private void updateSelectedStatus() {

        int row =
                applicationTable
                        .getSelectedRow();


        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an application first."
            );

            return;
        }


        int applicationId =
                ((Number)
                        tableModel.getValueAt(
                                row,
                                0
                        )).intValue();


        String currentStatus =
                String.valueOf(
                        tableModel.getValueAt(
                                row,
                                11
                        )
                );


        String[] statuses = {

                "APPLIED",

                "SHORTLISTED",

                "ASSESSMENT",

                "INTERVIEW",

                "SELECTED",

                "REJECTED",

                "WITHDRAWN"
        };


        String newStatus =
                (String)
                        JOptionPane.showInputDialog(
                                this,
                                "Select the new application status:",
                                "Update Application Status",
                                JOptionPane.PLAIN_MESSAGE,
                                null,
                                statuses,
                                currentStatus
                        );


        if (newStatus == null) {

            return;
        }


        boolean updated =
                applicationDAO.updateStatus(
                        applicationId,
                        newStatus
                );


        if (updated) {

            JOptionPane.showMessageDialog(
                    this,
                    "Application status updated successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );


            loadApplications();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to update application status.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =========================================================
    // HELPER
    // =========================================================

    private void addInfo(
            JPanel panel,
            String label,
            Object value
    ) {

        JLabel labelComponent =
                new JLabel(
                        label + ":"
                );


        labelComponent.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );


        panel.add(
                labelComponent
        );


        panel.add(
                new JLabel(
                        safe(value)
                )
        );
    }


    private String safe(
            Object value
    ) {

        if (value == null) {

            return "Not Provided";
        }


        String text =
                String.valueOf(value);


        if (
                text.trim().isEmpty()
        ) {

            return "Not Provided";
        }


        return text;
    }
}