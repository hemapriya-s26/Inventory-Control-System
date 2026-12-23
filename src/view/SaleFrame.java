
package view;

import dao.SaleDAO;
import model.Sale;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class SaleFrame extends JFrame {

    private JTextField txtProductId, txtQuantity;
    private JTextField txtDate, txtAmount, txtSearch;

    private JTable saleTable;
    private DefaultTableModel tableModel;

    private int selectedSaleId = -1;

    private SaleDAO dao;

    private final Color BLUE = new Color(37, 99, 235);
    private final Color BG = new Color(242, 246, 252);
    private final Color TEXT = new Color(35, 45, 65);

    public SaleFrame() {

        dao = new SaleDAO();

        setTitle("Inventory Control System - Sales");
        setSize(1150, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(25, 30, 25, 30));

        // HEADER

        JLabel heading = new JLabel("Sales Management");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(TEXT);

        JLabel subtitle = new JLabel(
            "Manage and monitor your product sales"
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.add(heading);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitle);

        // SEARCH PANEL

        JPanel searchPanel = new JPanel(new BorderLayout(10, 10));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        txtSearch = new JTextField();
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSearch.setPreferredSize(new Dimension(300, 38));

        JButton btnSearch = createButton("Search", BLUE);
        JButton btnRefresh = createButton(
            "Refresh", new Color(100, 116, 139)
        );

        JPanel searchButtons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchButtons.setOpaque(false);
        searchButtons.add(btnSearch);
        searchButtons.add(btnRefresh);

        searchPanel.add(txtSearch, BorderLayout.CENTER);
        searchPanel.add(searchButtons, BorderLayout.EAST);

        // SALES TABLE

        String[] columns = {
            "Sale ID",
            "Product ID",
            "Quantity",
            "Sale Date",
            "Total Amount"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        saleTable = new JTable(tableModel);
        saleTable.setRowHeight(35);
        saleTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        saleTable.setSelectionBackground(
            new Color(219, 234, 254)
        );

        saleTable.setSelectionForeground(TEXT);

        saleTable.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        saleTable.getTableHeader().setBackground(
            new Color(225, 235, 250)
        );

        saleTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(saleTable);

        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel tableTitle = new JLabel("Sales List");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        tableTitle.setForeground(TEXT);

        tablePanel.add(tableTitle, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // SALE FORM

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtProductId = new JTextField(15);
        txtQuantity = new JTextField(15);
        txtDate = new JTextField(LocalDate.now().toString(), 15);
        txtAmount = new JTextField(15);

        addField(formPanel, gbc, 0, "Product ID", txtProductId);
        addField(formPanel, gbc, 1, "Quantity", txtQuantity);
        addField(formPanel, gbc, 2, "Sale Date", txtDate);
        addField(formPanel, gbc, 3, "Total Amount", txtAmount);

        JButton btnAdd = createButton("Add Sale", BLUE);

        JButton btnUpdate = createButton(
            "Update", new Color(22, 163, 74)
        );

        JButton btnDelete = createButton(
            "Delete", new Color(220, 53, 69)
        );

        JButton btnClear = createButton(
            "Clear", new Color(100, 116, 139)
        );

        JPanel buttons = new JPanel(new GridLayout(2, 2, 8, 8));
        buttons.setOpaque(false);

        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnClear);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;

        formPanel.add(buttons, gbc);

        JLabel formTitle = new JLabel("Sale Details");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        formTitle.setForeground(TEXT);

        JPanel formContainer = new JPanel(new BorderLayout(5, 10));
        formContainer.setBackground(Color.WHITE);
        formContainer.setBorder(new EmptyBorder(15, 15, 15, 15));

        formContainer.add(formTitle, BorderLayout.NORTH);
        formContainer.add(formPanel, BorderLayout.CENTER);

        // LOWER SECTION

        JPanel lowerPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        lowerPanel.setOpaque(false);

        lowerPanel.add(tablePanel);
        lowerPanel.add(formContainer);

        JPanel topPanel = new JPanel(new BorderLayout(0, 15));
        topPanel.setOpaque(false);

        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.CENTER);

        main.add(topPanel, BorderLayout.NORTH);
        main.add(lowerPanel, BorderLayout.CENTER);

        add(main);

        // BUTTON ACTIONS

        btnAdd.addActionListener(e -> addSale());
        btnUpdate.addActionListener(e -> updateSale());
        btnDelete.addActionListener(e -> deleteSale());
        btnClear.addActionListener(e -> clearForm());

        btnSearch.addActionListener(e -> searchSales());

        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            loadSales();
            clearForm();
        });

        saleTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                fillFormFromTable();
            }
        });

        loadSales();

        setVisible(true);
    }

    // CREATE BUTTON

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 15, 10, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ADD FIELD

    private void addField(
        JPanel panel, GridBagConstraints gbc,
        int row, String label, JTextField field
    ) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(TEXT);

        panel.add(lbl, gbc);

        gbc.gridx = 1;

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(180, 35));

        panel.add(field, gbc);
    }

    // ADD SALE

    private void addSale() {

        try {

            Sale sale = readSaleFields(0);

            if (dao.addSale(sale)) {

                JOptionPane.showMessageDialog(
                    this, "Sale added successfully!"
                );

                loadSales();
                clearForm();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Failed to add sale."
                );
            }

        } catch (NumberFormatException ex) {

            showError("Enter valid numeric values.");

        } catch (IllegalArgumentException ex) {

            showError("Enter a valid date (YYYY-MM-DD), quantity and amount.");
        }
    }

    // READ FORM

    private Sale readSaleFields(int saleId) {

        int productId = Integer.parseInt(
            txtProductId.getText().trim()
        );

        int quantity = Integer.parseInt(
            txtQuantity.getText().trim()
        );

        Date saleDate = Date.valueOf(
            txtDate.getText().trim()
        );

        double totalAmount = Double.parseDouble(
            txtAmount.getText().trim()
        );

        if (productId <= 0 || quantity <= 0 || totalAmount < 0) {
            throw new IllegalArgumentException();
        }

        return new Sale(
            saleId,
            productId,
            quantity,
            saleDate,
            totalAmount
        );
    }

    // LOAD SALES

    private void loadSales() {

        tableModel.setRowCount(0);

        List<Sale> sales = dao.getAllSales();

        for (Sale sale : sales) {

            tableModel.addRow(new Object[] {
                sale.getSaleId(),
                sale.getProductId(),
                sale.getQuantity(),
                sale.getSaleDate(),
                sale.getTotalAmount()
            });
        }
    }

    // SELECT SALE

    private void fillFormFromTable() {

        int row = saleTable.getSelectedRow();

        if (row >= 0) {

            selectedSaleId = Integer.parseInt(
                tableModel.getValueAt(row, 0).toString()
            );

            txtProductId.setText(
                tableModel.getValueAt(row, 1).toString()
            );

            txtQuantity.setText(
                tableModel.getValueAt(row, 2).toString()
            );

            txtDate.setText(
                tableModel.getValueAt(row, 3).toString()
            );

            txtAmount.setText(
                tableModel.getValueAt(row, 4).toString()
            );
        }
    }

    // UPDATE SALE

    private void updateSale() {

        if (selectedSaleId == -1) {
            showError("Please select a sale from the table.");
            return;
        }

        try {

            Sale sale = readSaleFields(selectedSaleId);

            if (dao.updateSale(sale)) {

                JOptionPane.showMessageDialog(
                    this, "Sale updated successfully!"
                );

                loadSales();
                clearForm();

            } else {

                showError("Failed to update sale.");
            }

        } catch (NumberFormatException ex) {

            showError("Enter valid numeric values.");

        } catch (IllegalArgumentException ex) {

            showError("Enter a valid date, quantity and amount.");
        }
    }

    // DELETE SALE

    private void deleteSale() {

        if (selectedSaleId == -1) {
            showError("Please select a sale from the table.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this sale?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            if (dao.deleteSale(selectedSaleId)) {

                JOptionPane.showMessageDialog(
                    this, "Sale deleted successfully!"
                );

                loadSales();
                clearForm();

            } else {

                showError("Failed to delete sale.");
            }
        }
    }

    // SEARCH SALES

    private void searchSales() {

        String search = txtSearch.getText().trim().toLowerCase();

        tableModel.setRowCount(0);

        List<Sale> sales = dao.getAllSales();

        for (Sale sale : sales) {

            String record = (
                sale.getSaleId() + " " +
                sale.getProductId() + " " +
                sale.getQuantity() + " " +
                sale.getSaleDate() + " " +
                sale.getTotalAmount()
            ).toLowerCase();

            if (record.contains(search)) {

                tableModel.addRow(new Object[] {
                    sale.getSaleId(),
                    sale.getProductId(),
                    sale.getQuantity(),
                    sale.getSaleDate(),
                    sale.getTotalAmount()
                });
            }
        }
    }

    // CLEAR FORM

    private void clearForm() {

        txtProductId.setText("");
        txtQuantity.setText("");
        txtDate.setText(LocalDate.now().toString());
        txtAmount.setText("");

        selectedSaleId = -1;
        saleTable.clearSelection();
    }

    // ERROR MESSAGE

    private void showError(String message) {

        JOptionPane.showMessageDialog(
            this,
            message,
            "Input Error",
            JOptionPane.WARNING_MESSAGE
        );
    }
}
