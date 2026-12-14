package placement.ui.placement;

import placement.dao.PlacementCompanyDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class PlacementCompaniesFrame extends JFrame {

    private JTextField searchField;

    private JTable companyTable;
    private DefaultTableModel tableModel;

    private final PlacementCompanyDAO companyDAO =
            new PlacementCompanyDAO();

    private final String username;


    public PlacementCompaniesFrame(String username) {

        this.username = username;

        setTitle("Company Management - Placement Cell");

        setSize(1350, 780);
        setMinimumSize(
                new Dimension(1000, 650)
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
                new JPanel(new BorderLayout(15, 15));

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
                new JPanel(new BorderLayout());

        JLabel title =
                new JLabel("COMPANY MANAGEMENT");

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        JLabel subtitle =
                new JLabel(
                        "Manage companies and their placement requirements"
                );

        subtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        JPanel titlePanel =
                new JPanel();

        titlePanel.setLayout(
                new BoxLayout(
                        titlePanel,
                        BoxLayout.Y_AXIS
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
        // SEARCH
        // -----------------------------------------------------

        JPanel searchPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT
                        )
                );

        searchPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Search Companies"
                )
        );

        searchPanel.add(
                new JLabel("Search:")
        );

        searchField =
                new JTextField(25);

        searchPanel.add(searchField);


        JButton searchButton =
                new JButton("SEARCH");

        searchButton.addActionListener(
                e -> loadCompanies()
        );

        searchPanel.add(searchButton);


        JButton resetButton =
                new JButton("RESET");

        resetButton.addActionListener(e -> {

            searchField.setText("");

            loadCompanies();
        });

        searchPanel.add(resetButton);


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
                searchPanel,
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
                "ID",
                "Company",
                "Industry",
                "Website",
                "Company Email",
                "HR Name",
                "HR Email",
                "HR Phone",
                "Location",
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


        companyTable =
                new JTable(tableModel);

        companyTable.setRowHeight(28);

        companyTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );

        companyTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        companyTable.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            java.awt.event.MouseEvent e
                    ) {

                        if (e.getClickCount() == 2) {
                            viewSelectedCompany();
                        }
                    }
                }
        );


        JScrollPane tableScroll =
                new JScrollPane(companyTable);

        tableScroll.setBorder(
                BorderFactory.createTitledBorder(
                        "Registered Companies"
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


        JButton addButton =
                new JButton("ADD COMPANY");

        addButton.addActionListener(
                e -> showCompanyDialog(false)
        );


        JButton viewButton =
                new JButton("VIEW DETAILS");

        viewButton.addActionListener(
                e -> viewSelectedCompany()
        );


        JButton editButton =
                new JButton("EDIT COMPANY");

        editButton.addActionListener(
                e -> showCompanyDialog(true)
        );


        JButton deleteButton =
                new JButton("DELETE COMPANY");

        deleteButton.addActionListener(
                e -> deleteSelectedCompany()
        );


        JButton refreshButton =
                new JButton("REFRESH");

        refreshButton.addActionListener(
                e -> loadCompanies()
        );


        JButton closeButton =
                new JButton("CLOSE");

        closeButton.addActionListener(
                e -> dispose()
        );


        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(closeButton);


        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        setContentPane(mainPanel);
    }


    // =========================================================
    // LOAD COMPANIES
    // =========================================================

    private void loadCompanies() {

        tableModel.setRowCount(0);

        List<Object[]> companies =
                companyDAO.getCompanies(
                        searchField.getText()
                );

        for (Object[] company : companies) {

            tableModel.addRow(company);
        }
    }


    // =========================================================
    // VIEW COMPANY
    // =========================================================

    private void viewSelectedCompany() {

        int row =
                companyTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a company first.",
                    "No Company Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        int companyId =
                ((Number) tableModel.getValueAt(
                        row,
                        0
                )).intValue();


        showCompanyDetails(companyId);
    }


    // =========================================================
    // COMPANY DETAILS
    // =========================================================

    private void showCompanyDetails(
            int companyId
    ) {

        Object[] company =
                companyDAO.getCompany(
                        companyId
                );

        if (company == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Company details not found.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }


        JDialog dialog =
                new JDialog(
                        this,
                        "Company Details",
                        true
                );

        dialog.setSize(950, 700);
        dialog.setMinimumSize(
                new Dimension(750, 550)
        );

        dialog.setLocationRelativeTo(this);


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


        JTabbedPane tabs =
                new JTabbedPane();


        // -----------------------------------------------------
        // COMPANY INFORMATION
        // -----------------------------------------------------

        JPanel infoPanel =
                new JPanel(
                        new GridLayout(
                                0,
                                2,
                                10,
                                10
                        )
                );

        infoPanel.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );


        addInfo(
                infoPanel,
                "Company ID",
                company[0]
        );

        addInfo(
                infoPanel,
                "Company Name",
                company[1]
        );

        addInfo(
                infoPanel,
                "Industry",
                company[2]
        );

        addInfo(
                infoPanel,
                "Website",
                company[3]
        );

        addInfo(
                infoPanel,
                "Company Email",
                company[4]
        );

        addInfo(
                infoPanel,
                "HR Name",
                company[5]
        );

        addInfo(
                infoPanel,
                "HR Email",
                company[6]
        );

        addInfo(
                infoPanel,
                "HR Phone",
                company[7]
        );

        addInfo(
                infoPanel,
                "Location",
                company[8]
        );

        addInfo(
                infoPanel,
                "Status",
                company[10]
        );


        JTextArea descriptionArea =
                new JTextArea(
                        safe(company[9])
                );

        descriptionArea.setEditable(false);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);


        JPanel descriptionPanel =
                new JPanel(
                        new BorderLayout(5, 5)
                );

        descriptionPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Company Description"
                )
        );

        descriptionPanel.add(
                new JScrollPane(
                        descriptionArea
                ),
                BorderLayout.CENTER
        );


        JPanel companyTab =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        companyTab.add(
                new JScrollPane(infoPanel),
                BorderLayout.CENTER
        );

        companyTab.add(
                descriptionPanel,
                BorderLayout.SOUTH
        );


        tabs.addTab(
                "COMPANY INFORMATION",
                companyTab
        );


        // -----------------------------------------------------
        // REQUIREMENTS
        // -----------------------------------------------------

        List<Object[]> requirements =
                companyDAO.getRequirements(
                        companyId
                );


        String[] requirementColumns = {
                "ID",
                "Job Role",
                "Min CGPA",
                "10th %",
                "12th %",
                "Max Active BL",
                "Max Total BL",
                "Graduation",
                "Departments",
                "Required Skills",
                "Preferred Skills",
                "CTC",
                "Vacancies"
        };


        DefaultTableModel requirementModel =
                new DefaultTableModel(
                        requirementColumns,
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


        for (Object[] requirement :
                requirements) {

            requirementModel.addRow(
                    requirement
            );
        }


        JTable requirementTable =
                new JTable(
                        requirementModel
                );

        requirementTable.setRowHeight(28);

        requirementTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );


        JPanel requirementPanel =
                new JPanel(
                        new BorderLayout(10, 10)
                );


        requirementPanel.add(
                new JScrollPane(
                        requirementTable
                ),
                BorderLayout.CENTER
        );


        JPanel requirementButtons =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );


        JButton addRequirementButton =
                new JButton(
                        "ADD REQUIREMENT"
                );

        addRequirementButton.addActionListener(
                e -> {

                    showRequirementDialog(
                            companyId,
                            dialog
                    );

                    dialog.dispose();

                    showCompanyDetails(
                            companyId
                    );
                }
        );


        JButton deleteRequirementButton =
                new JButton(
                        "DELETE REQUIREMENT"
                );

        deleteRequirementButton.addActionListener(
                e -> {

                    int selected =
                            requirementTable
                                    .getSelectedRow();

                    if (selected == -1) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Select a requirement first."
                        );

                        return;
                    }


                    int requirementId =
                            ((Number)
                                    requirementModel
                                            .getValueAt(
                                                    selected,
                                                    0
                                            ))
                                    .intValue();


                    int choice =
                            JOptionPane.showConfirmDialog(
                                    dialog,
                                    "Delete this job requirement?",
                                    "Confirm",
                                    JOptionPane.YES_NO_OPTION
                            );


                    if (choice ==
                            JOptionPane.YES_OPTION) {

                        if (companyDAO
                                .deleteRequirement(
                                        requirementId
                                )) {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Requirement deleted."
                            );

                            dialog.dispose();

                            showCompanyDetails(
                                    companyId
                            );
                        }
                    }
                }
        );


        requirementButtons.add(
                addRequirementButton
        );

        requirementButtons.add(
                deleteRequirementButton
        );


        requirementPanel.add(
                requirementButtons,
                BorderLayout.SOUTH
        );


        tabs.addTab(
                "JOB REQUIREMENTS",
                requirementPanel
        );


        mainPanel.add(
                tabs,
                BorderLayout.CENTER
        );


        JButton closeButton =
                new JButton("CLOSE");

        closeButton.addActionListener(
                e -> dialog.dispose()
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


        dialog.setContentPane(
                mainPanel
        );

        dialog.setVisible(true);
    }


    // =========================================================
    // ADD / EDIT COMPANY
    // =========================================================

    private void showCompanyDialog(
            boolean edit
    ) {

        int companyId = -1;

        Object[] existing = null;


        if (edit) {

            int row =
                    companyTable.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a company first."
                );

                return;
            }

            companyId =
                    ((Number)
                            tableModel.getValueAt(
                                    row,
                                    0
                            )).intValue();

            existing =
                    companyDAO.getCompany(
                            companyId
                    );
        }


        JDialog dialog =
                new JDialog(
                        this,
                        edit
                                ? "Edit Company"
                                : "Add Company",
                        true
                );

        dialog.setSize(650, 650);
        dialog.setMinimumSize(
                new Dimension(550, 550)
        );

        dialog.setLocationRelativeTo(this);


        JPanel form =
                new JPanel(
                        new GridBagLayout()
                );

        form.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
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


        JTextField nameField =
                new JTextField();

        JTextField industryField =
                new JTextField();

        JTextField websiteField =
                new JTextField();

        JTextField companyEmailField =
                new JTextField();

        JTextField hrNameField =
                new JTextField();

        JTextField hrEmailField =
                new JTextField();

        JTextField hrPhoneField =
                new JTextField();

        JTextField locationField =
                new JTextField();

        JTextArea descriptionField =
                new JTextArea(5, 30);

        descriptionField.setLineWrap(true);
        descriptionField.setWrapStyleWord(true);


        JComboBox<String> statusCombo =
                new JComboBox<>(
                        new String[]{
                                "ACTIVE",
                                "INACTIVE"
                        }
                );


        if (existing != null) {

            nameField.setText(
                    safe(existing[1])
            );

            industryField.setText(
                    safe(existing[2])
            );

            websiteField.setText(
                    safe(existing[3])
            );

            companyEmailField.setText(
                    safe(existing[4])
            );

            hrNameField.setText(
                    safe(existing[5])
            );

            hrEmailField.setText(
                    safe(existing[6])
            );

            hrPhoneField.setText(
                    safe(existing[7])
            );

            locationField.setText(
                    safe(existing[8])
            );

            descriptionField.setText(
                    safe(existing[9])
            );

            statusCombo.setSelectedItem(
                    safe(existing[10])
            );
        }


        int row = 0;


        addFormRow(
                form,
                gbc,
                row++,
                "Company Name *",
                nameField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Industry",
                industryField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Website",
                websiteField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Company Email",
                companyEmailField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "HR Name",
                hrNameField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "HR Email",
                hrEmailField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "HR Phone",
                hrPhoneField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Location",
                locationField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Status",
                statusCombo
        );


        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;

        form.add(
                new JLabel("Description"),
                gbc
        );


        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;

        form.add(
                new JScrollPane(
                        descriptionField
                ),
                gbc
        );


        JButton saveButton =
                new JButton(
                        edit
                                ? "UPDATE COMPANY"
                                : "ADD COMPANY"
                );


        JButton cancelButton =
                new JButton("CANCEL");

        final int selectedCompanyId = companyId;
        saveButton.addActionListener(
                e -> {

                    String companyName =
                            nameField
                                    .getText()
                                    .trim();

                    if (companyName.isEmpty()) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Company name is required."
                        );

                        return;
                    }


                    boolean success;


                    if (edit) {

                        success =
                                companyDAO.updateCompany(
                                        selectedCompanyId,
                                        companyName,
                                        industryField
                                                .getText()
                                                .trim(),
                                        websiteField
                                                .getText()
                                                .trim(),
                                        companyEmailField
                                                .getText()
                                                .trim(),
                                        hrNameField
                                                .getText()
                                                .trim(),
                                        hrEmailField
                                                .getText()
                                                .trim(),
                                        hrPhoneField
                                                .getText()
                                                .trim(),
                                        locationField
                                                .getText()
                                                .trim(),
                                        descriptionField
                                                .getText()
                                                .trim(),
                                        String.valueOf(
                                                statusCombo
                                                        .getSelectedItem()
                                        )
                                );

                    } else {

                        success =
                                companyDAO.addCompany(
                                        companyName,
                                        industryField
                                                .getText()
                                                .trim(),
                                        websiteField
                                                .getText()
                                                .trim(),
                                        companyEmailField
                                                .getText()
                                                .trim(),
                                        hrNameField
                                                .getText()
                                                .trim(),
                                        hrEmailField
                                                .getText()
                                                .trim(),
                                        hrPhoneField
                                                .getText()
                                                .trim(),
                                        locationField
                                                .getText()
                                                .trim(),
                                        descriptionField
                                                .getText()
                                                .trim()
                                );
                    }


                    if (success) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                edit
                                        ? "Company updated successfully."
                                        : "Company added successfully.",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE
                        );

                        dialog.dispose();

                        loadCompanies();

                    } else {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Unable to save company.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
        );


        cancelButton.addActionListener(
                e -> dialog.dispose()
        );


        JPanel buttons =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );

        buttons.add(saveButton);
        buttons.add(cancelButton);


        JPanel main =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        main.setBorder(
                new EmptyBorder(
                        10,
                        10,
                        10,
                        10
                )
        );

        main.add(
                new JScrollPane(form),
                BorderLayout.CENTER
        );

        main.add(
                buttons,
                BorderLayout.SOUTH
        );


        dialog.setContentPane(main);

        dialog.setVisible(true);
    }


    // =========================================================
    // ADD REQUIREMENT
    // =========================================================

    private void showRequirementDialog(
            int companyId,
            JDialog parent
    ) {

        JDialog dialog =
                new JDialog(
                        parent,
                        "Add Job Requirement",
                        true
                );

        dialog.setSize(650, 750);
        dialog.setMinimumSize(
                new Dimension(550, 600)
        );

        dialog.setLocationRelativeTo(parent);


        JPanel form =
                new JPanel(
                        new GridBagLayout()
                );

        form.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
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


        JTextField roleField =
                new JTextField();

        JTextArea descriptionField =
                new JTextArea(4, 30);

        JTextField cgpaField =
                new JTextField("0");

        JTextField tenthField =
                new JTextField("0");

        JTextField twelfthField =
                new JTextField("0");

        JTextField activeBacklogsField =
                new JTextField("0");

        JTextField totalBacklogsField =
                new JTextField("0");

        JTextField graduationField =
                new JTextField();

        JTextField departmentsField =
                new JTextField();

        JTextField requiredSkillsField =
                new JTextField();

        JTextField preferredSkillsField =
                new JTextField();

        JTextField ctcField =
                new JTextField("0");

        JTextField vacanciesField =
                new JTextField("0");


        descriptionField.setLineWrap(true);
        descriptionField.setWrapStyleWord(true);


        int row = 0;


        addFormRow(
                form,
                gbc,
                row++,
                "Job Role *",
                roleField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Min CGPA",
                cgpaField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Min 10th %",
                tenthField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Min 12th %",
                twelfthField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Max Active Backlogs",
                activeBacklogsField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Max Total Backlogs",
                totalBacklogsField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Graduation Year",
                graduationField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Eligible Departments",
                departmentsField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Required Skills",
                requiredSkillsField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Preferred Skills",
                preferredSkillsField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "CTC",
                ctcField
        );

        addFormRow(
                form,
                gbc,
                row++,
                "Vacancies",
                vacanciesField
        );


        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;

        form.add(
                new JLabel("Job Description"),
                gbc
        );


        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill =
                GridBagConstraints.BOTH;

        form.add(
                new JScrollPane(
                        descriptionField
                ),
                gbc
        );


        JButton saveButton =
                new JButton(
                        "ADD REQUIREMENT"
                );

        JButton cancelButton =
                new JButton("CANCEL");


        saveButton.addActionListener(
                e -> {

                    String role =
                            roleField
                                    .getText()
                                    .trim();

                    if (role.isEmpty()) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Job role is required."
                        );

                        return;
                    }


                    try {

                        double cgpa =
                                Double.parseDouble(
                                        cgpaField
                                                .getText()
                                                .trim()
                                );

                        double tenth =
                                Double.parseDouble(
                                        tenthField
                                                .getText()
                                                .trim()
                                );

                        double twelfth =
                                Double.parseDouble(
                                        twelfthField
                                                .getText()
                                                .trim()
                                );

                        int activeBacklogs =
                                Integer.parseInt(
                                        activeBacklogsField
                                                .getText()
                                                .trim()
                                );

                        int totalBacklogs =
                                Integer.parseInt(
                                        totalBacklogsField
                                                .getText()
                                                .trim()
                                );


                        Integer graduationYear =
                                null;

                        if (!graduationField
                                .getText()
                                .trim()
                                .isEmpty()) {

                            graduationYear =
                                    Integer.parseInt(
                                            graduationField
                                                    .getText()
                                                    .trim()
                                    );
                        }


                        double ctc =
                                Double.parseDouble(
                                        ctcField
                                                .getText()
                                                .trim()
                                );

                        int vacancies =
                                Integer.parseInt(
                                        vacanciesField
                                                .getText()
                                                .trim()
                                );


                        if (cgpa < 0 || cgpa > 10) {
                            throw new NumberFormatException();
                        }

                        if (tenth < 0 || tenth > 100) {
                            throw new NumberFormatException();
                        }

                        if (twelfth < 0 || twelfth > 100) {
                            throw new NumberFormatException();
                        }

                        if (activeBacklogs < 0
                                || totalBacklogs < 0
                                || vacancies < 0
                                || ctc < 0) {

                            throw new NumberFormatException();
                        }


                        if (activeBacklogs >
                                totalBacklogs) {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Active backlogs cannot be greater than total backlogs."
                            );

                            return;
                        }


                        boolean success =
                                companyDAO.addRequirement(
                                        companyId,
                                        role,
                                        descriptionField
                                                .getText()
                                                .trim(),
                                        cgpa,
                                        tenth,
                                        twelfth,
                                        activeBacklogs,
                                        totalBacklogs,
                                        graduationYear,
                                        departmentsField
                                                .getText()
                                                .trim(),
                                        requiredSkillsField
                                                .getText()
                                                .trim(),
                                        preferredSkillsField
                                                .getText()
                                                .trim(),
                                        ctc,
                                        vacancies
                                );


                        if (success) {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Job requirement added successfully."
                            );

                            dialog.dispose();

                        } else {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Unable to add requirement.",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        }


                    } catch (NumberFormatException ex) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Please enter valid numeric values.",
                                "Invalid Input",
                                JOptionPane.WARNING_MESSAGE
                        );
                    }
                }
        );


        cancelButton.addActionListener(
                e -> dialog.dispose()
        );


        JPanel buttons =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );

        buttons.add(saveButton);
        buttons.add(cancelButton);


        JPanel main =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        main.setBorder(
                new EmptyBorder(
                        10,
                        10,
                        10,
                        10
                )
        );

        main.add(
                new JScrollPane(form),
                BorderLayout.CENTER
        );

        main.add(
                buttons,
                BorderLayout.SOUTH
        );


        dialog.setContentPane(main);

        dialog.setVisible(true);
    }


    // =========================================================
    // DELETE COMPANY
    // =========================================================

    private void deleteSelectedCompany() {

        int row =
                companyTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a company first."
            );

            return;
        }


        int companyId =
                ((Number)
                        tableModel.getValueAt(
                                row,
                                0
                        )).intValue();


        String companyName =
                String.valueOf(
                        tableModel.getValueAt(
                                row,
                                1
                        )
                );


        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete " + companyName
                                + "?\n\n"
                                + "Its requirements and related "
                                + "placement records may also be affected.",
                        "Confirm Deletion",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );


        if (choice != JOptionPane.YES_OPTION) {
            return;
        }


        boolean deleted =
                companyDAO.deleteCompany(
                        companyId
                );


        if (deleted) {

            JOptionPane.showMessageDialog(
                    this,
                    "Company deleted successfully."
            );

            loadCompanies();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to delete company.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =========================================================
    // HELPER METHODS
    // =========================================================

    private void addInfo(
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
                        safe(value)
                );

        panel.add(labelComponent);
        panel.add(valueComponent);
    }


    private void addFormRow(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label,
            JComponent component
    ) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        panel.add(
                new JLabel(label),
                gbc
        );


        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(
                component,
                gbc
        );
    }


    private String safe(Object value) {

        if (value == null) {
            return "Not Provided";
        }

        String text =
                String.valueOf(value);

        if (text.trim().isEmpty()) {
            return "Not Provided";
        }

        return text;
    }
}