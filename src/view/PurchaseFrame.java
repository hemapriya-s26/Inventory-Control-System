
package view;

import dao.PurchaseDAO;
import model.Purchase;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class PurchaseFrame extends JFrame {

    private JTextField txtProductId;
    private JTextField txtSupplierId;
    private JTextField txtQuantity;
    private JTextField txtDate;
    private JTextField txtAmount;
    private JTextField txtSearch;

    private JTable purchaseTable;
    private DefaultTableModel tableModel;

    private int selectedPurchaseId = -1;

    private final Color BLUE = new Color(37, 99, 235);
    private final Color BG = new Color(242, 246, 252);
    private final Color TEXT = new Color(35, 45, 65);
    private final Color GREY = new Color(100, 116, 139);
    private final Color GREEN = new Color(22, 163, 74);
    private final Color RED = new Color(220, 53, 69);

    public PurchaseFrame() {

        setTitle("Inventory Control System - Purchase Management");
        setSize(1150, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(25, 30, 25, 30));

        // HEADER

        JLabel heading = new JLabel("Purchase Management");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(TEXT);

        JLabel subtitle = new JLabel(
            "Manage and monitor inventory purchases"
        );

        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(GREY);

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        header.add(heading);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitle);

        // PURCHASE FORM

        JPanel formContainer = new JPanel(new BorderLayout(10, 15));
        formContainer.setBackground(Color.WHITE);
        formContainer.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel formTitle = new JLabel("Purchase Details");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 19));
        formTitle.setForeground(TEXT);

        JLabel formSubtitle = new JLabel(
            "Enter the following information to manage purchases"
        );

        formSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        formSubtitle.setForeground(GREY);

        JPanel formHeading = new JPanel();
        formHeading.setOpaque(false);
        formHeading.setLayout(new BoxLayout(formHeading, BoxLayout.Y_AXIS));

        formHeading.add(formTitle);
        formHeading.add(Box.createVerticalStrut(5));
        formHeading.add(formSubtitle);

        // INPUT FIELDS

        txtProductId = new JTextField();
        txtSupplierId = new JTextField();
        txtQuantity = new JTextField();
        txtDate = new JTextField(LocalDate.now().toString());
        txtAmount = new JTextField();

        JPanel fieldsPanel = new JPanel(
            new GridLayout(2, 3, 20, 15)
        );

        fieldsPanel.setOpaque(false);

        fieldsPanel.add(createInputField(
            "Product ID", txtProductId
        ));

        fieldsPanel.add(createInputField(
            "Supplier ID", txtSupplierId
        ));

        fieldsPanel.add(createInputField(
            "Quantity", txtQuantity
        ));

        fieldsPanel.add(createInputField(
            "Purchase Date (YYYY-MM-DD)", txtDate
        ));

        fieldsPanel.add(createInputField(
            "Total Amount (₹)", txtAmount
        ));

        // BUTTONS

        JButton btnAdd = createButton("Add Purchase", BLUE);
        JButton btnUpdate = createButton("Update", GREEN);
        JButton btnDelete = createButton("Delete", RED);
        JButton btnClear = createButton("Clear", GREY);

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 0)
        );

        buttonPanel.setOpaque(false);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        JPanel formBottom = new JPanel(new BorderLayout());
        formBottom.setOpaque(false);
        formBottom.add(buttonPanel, BorderLayout.WEST);

        JPanel formContent = new JPanel(
            new BorderLayout(10, 18)
        );

        formContent.setOpaque(false);

        formContent.add(formHeading, BorderLayout.NORTH);
        formContent.add(fieldsPanel, BorderLayout.CENTER);
        formContent.add(formBottom, BorderLayout.SOUTH);

        formContainer.add(formContent, BorderLayout.CENTER);

        // PURCHASE TABLE

        String[] columns = {
            "Purchase ID",
            "Product ID",
            "Supplier ID",
            "Quantity",
            "Purchase Date",
            "Total Amount (₹)"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        purchaseTable = new JTable(tableModel);

        purchaseTable.setRowHeight(35);

        purchaseTable.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        purchaseTable.setSelectionBackground(
            new Color(219, 234, 254)
        );

        purchaseTable.setSelectionForeground(TEXT);

        purchaseTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        purchaseTable.setGridColor(
            new Color(230, 235, 243)
        );

        purchaseTable.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        purchaseTable.getTableHeader().setBackground(
            new Color(225, 235, 250)
        );

        purchaseTable.getTableHeader().setForeground(TEXT);

        purchaseTable.getTableHeader().setPreferredSize(
            new Dimension(0, 40)
        );

        JScrollPane scrollPane = new JScrollPane(purchaseTable);

        scrollPane.setBorder(
            BorderFactory.createEmptyBorder()
        );

        // SEARCH PANEL

        txtSearch = new JTextField(20);

        txtSearch.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        txtSearch.setPreferredSize(
            new Dimension(250, 38)
        );

        JButton btnSearch = createButton("Search", BLUE);
        JButton btnRefresh = createButton("Refresh", GREY);

        JPanel searchPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );

        searchPanel.setOpaque(false);

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);

        // TABLE CONTAINER

        JLabel tableTitle = new JLabel("Purchase History");

        tableTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 19)
        );

        tableTitle.setForeground(TEXT);

        JPanel tableTop = new JPanel(new BorderLayout());

        tableTop.setOpaque(false);

        tableTop.add(tableTitle, BorderLayout.WEST);
        tableTop.add(searchPanel, BorderLayout.EAST);

        JPanel tableContainer = new JPanel(
            new BorderLayout(10, 15)
        );

        tableContainer.setBackground(Color.WHITE);

        tableContainer.setBorder(
            new EmptyBorder(20, 20, 20, 20)
        );

        tableContainer.add(tableTop, BorderLayout.NORTH);
        tableContainer.add(scrollPane, BorderLayout.CENTER);

        // MAIN CONTENT

        JPanel centerPanel = new JPanel(
            new BorderLayout(20, 20)
        );

        centerPanel.setOpaque(false);

        centerPanel.add(formContainer, BorderLayout.NORTH);
        centerPanel.add(tableContainer, BorderLayout.CENTER);

        main.add(header, BorderLayout.NORTH);
        main.add(centerPanel, BorderLayout.CENTER);

        add(main);

        // BUTTON ACTIONS

        btnAdd.addActionListener(e -> addPurchase());

        btnUpdate.addActionListener(e -> updatePurchase());

        btnDelete.addActionListener(e -> deletePurchase());

        btnClear.addActionListener(e -> clearForm());

        btnSearch.addActionListener(e -> searchPurchases());

        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            clearForm();
            loadPurchases();
        });

        // TABLE SELECTION

        purchaseTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && purchaseTable.getSelectedRow() != -1) {

                selectPurchase();
            }
        });

        loadPurchases();

        setVisible(true);
    }

    // INPUT FIELD DESIGN

    private JPanel createInputField(
        String label,
        JTextField field
    ) {

        JPanel panel = new JPanel();

        panel.setOpaque(false);

        panel.setLayout(
            new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        JLabel lbl = new JLabel(label);

        lbl.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        lbl.setForeground(TEXT);

        field.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        field.setPreferredSize(
            new Dimension(200, 38)
        );

        field.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 38)
        );

        panel.add(lbl);
        panel.add(Box.createVerticalStrut(7));
        panel.add(field);

        return panel;
    }

    // BUTTON DESIGN

    private JButton createButton(
        String text,
        Color color
    ) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(color);

        button.setFocusPainted(false);

        button.setBorder(
            new EmptyBorder(11, 18, 11, 18)
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // ADD PURCHASE

    private void addPurchase() {

        try {

            Purchase purchase = readPurchaseFields(0);

            PurchaseDAO dao = new PurchaseDAO();

            if (dao.addPurchase(purchase)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Purchase added successfully!"
                );

                clearForm();
                loadPurchases();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Could not add purchase."
                );
            }

        } catch (NumberFormatException ex) {

            showError(
                "Enter valid numeric IDs, quantity and amount."
            );

        } catch (IllegalArgumentException ex) {

            showError(
                "Enter a valid date (YYYY-MM-DD) and valid purchase values."
            );

        } catch (Exception ex) {

            showError("Error: " + ex.getMessage());
        }
    }

    // UPDATE PURCHASE

    private void updatePurchase() {

        if (selectedPurchaseId == -1) {

            showError("Please select a purchase from the table.");

            return;
        }

        try {

            Purchase purchase = readPurchaseFields(
                selectedPurchaseId
            );

            PurchaseDAO dao = new PurchaseDAO();

            if (dao.updatePurchase(purchase)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Purchase updated successfully!"
                );

                clearForm();
                loadPurchases();

            } else {

                showError("Could not update purchase.");
            }

        } catch (NumberFormatException ex) {

            showError("Enter valid numeric values.");

        } catch (IllegalArgumentException ex) {

            showError("Enter a valid date and purchase values.");

        } catch (Exception ex) {

            showError("Error: " + ex.getMessage());
        }
    }

    // DELETE PURCHASE

    private void deletePurchase() {

        if (selectedPurchaseId == -1) {

            showError("Please select a purchase to delete.");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this purchase?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            PurchaseDAO dao = new PurchaseDAO();

            if (dao.deletePurchase(selectedPurchaseId)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Purchase deleted successfully!"
                );

                clearForm();
                loadPurchases();

            } else {

                showError("Could not delete purchase.");
            }
        }
    }

    // READ FORM DATA

    private Purchase readPurchaseFields(int purchaseId) {

        int productId = Integer.parseInt(
            txtProductId.getText().trim()
        );

        int supplierId = Integer.parseInt(
            txtSupplierId.getText().trim()
        );

        int quantity = Integer.parseInt(
            txtQuantity.getText().trim()
        );

        Date purchaseDate = Date.valueOf(
            txtDate.getText().trim()
        );

        double totalAmount = Double.parseDouble(
            txtAmount.getText().trim()
        );

        if (productId <= 0 || supplierId <= 0
                || quantity <= 0 || totalAmount < 0) {

            throw new IllegalArgumentException();
        }

        return new Purchase(
            purchaseId,
            productId,
            supplierId,
            quantity,
            purchaseDate,
            totalAmount
        );
    }

    // LOAD PURCHASES

    private void loadPurchases() {

        tableModel.setRowCount(0);

        try {

            PurchaseDAO dao = new PurchaseDAO();

            List<Purchase> purchases = dao.getAllPurchases();

            for (Purchase p : purchases) {

                tableModel.addRow(new Object[]{

                    p.getPurchaseId(),
                    p.getProductId(),
                    p.getSupplierId(),
                    p.getQuantity(),
                    p.getPurchaseDate(),
                    p.getTotalAmount()

                });
            }

        } catch (Exception ex) {

            showError(
                "Unable to load purchases: " + ex.getMessage()
            );
        }
    }

    // SELECT PURCHASE

    private void selectPurchase() {

        int row = purchaseTable.getSelectedRow();

        if (row >= 0) {

            selectedPurchaseId = Integer.parseInt(
                tableModel.getValueAt(row, 0).toString()
            );

            txtProductId.setText(
                tableModel.getValueAt(row, 1).toString()
            );

            txtSupplierId.setText(
                tableModel.getValueAt(row, 2).toString()
            );

            txtQuantity.setText(
                tableModel.getValueAt(row, 3).toString()
            );

            txtDate.setText(
                tableModel.getValueAt(row, 4).toString()
            );

            txtAmount.setText(
                tableModel.getValueAt(row, 5).toString()
            );
        }
    }

    // SEARCH PURCHASES

    private void searchPurchases() {

        String search = txtSearch.getText()
            .trim().toLowerCase();

        if (search.isEmpty()) {

            loadPurchases();

            return;
        }

        tableModel.setRowCount(0);

        try {

            PurchaseDAO dao = new PurchaseDAO();

            List<Purchase> purchases = dao.getAllPurchases();

            for (Purchase p : purchases) {

                String record = (
                    p.getPurchaseId() + " " +
                    p.getProductId() + " " +
                    p.getSupplierId() + " " +
                    p.getQuantity() + " " +
                    p.getPurchaseDate() + " " +
                    p.getTotalAmount()
                ).toLowerCase();

                if (record.contains(search)) {

                    tableModel.addRow(new Object[]{

                        p.getPurchaseId(),
                        p.getProductId(),
                        p.getSupplierId(),
                        p.getQuantity(),
                        p.getPurchaseDate(),
                        p.getTotalAmount()

                    });
                }
            }

        } catch (Exception ex) {

            showError("Search error: " + ex.getMessage());
        }
    }

    // CLEAR FORM

    private void clearForm() {

        txtProductId.setText("");
        txtSupplierId.setText("");
        txtQuantity.setText("");
        txtDate.setText(LocalDate.now().toString());
        txtAmount.setText("");

        selectedPurchaseId = -1;

        purchaseTable.clearSelection();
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
