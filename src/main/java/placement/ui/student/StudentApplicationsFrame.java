package placement.ui.student;

import placement.dao.StudentApplicationsDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentApplicationsFrame extends JFrame {

    private JTable driveTable;
    private JTable applicationTable;

    private DefaultTableModel driveModel;
    private DefaultTableModel applicationModel;

    private final String username;

    private final StudentApplicationsDAO applicationDAO =
            new StudentApplicationsDAO();


    public StudentApplicationsFrame(String username) {

        this.username = username;

        setTitle(
                "Placement Applications - Smart Placement Management System"
        );

        setSize(1200, 750);

        setMinimumSize(
                new Dimension(900, 600)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(true);

        createUI();

        loadDrives();

        loadApplications();
    }


    private void createUI() {

        setLayout(
                new BorderLayout(10, 10)
        );


        // ==========================================
        // HEADER
        // ==========================================

        JLabel titleLabel =
                new JLabel(
                        "PLACEMENT APPLICATIONS"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        JPanel headerPanel =
                new JPanel(new BorderLayout());

        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 20, 10, 20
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
        // TABS
        // ==========================================

        JTabbedPane tabs =
                new JTabbedPane();


        // ==========================================
        // AVAILABLE DRIVES
        // ==========================================

        JPanel drivesPanel =
                new JPanel(
                        new BorderLayout(10, 10)
                );

        String[] driveColumns = {

                "Drive ID",
                "Company",
                "Job Role",
                "CTC",
                "Vacancies",
                "Drive Date",
                "Time",
                "Venue",
                "Deadline",
                "Status"
        };

        driveModel =
                new DefaultTableModel(
                        driveColumns,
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

        driveTable =
                new JTable(driveModel);

        driveTable.setRowHeight(28);

        driveTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane driveScrollPane =
                new JScrollPane(driveTable);

        drivesPanel.add(
                driveScrollPane,
                BorderLayout.CENTER
        );


        JPanel driveButtonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );

        JButton applyButton =
                new JButton("APPLY FOR SELECTED DRIVE");

        JButton refreshButton =
                new JButton("REFRESH");

        driveButtonPanel.add(
                refreshButton
        );

        driveButtonPanel.add(
                applyButton
        );

        drivesPanel.add(
                driveButtonPanel,
                BorderLayout.SOUTH
        );


        tabs.addTab(
                "AVAILABLE DRIVES",
                drivesPanel
        );


        // ==========================================
        // MY APPLICATIONS
        // ==========================================

        JPanel applicationsPanel =
                new JPanel(
                        new BorderLayout(10, 10)
                );

        String[] applicationColumns = {

                "Application ID",
                "Company",
                "Job Role",
                "CTC",
                "Drive Date",
                "Venue",
                "Applied On",
                "Status"
        };

        applicationModel =
                new DefaultTableModel(
                        applicationColumns,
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
                        applicationModel
                );

        applicationTable.setRowHeight(28);

        JScrollPane applicationScrollPane =
                new JScrollPane(
                        applicationTable
                );

        applicationsPanel.add(
                applicationScrollPane,
                BorderLayout.CENTER
        );


        JButton refreshApplicationsButton =
                new JButton("REFRESH");

        JPanel applicationButtonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );

        applicationButtonPanel.add(
                refreshApplicationsButton
        );

        applicationsPanel.add(
                applicationButtonPanel,
                BorderLayout.SOUTH
        );


        tabs.addTab(
                "MY APPLICATIONS",
                applicationsPanel
        );


        add(
                tabs,
                BorderLayout.CENTER
        );


        // ==========================================
        // CLOSE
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

        applyButton.addActionListener(
                e -> applyForSelectedDrive()
        );

        refreshButton.addActionListener(
                e -> loadDrives()
        );

        refreshApplicationsButton.addActionListener(
                e -> loadApplications()
        );

        closeButton.addActionListener(
                e -> dispose()
        );
    }


    // ==========================================
    // LOAD DRIVES
    // ==========================================

    private void loadDrives() {

        driveModel.setRowCount(0);

        List<Object[]> drives =
                applicationDAO.getAvailableDrives();

        for (Object[] drive : drives) {

            driveModel.addRow(
                    new Object[]{

                            drive[0],
                            drive[2],
                            drive[3],
                            drive[4],
                            drive[5],
                            drive[6],
                            drive[7],
                            drive[8],
                            drive[9],
                            drive[10]
                    }
            );
        }
    }


    // ==========================================
    // APPLY
    // ==========================================

    private void applyForSelectedDrive() {

        int selectedRow =
                driveTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a placement drive first.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        List<Object[]> drives =
                applicationDAO.getAvailableDrives();

        if (selectedRow >= drives.size()) {
            return;
        }

        Object[] drive =
                drives.get(selectedRow);


        int driveId =
                ((Number) drive[0]).intValue();

        int companyId =
                ((Number) drive[1]).intValue();

        String companyName =
                String.valueOf(drive[2]);

        String jobRole =
                String.valueOf(drive[3]);


        if (applicationDAO.hasApplied(
                username,
                companyId,
                driveId
        )) {

            JOptionPane.showMessageDialog(
                    this,
                    "You have already applied for this drive.",
                    "Already Applied",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }


        int confirmation =
                JOptionPane.showConfirmDialog(
                        this,
                        "Apply for:\n\n"
                                + companyName
                                + "\n"
                                + jobRole
                                + "\n\n"
                                + "Do you want to continue?",
                        "Confirm Application",
                        JOptionPane.YES_NO_OPTION
                );


        if (confirmation !=
                JOptionPane.YES_OPTION) {

            return;
        }


        boolean success =
                applicationDAO.applyForDrive(
                        username,
                        companyId,
                        driveId
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Application submitted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadApplications();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to submit application.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ==========================================
    // LOAD MY APPLICATIONS
    // ==========================================

    private void loadApplications() {

        applicationModel.setRowCount(0);

        List<Object[]> applications =
                applicationDAO.getMyApplications(
                        username
                );

        for (Object[] application :
                applications) {

            applicationModel.addRow(
                    application
            );
        }
    }
}