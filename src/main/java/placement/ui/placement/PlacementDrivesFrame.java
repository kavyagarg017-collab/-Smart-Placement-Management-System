package placement.ui.placement;

import placement.dao.PlacementDriveDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.List;

public class PlacementDrivesFrame extends JFrame {

    private JComboBox<ComboItem> companyCombo;
    private JComboBox<ComboItem> requirementCombo;

    private JTextField driveDateField;
    private JTextField driveTimeField;
    private JTextField venueField;
    private JTextField deadlineField;

    private JComboBox<String> statusCombo;

    private JTextField searchField;

    private JTable driveTable;
    private DefaultTableModel tableModel;

    private int selectedDriveId = -1;

    private final PlacementDriveDAO driveDAO =
            new PlacementDriveDAO();


    public PlacementDrivesFrame(
            String username
    ) {

        setTitle(
                "Placement Drive Management"
        );

        setSize(
                1450,
                820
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

        loadDrives();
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
                        "PLACEMENT DRIVE MANAGEMENT"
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
                        "Create and manage campus placement drives"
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
        // FORM
        // =====================================================

        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );

        formPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Drive Details"
                )
        );


        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        6,
                        6,
                        6,
                        6
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1;


        companyCombo =
                new JComboBox<>();


        requirementCombo =
                new JComboBox<>();


        driveDateField =
                new JTextField();


        driveTimeField =
                new JTextField();


        venueField =
                new JTextField();


        deadlineField =
                new JTextField();


        statusCombo =
                new JComboBox<>(
                        new String[]{
                                "UPCOMING",
                                "ONGOING",
                                "COMPLETED",
                                "CANCELLED"
                        }
                );


        // Row 0

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Company:"),
                gbc
        );


        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                companyCombo,
                gbc
        );


        gbc.gridx = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Job Role:"),
                gbc
        );


        gbc.gridx = 3;
        gbc.weightx = 1;

        formPanel.add(
                requirementCombo,
                gbc
        );


        // Row 1

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel(
                        "Drive Date (YYYY-MM-DD):"
                ),
                gbc
        );


        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                driveDateField,
                gbc
        );


        gbc.gridx = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel(
                        "Drive Time (HH:MM):"
                ),
                gbc
        );


        gbc.gridx = 3;
        gbc.weightx = 1;

        formPanel.add(
                driveTimeField,
                gbc
        );


        // Row 2

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Venue:"),
                gbc
        );


        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                venueField,
                gbc
        );


        gbc.gridx = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel(
                        "Registration Deadline:"
                ),
                gbc
        );


        gbc.gridx = 3;
        gbc.weightx = 1;

        formPanel.add(
                deadlineField,
                gbc
        );


        // Row 3

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Status:"),
                gbc
        );


        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                statusCombo,
                gbc
        );


        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT
                        )
                );


        JButton addButton =
                new JButton(
                        "ADD DRIVE"
                );


        JButton updateButton =
                new JButton(
                        "UPDATE"
                );


        JButton deleteButton =
                new JButton(
                        "DELETE"
                );


        JButton clearButton =
                new JButton(
                        "CLEAR"
                );


        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);


        gbc.gridx = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1;

        formPanel.add(
                buttonPanel,
                gbc
        );


        mainPanel.add(
                formPanel,
                BorderLayout.NORTH
        );


        // =====================================================
        // SEARCH
        // =====================================================

        JPanel searchPanel =
                new JPanel(
                        new BorderLayout(
                                8,
                                8
                        )
                );


        searchPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Search Drives"
                )
        );


        searchField =
                new JTextField();


        JButton searchButton =
                new JButton(
                        "SEARCH"
                );


        JButton showAllButton =
                new JButton(
                        "SHOW ALL"
                );


        searchPanel.add(
                new JLabel(
                        "Company / Job Role / Venue:"
                ),
                BorderLayout.WEST
        );


        searchPanel.add(
                searchField,
                BorderLayout.CENTER
        );


        JPanel searchButtons =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );


        searchButtons.add(
                searchButton
        );

        searchButtons.add(
                showAllButton
        );


        searchPanel.add(
                searchButtons,
                BorderLayout.EAST
        );


        // =====================================================
        // TABLE
        // =====================================================

        String[] columns = {

                "Drive ID",

                "Company",

                "Job Role",

                "CTC",

                "Vacancies",

                "Drive Date",

                "Drive Time",

                "Venue",

                "Registration Deadline",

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


        driveTable =
                new JTable(
                        tableModel
                );


        driveTable.setRowHeight(
                28
        );


        driveTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        driveTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );


        JScrollPane tableScroll =
                new JScrollPane(
                        driveTable
                );


        JPanel centerPanel =
                new JPanel(
                        new BorderLayout(
                                0,
                                10
                        )
                );


        centerPanel.add(
                searchPanel,
                BorderLayout.NORTH
        );


        centerPanel.add(
                tableScroll,
                BorderLayout.CENTER
        );


        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );


        // =====================================================
        // BOTTOM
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


        // =====================================================
        // LISTENERS
        // =====================================================

        companyCombo.addActionListener(
                e -> loadRequirements()
        );


        addButton.addActionListener(
                e -> addDrive()
        );


        updateButton.addActionListener(
                e -> updateDrive()
        );


        deleteButton.addActionListener(
                e -> deleteDrive()
        );


        clearButton.addActionListener(
                e -> clearForm()
        );


        searchButton.addActionListener(
                e -> searchDrives()
        );


        showAllButton.addActionListener(
                e -> {

                    searchField.setText("");

                    loadDrives();
                }
        );


        driveTable
                .getSelectionModel()
                .addListSelectionListener(
                        e -> loadSelectedDrive()
                );
    }


    // =========================================================
    // LOAD COMPANIES
    // =========================================================

    private void loadCompanies() {

        companyCombo.removeAllItems();


        List<Object[]> companies =
                driveDAO.getCompanies();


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
                companyCombo.getItemCount()
                        > 0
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

            return;
        }


        List<Object[]> requirements =
                driveDAO.getRequirements(
                        company.id
                );


        for (
                Object[] requirement :
                requirements
        ) {

            String text =
                    String.valueOf(
                            requirement[1]
                    )
                            + " | CTC: "
                            + String.valueOf(
                            requirement[2]
                    )
                            + " | Vacancies: "
                            + requirement[3];


            requirementCombo.addItem(
                    new ComboItem(
                            ((Number)
                                    requirement[0])
                                    .intValue(),

                            text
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
        }
    }


    // =========================================================
    // LOAD DRIVES
    // =========================================================

    private void loadDrives() {

        tableModel.setRowCount(0);

        selectedDriveId = -1;


        List<Object[]> drives =
                driveDAO.getAllDrives();


        for (
                Object[] drive :
                drives
        ) {

            tableModel.addRow(
                    new Object[]{

                            drive[0],

                            drive[3],

                            drive[4],

                            formatValue(
                                    drive[5]
                            ),

                            drive[6],

                            drive[7],

                            drive[8],

                            drive[9],

                            drive[10],

                            drive[11]
                    }
            );
        }
    }


    // =========================================================
    // ADD DRIVE
    // =========================================================

    private void addDrive() {

        try {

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

                showWarning(
                        "Please select company and job role."
                );

                return;
            }


            Date driveDate =
                    Date.valueOf(
                            driveDateField
                                    .getText()
                                    .trim()
                    );


            Time driveTime =
                    Time.valueOf(
                            convertTime(
                                    driveTimeField
                                            .getText()
                                            .trim()
                            )
                    );


            String venue =
                    venueField
                            .getText()
                            .trim();


            Date deadline =
                    Date.valueOf(
                            deadlineField
                                    .getText()
                                    .trim()
                    );


            if (venue.isEmpty()) {

                showWarning(
                        "Please enter the venue."
                );

                return;
            }


            String status =
                    String.valueOf(
                            statusCombo
                                    .getSelectedItem()
                    );


            boolean success =
                    driveDAO.addDrive(
                            company.id,
                            requirement.id,
                            driveDate,
                            driveTime,
                            venue,
                            deadline,
                            status
                    );


            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Placement drive added successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );


                loadDrives();

                clearForm();

            } else {

                showError(
                        "Unable to add placement drive."
                );
            }

        } catch (IllegalArgumentException e) {

            showWarning(
                    "Please check the date and time format.\n\n"
                            + "Date: YYYY-MM-DD\n"
                            + "Time: HH:MM"
            );
        }
    }


    // =========================================================
    // UPDATE DRIVE
    // =========================================================

    private void updateDrive() {

        if (selectedDriveId == -1) {

            showWarning(
                    "Please select a drive from the table first."
            );

            return;
        }


        try {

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

                showWarning(
                        "Please select company and job role."
                );

                return;
            }


            Date driveDate =
                    Date.valueOf(
                            driveDateField
                                    .getText()
                                    .trim()
                    );


            Time driveTime =
                    Time.valueOf(
                            convertTime(
                                    driveTimeField
                                            .getText()
                                            .trim()
                            )
                    );


            String venue =
                    venueField
                            .getText()
                            .trim();


            Date deadline =
                    Date.valueOf(
                            deadlineField
                                    .getText()
                                    .trim()
                    );


            String status =
                    String.valueOf(
                            statusCombo
                                    .getSelectedItem()
                    );


            boolean success =
                    driveDAO.updateDrive(
                            selectedDriveId,
                            company.id,
                            requirement.id,
                            driveDate,
                            driveTime,
                            venue,
                            deadline,
                            status
                    );


            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Placement drive updated successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );


                loadDrives();

                clearForm();

            } else {

                showError(
                        "Unable to update placement drive."
                );
            }

        } catch (IllegalArgumentException e) {

            showWarning(
                    "Please check the date and time format."
            );
        }
    }


    // =========================================================
    // DELETE DRIVE
    // =========================================================

    private void deleteDrive() {

        if (selectedDriveId == -1) {

            showWarning(
                    "Please select a drive first."
            );

            return;
        }


        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this placement drive?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (
                choice !=
                        JOptionPane.YES_OPTION
        ) {

            return;
        }


        boolean success =
                driveDAO.deleteDrive(
                        selectedDriveId
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Placement drive deleted successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );


            loadDrives();

            clearForm();

        } else {

            showError(
                    "Unable to delete placement drive."
            );
        }
    }


    // =========================================================
    // LOAD SELECTED DRIVE
    // =========================================================

    private void loadSelectedDrive() {

        int row =
                driveTable.getSelectedRow();


        if (row < 0) {

            return;
        }


        selectedDriveId =
                ((Number)
                        tableModel
                                .getValueAt(
                                        row,
                                        0
                                ))
                        .intValue();


        String companyName =
                String.valueOf(
                        tableModel
                                .getValueAt(
                                        row,
                                        1
                                )
                );


        String jobRole =
                String.valueOf(
                        tableModel
                                .getValueAt(
                                        row,
                                        2
                                )
                );


        selectComboByText(
                companyCombo,
                companyName
        );


        selectRequirementByRole(
                jobRole
        );


        driveDateField.setText(
                String.valueOf(
                        tableModel
                                .getValueAt(
                                        row,
                                        5
                                )
                )
        );


        String time =
                String.valueOf(
                        tableModel
                                .getValueAt(
                                        row,
                                        6
                                )
                );


        if (
                !time.equals("null")
        ) {

            if (
                    time.length()
                            >= 5
            ) {

                driveTimeField.setText(
                        time.substring(
                                0,
                                5
                        )
                );
            }
        }


        venueField.setText(
                String.valueOf(
                        tableModel
                                .getValueAt(
                                        row,
                                        7
                                )
                )
        );


        deadlineField.setText(
                String.valueOf(
                        tableModel
                                .getValueAt(
                                        row,
                                        8
                                )
                )
        );


        statusCombo.setSelectedItem(
                String.valueOf(
                        tableModel
                                .getValueAt(
                                        row,
                                        9
                                )
                )
        );
    }


    // =========================================================
    // SEARCH
    // =========================================================

    private void searchDrives() {

        String search =
                searchField
                        .getText()
                        .trim()
                        .toLowerCase();


        if (search.isEmpty()) {

            loadDrives();

            return;
        }


        List<Object[]> allDrives =
                driveDAO.getAllDrives();


        tableModel.setRowCount(0);


        for (
                Object[] drive :
                allDrives
        ) {

            String company =
                    String.valueOf(
                            drive[3]
                    ).toLowerCase();


            String role =
                    String.valueOf(
                            drive[4]
                    ).toLowerCase();


            String venue =
                    String.valueOf(
                            drive[9]
                    ).toLowerCase();


            if (
                    company.contains(search)
                            ||
                            role.contains(search)
                            ||
                            venue.contains(search)
            ) {

                tableModel.addRow(
                        new Object[]{

                                drive[0],
                                drive[3],
                                drive[4],
                                formatValue(
                                        drive[5]
                                ),
                                drive[6],
                                drive[7],
                                drive[8],
                                drive[9],
                                drive[10],
                                drive[11]
                        }
                );
            }
        }
    }


    // =========================================================
    // CLEAR
    // =========================================================

    private void clearForm() {

        selectedDriveId = -1;

        driveTable.clearSelection();

        driveDateField.setText("");

        driveTimeField.setText("");

        venueField.setText("");

        deadlineField.setText("");

        statusCombo.setSelectedIndex(0);

        if (
                companyCombo.getItemCount()
                        > 0
        ) {

            companyCombo.setSelectedIndex(0);
        }
    }


    // =========================================================
    // SELECT COMPANY
    // =========================================================

    private void selectComboByText(
            JComboBox<ComboItem> combo,
            String text
    ) {

        for (
                int i = 0;
                i < combo.getItemCount();
                i++
        ) {

            ComboItem item =
                    combo.getItemAt(i);


            if (
                    item.text
                            .equalsIgnoreCase(
                                    text
                            )
            ) {

                combo.setSelectedIndex(i);

                return;
            }
        }
    }


    // =========================================================
    // SELECT REQUIREMENT
    // =========================================================

    private void selectRequirementByRole(
            String role
    ) {

        for (
                int i = 0;
                i < requirementCombo
                        .getItemCount();
                i++
        ) {

            ComboItem item =
                    requirementCombo
                            .getItemAt(i);


            if (
                    item.text
                            .toLowerCase()
                            .startsWith(
                                    role.toLowerCase()
                            )
            ) {

                requirementCombo
                        .setSelectedIndex(i);

                return;
            }
        }
    }


    // =========================================================
    // TIME CONVERSION
    // =========================================================

    private String convertTime(
            String time
    ) {

        if (
                time.matches(
                        "\\d{1,2}:\\d{2}"
                )
        ) {

            String[] parts =
                    time.split(":");


            int hour =
                    Integer.parseInt(
                            parts[0]
                    );


            int minute =
                    Integer.parseInt(
                            parts[1]
                    );


            return String.format(
                    "%02d:%02d:00",
                    hour,
                    minute
            );
        }


        return time;
    }


    // =========================================================
    // FORMAT VALUE
    // =========================================================

    private String formatValue(
            Object value
    ) {

        return value == null
                ? ""
                : String.valueOf(value);
    }


    // =========================================================
    // WARNINGS
    // =========================================================

    private void showWarning(
            String message
    ) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Warning",
                JOptionPane.WARNING_MESSAGE
        );
    }


    private void showError(
            String message
    ) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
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