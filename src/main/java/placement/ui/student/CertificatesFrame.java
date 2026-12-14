package placement.ui.student;

import placement.dao.CertificatesDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CertificatesFrame extends JFrame {

    private final String username;

    private JTextField certificateNameField;
    private JTextField platformField;
    private JTextField issuerField;
    private JTextField issueDateField;
    private JTextField credentialIdField;
    private JTextField certificateUrlField;

    private JTable certificatesTable;
    private DefaultTableModel tableModel;

    private CertificatesDAO certificatesDAO;


    // ================= CONSTRUCTOR =================

    public CertificatesFrame(String username) {

        this.username = username;

        certificatesDAO =
                new CertificatesDAO();

        setTitle(
                "Certificates - Smart Placement Management System"
        );

        setSize(1200, 700);

        setMinimumSize(
                new Dimension(850, 550)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(true);


        // ================= MAIN PANEL =================

        JPanel mainPanel =
                new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );


        // ================= HEADER =================

        JLabel titleLabel =
                new JLabel("CERTIFICATES");

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        JLabel subtitleLabel =
                new JLabel(
                        "Manage NPTEL, Coursera and other certifications"
                );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        JPanel headerPanel =
                new JPanel();

        headerPanel.setLayout(
                new BoxLayout(
                        headerPanel,
                        BoxLayout.Y_AXIS
                )
        );

        headerPanel.add(titleLabel);

        headerPanel.add(
                Box.createVerticalStrut(5)
        );

        headerPanel.add(subtitleLabel);


        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );


        // ================= FORM =================

        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );

        formPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Certificate Details"
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(6, 8, 6, 8);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // Certificate Name

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Certificate Name:"),
                gbc
        );

        certificateNameField =
                new JTextField();

        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                certificateNameField,
                gbc
        );


        // Platform

        gbc.gridx = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Platform:"),
                gbc
        );

        platformField =
                new JTextField();

        gbc.gridx = 3;
        gbc.weightx = 1;

        formPanel.add(
                platformField,
                gbc
        );


        // Issuer

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Issuer:"),
                gbc
        );

        issuerField =
                new JTextField();

        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                issuerField,
                gbc
        );


        // Issue Date

        gbc.gridx = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Issue Date:"),
                gbc
        );

        issueDateField =
                new JTextField();

        issueDateField.setToolTipText(
                "Format: YYYY-MM-DD"
        );

        gbc.gridx = 3;
        gbc.weightx = 1;

        formPanel.add(
                issueDateField,
                gbc
        );


        // Credential ID

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Credential ID:"),
                gbc
        );

        credentialIdField =
                new JTextField();

        gbc.gridx = 1;
        gbc.weightx = 1;

        formPanel.add(
                credentialIdField,
                gbc
        );


        // Certificate URL

        gbc.gridx = 2;
        gbc.weightx = 0;

        formPanel.add(
                new JLabel("Certificate URL:"),
                gbc
        );

        certificateUrlField =
                new JTextField();

        gbc.gridx = 3;
        gbc.weightx = 1;

        formPanel.add(
                certificateUrlField,
                gbc
        );


        // ================= BUTTONS =================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT
                        )
                );

        JButton addButton =
                new JButton("ADD CERTIFICATE");

        JButton updateButton =
                new JButton("UPDATE");

        JButton deleteButton =
                new JButton("DELETE");

        JButton clearButton =
                new JButton("CLEAR");

        JButton closeButton =
                new JButton("CLOSE");


        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(closeButton);


        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 4;
        gbc.weightx = 1;

        formPanel.add(
                buttonPanel,
                gbc
        );


        mainPanel.add(
                formPanel,
                BorderLayout.NORTH
        );


        // ================= TABLE =================

        tableModel =
                new DefaultTableModel(
                        new Object[]{
                                "ID",
                                "Certificate",
                                "Platform",
                                "Issuer",
                                "Issue Date",
                                "Credential ID",
                                "Certificate URL"
                        },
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


        certificatesTable =
                new JTable(tableModel);

        certificatesTable.setRowHeight(30);

        certificatesTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        certificatesTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );


        JScrollPane scrollPane =
                new JScrollPane(
                        certificatesTable
                );

        scrollPane.setBorder(
                BorderFactory.createTitledBorder(
                        "My Certificates"
                )
        );


        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // ================= ACTIONS =================

        addButton.addActionListener(
                e -> addCertificate()
        );

        updateButton.addActionListener(
                e -> updateCertificate()
        );

        deleteButton.addActionListener(
                e -> deleteCertificate()
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        closeButton.addActionListener(
                e -> dispose()
        );


        // ================= TABLE SELECTION =================

        certificatesTable
                .getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        int row =
                                certificatesTable
                                        .getSelectedRow();

                        if (row >= 0) {

                            certificateNameField.setText(
                                    getValue(row, 1)
                            );

                            platformField.setText(
                                    getValue(row, 2)
                            );

                            issuerField.setText(
                                    getValue(row, 3)
                            );

                            issueDateField.setText(
                                    getValue(row, 4)
                            );

                            credentialIdField.setText(
                                    getValue(row, 5)
                            );

                            certificateUrlField.setText(
                                    getValue(row, 6)
                            );
                        }
                    }
                });


        add(mainPanel);

        loadCertificates();
    }


    // ================= GET TABLE VALUE =================

    private String getValue(
            int row,
            int column) {

        Object value =
                tableModel.getValueAt(
                        row,
                        column
                );

        return value == null
                ? ""
                : value.toString();
    }


    // ================= LOAD =================

    private void loadCertificates() {

        tableModel.setRowCount(0);

        List<Object[]> certificates =
                certificatesDAO
                        .getCertificates(username);

        for (Object[] certificate :
                certificates) {

            tableModel.addRow(
                    certificate
            );
        }
    }


    // ================= VALIDATION =================

    private boolean validateFields() {

        String name =
                certificateNameField
                        .getText()
                        .trim();

        String issueDate =
                issueDateField
                        .getText()
                        .trim();


        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Certificate name is required.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }


        if (!issueDate.isEmpty()) {

            try {

                java.sql.Date.valueOf(
                        issueDate
                );

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Issue date must be in YYYY-MM-DD format.",
                        "Invalid Date",
                        JOptionPane.WARNING_MESSAGE
                );

                return false;
            }
        }

        return true;
    }


    // ================= ADD =================

    private void addCertificate() {

        if (!validateFields()) {
            return;
        }


        boolean success =
                certificatesDAO.addCertificate(

                        username,

                        certificateNameField
                                .getText()
                                .trim(),

                        platformField
                                .getText()
                                .trim(),

                        issuerField
                                .getText()
                                .trim(),

                        issueDateField
                                .getText()
                                .trim(),

                        credentialIdField
                                .getText()
                                .trim(),

                        certificateUrlField
                                .getText()
                                .trim()
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Certificate added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadCertificates();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to add certificate.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= UPDATE =================

    private void updateCertificate() {

        int row =
                certificatesTable
                        .getSelectedRow();


        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a certificate to update.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        if (!validateFields()) {
            return;
        }


        int certificateId =
                Integer.parseInt(
                        getValue(row, 0)
                );


        boolean success =
                certificatesDAO
                        .updateCertificate(

                                certificateId,

                                certificateNameField
                                        .getText()
                                        .trim(),

                                platformField
                                        .getText()
                                        .trim(),

                                issuerField
                                        .getText()
                                        .trim(),

                                issueDateField
                                        .getText()
                                        .trim(),

                                credentialIdField
                                        .getText()
                                        .trim(),

                                certificateUrlField
                                        .getText()
                                        .trim()
                        );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Certificate updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadCertificates();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to update certificate.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= DELETE =================

    private void deleteCertificate() {

        int row =
                certificatesTable
                        .getSelectedRow();


        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a certificate to delete.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        String certificateName =
                getValue(row, 1);


        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete certificate: "
                                + certificateName
                                + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (choice != JOptionPane.YES_OPTION) {
            return;
        }


        int certificateId =
                Integer.parseInt(
                        getValue(row, 0)
                );


        boolean success =
                certificatesDAO
                        .deleteCertificate(
                                certificateId
                        );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Certificate deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

            loadCertificates();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to delete certificate.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= CLEAR =================

    private void clearFields() {

        certificateNameField.setText("");
        platformField.setText("");
        issuerField.setText("");
        issueDateField.setText("");
        credentialIdField.setText("");
        certificateUrlField.setText("");

        certificatesTable.clearSelection();
    }
}