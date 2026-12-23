
package view;

import dao.SupplierDAO;
import model.Supplier;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SupplierFrame extends JFrame {

    private JTextField txtName, txtContact;
    private JTextField txtEmail, txtAddress, txtSearch;

    private JTable supplierTable;
    private DefaultTableModel tableModel;

    private SupplierDAO dao = new SupplierDAO();

    
    private final Color BLUE = new Color(37, 99, 235);
    private final Color BG = new Color(242, 246, 252);
    private final Color TEXT = new Color(35, 45, 65);
    private final Color GREY = new Color(100, 116, 139);

    public SupplierFrame() {

        setTitle("Inventory Control System - Suppliers");
        setSize(1150, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(25, 30, 25, 30));

        // HEADER

        JLabel heading = new JLabel("Supplier Management");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 29));
        heading.setForeground(TEXT);

        JLabel subtitle = new JLabel(
            "Manage and monitor your supplier information"
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(GREY);

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        header.add(heading);
        header.add(Box.createVerticalStrut(7));
        header.add(subtitle);

        // SEARCH PANEL

        JPanel searchPanel = new JPanel(new BorderLayout(12, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(18, 20, 18, 20));

        txtSearch = new JTextField();
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSearch.setPreferredSize(new Dimension(300, 40));

        JButton btnSearch = createButton("Search", BLUE);
        JButton btnRefresh = createButton("Refresh", GREY);

        JPanel searchButtons = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        searchButtons.setOpaque(false);

        searchButtons.add(btnSearch);
        searchButtons.add(btnRefresh);

        searchPanel.add(txtSearch, BorderLayout.CENTER);
        searchPanel.add(searchButtons, BorderLayout.EAST);

        // SUPPLIER TABLE

        String[] columns = {
            "Supplier ID",
            "Supplier Name",
            "Contact",
            "Email",
            "Address"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        supplierTable = new JTable(tableModel);

        supplierTable.setRowHeight(38);
        supplierTable.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        supplierTable.setForeground(TEXT);
        supplierTable.setSelectionBackground(
            new Color(219, 234, 254)
        );

        supplierTable.setSelectionForeground(TEXT);
        supplierTable.setGridColor(new Color(235, 239, 245));
        supplierTable.setShowVerticalLines(false);

        supplierTable.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        supplierTable.getTableHeader().setBackground(
            new Color(225, 235, 250)
        );

        supplierTable.getTableHeader().setForeground(TEXT);
        supplierTable.getTableHeader().setPreferredSize(
            new Dimension(100, 42)
        );

        supplierTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(supplierTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        JPanel tablePanel = new JPanel(
            new BorderLayout(10, 15)
        );

        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(
            new EmptyBorder(20, 20, 20, 20)
        );

        JLabel tableTitle = new JLabel("Supplier Directory");
        tableTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 19)
        );
        tableTitle.setForeground(TEXT);

        tablePanel.add(tableTitle, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // SUPPLIER FORM

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(
            new EmptyBorder(15, 15, 15, 15)
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 8, 10, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtName = new JTextField(15);
        txtContact = new JTextField(15);
        txtEmail = new JTextField(15);
        txtAddress = new JTextField(15);

        addField(formPanel, gbc, 0,
            "Supplier Name", txtName);

        addField(formPanel, gbc, 1,
            "Contact Number", txtContact);

        addField(formPanel, gbc, 2,
            "Email Address", txtEmail);

        addField(formPanel, gbc, 3,
            "Address", txtAddress);

        JButton btnAdd = createButton("Add Supplier", BLUE);
        JButton btnClear = createButton("Clear", GREY);

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 2, 10, 10)
        );

        buttonPanel.setOpaque(false);
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnClear);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;

        formPanel.add(buttonPanel, gbc);

        JLabel formTitle = new JLabel("Add New Supplier");
        formTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 19)
        );
        formTitle.setForeground(TEXT);

        JPanel formContainer = new JPanel(
            new BorderLayout(5, 15)
        );

        formContainer.setBackground(Color.WHITE);
        formContainer.setBorder(
            new EmptyBorder(20, 20, 20, 20)
        );

        formContainer.add(formTitle, BorderLayout.NORTH);
        formContainer.add(formPanel, BorderLayout.CENTER);

        // CONTENT LAYOUT

        JPanel lowerPanel = new JPanel(
            new GridLayout(1, 2, 20, 0)
        );

        lowerPanel.setOpaque(false);
        lowerPanel.add(tablePanel);
        lowerPanel.add(formContainer);

        JPanel topPanel = new JPanel(
            new BorderLayout(0, 18)
        );

        topPanel.setOpaque(false);
        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.CENTER);

        main.add(topPanel, BorderLayout.NORTH);
        main.add(lowerPanel, BorderLayout.CENTER);

        add(main);

        // BUTTON ACTIONS

        btnAdd.addActionListener(e -> addSupplier());

        btnClear.addActionListener(e -> clearForm());

        btnSearch.addActionListener(e -> searchSuppliers());

        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            loadSuppliers();
            clearForm();
        });

        // SELECT SUPPLIER

        supplierTable.getSelectionModel()
            .addListSelectionListener(e -> {

                if (!e.getValueIsAdjusting()) {
                    fillFormFromTable();
                }
            });

        loadSuppliers();

        setVisible(true);
    }

    // CREATE BUTTON

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);

        button.setBorder(
            new EmptyBorder(11, 17, 11, 17)
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // FORM FIELD

    private void addField(
        JPanel panel,
        GridBagConstraints gbc,
        int row,
        String label,
        JTextField field
    ) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.weightx = 0;

        JLabel lbl = new JLabel(label);

        lbl.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        lbl.setForeground(TEXT);
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

        field.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        field.setPreferredSize(
            new Dimension(180, 38)
        );

        panel.add(field, gbc);
    }

    // LOAD SUPPLIERS

    private void loadSuppliers() {

        tableModel.setRowCount(0);

        try {

            List<Supplier> suppliers = dao.getAllSuppliers();

            for (Supplier supplier : suppliers) {

                tableModel.addRow(new Object[] {
                    supplier.getSupplierId(),
                    supplier.getSupplierName(),
                    supplier.getContact(),
                    supplier.getEmail(),
                    supplier.getAddress()
                });
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load suppliers: " + ex.getMessage()
            );
        }
    }

    // ADD SUPPLIER

    private void addSupplier() {

        try {

            String name = txtName.getText().trim();
            String contact = txtContact.getText().trim();
            String email = txtEmail.getText().trim();
            String address = txtAddress.getText().trim();

            if (name.isEmpty() || contact.isEmpty()
                    || email.isEmpty() || address.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill all fields."
                );
                return;
            }

            Supplier supplier = new Supplier(
                0, name, contact, email, address
            );

            if (dao.addSupplier(supplier)) {

                JOptionPane.showMessageDialog(
                    this, "Supplier added successfully!"
                );

                loadSuppliers();
                clearForm();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Failed to add supplier."
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this, "Error: " + ex.getMessage()
            );
        }
    }

    // SELECT SUPPLIER

    private void fillFormFromTable() {

        int row = supplierTable.getSelectedRow();

        if (row >= 0) {

            txtName.setText(
                tableModel.getValueAt(row, 1).toString()
            );

            txtContact.setText(
                tableModel.getValueAt(row, 2).toString()
            );

            txtEmail.setText(
                tableModel.getValueAt(row, 3).toString()
            );

            txtAddress.setText(
                tableModel.getValueAt(row, 4).toString()
            );
        }
    }

    // SEARCH SUPPLIERS

    private void searchSuppliers() {

        String search = txtSearch.getText()
            .trim().toLowerCase();

        tableModel.setRowCount(0);

        try {

            List<Supplier> suppliers = dao.getAllSuppliers();

            for (Supplier supplier : suppliers) {

                if (
                    String.valueOf(supplier.getSupplierId())
                        .contains(search)

                    || supplier.getSupplierName()
                        .toLowerCase().contains(search)

                    || supplier.getContact()
                        .toLowerCase().contains(search)

                    || supplier.getEmail()
                        .toLowerCase().contains(search)

                    || supplier.getAddress()
                        .toLowerCase().contains(search)
                ) {

                    tableModel.addRow(new Object[] {
                        supplier.getSupplierId(),
                        supplier.getSupplierName(),
                        supplier.getContact(),
                        supplier.getEmail(),
                        supplier.getAddress()
                    });
                }
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this, "Search error: " + ex.getMessage()
            );
        }
    }

    // CLEAR FORM

    private void clearForm() {

        txtName.setText("");
        txtContact.setText("");
        txtEmail.setText("");
        txtAddress.setText("");

        supplierTable.clearSelection();
    }
}
