
package view;

import dao.ProductDAO;
import model.Product;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductsFrame extends JFrame {

    private JTextField txtName, txtCategory;
    private JTextField txtQuantity, txtPrice, txtSearch;

    private JTable productTable;
    private DefaultTableModel tableModel;

    private ProductDAO dao;

    private final Color NAVY = new Color(13, 48, 100);
    private final Color BLUE = new Color(0, 120, 230);
    private final Color BG = new Color(239, 245, 253);
    private final Color TEXT = new Color(20, 42, 85);
    private final Color GREEN = new Color(22, 163, 74);
    private final Color RED = new Color(220, 53, 69);
    private final Color GREY = new Color(71, 85, 105);

    public ProductsFrame() {

        dao = new ProductDAO();

        setTitle("Inventory Control System - Products");
        setSize(1150, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= SIDEBAR =================

        JPanel sidebar = new JPanel();
        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(140, 720));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(20, 10, 15, 10));

        addNav(sidebar, "⌂  Dashboard", false, "Dashboard");
        addNav(sidebar, "▣  Products", true, "Products");
        addNav(sidebar, "♟  Suppliers", false, "Suppliers");
        addNav(sidebar, "▣  Purchases", false, "Purchases");
        addNav(sidebar, "🛒  Sales", false, "Sales");
        addNav(sidebar, "▥  Reports", false, "Reports");

        sidebar.add(Box.createVerticalGlue());

        JButton logout = createNavButton("⇥  Logout", false);

        logout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        sidebar.add(logout);

        // ================= MAIN PANEL =================

        JPanel main = new JPanel(new BorderLayout(12, 12));
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ================= HEADER =================

        JLabel heading = new JLabel("▣  Products");

        heading.setFont(new Font("Segoe UI", Font.BOLD, 25));
        heading.setForeground(TEXT);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(heading, BorderLayout.WEST);

        // ================= SEARCH PANEL =================

        JPanel searchPanel = new JPanel(new FlowLayout(
            FlowLayout.LEFT, 10, 8
        ));

        searchPanel.setBackground(BG);

        JLabel searchLabel = new JLabel("Search:");

        searchLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        txtSearch = new JTextField(22);

        txtSearch.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        txtSearch.setPreferredSize(new Dimension(250, 35));

        JButton btnSearch = createButton("⌕  Search", BLUE);
        JButton btnRefresh = createButton("⟳  Refresh", GREY);

        searchPanel.add(searchLabel);
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);

        // ================= PRODUCT TABLE =================

        String[] columns = {
            "ID", "Product Name", "Category", "Quantity", "Price"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productTable = new JTable(tableModel);

        productTable.setRowHeight(30);

        productTable.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        productTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        productTable.setSelectionBackground(
            new Color(205, 228, 255)
        );

        productTable.setSelectionForeground(TEXT);

        productTable.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        productTable.getTableHeader().setBackground(
            new Color(220, 233, 250)
        );

        productTable.getTableHeader().setForeground(TEXT);

        productTable.setGridColor(
            new Color(215, 225, 238)
        );

        JScrollPane scrollPane = new JScrollPane(productTable);

        scrollPane.setBorder(
            BorderFactory.createLineBorder(
                new Color(200, 215, 235)
            )
        );

        // ================= FORM PANEL =================

        JPanel formPanel = new JPanel(new GridBagLayout());

        formPanel.setBackground(WHITE());
        formPanel.setBorder(
            new EmptyBorder(12, 10, 12, 10)
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtName = new JTextField();
        txtCategory = new JTextField();
        txtQuantity = new JTextField();
        txtPrice = new JTextField();

        addField(formPanel, gbc, 0, 0, "Product Name:", txtName);
        addField(formPanel, gbc, 0, 2, "Quantity:", txtQuantity);

        addField(formPanel, gbc, 1, 0, "Category:", txtCategory);
        addField(formPanel, gbc, 1, 2, "Price:", txtPrice);

        // ================= ACTION BUTTONS =================

        JButton btnAdd = createButton("✚  Add", BLUE);
        JButton btnUpdate = createButton("✎  Update", GREEN);
        JButton btnDelete = createButton("▣  Delete", RED);
        JButton btnClear = createButton("⟳  Clear", GREY);

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 12, 5)
        );

        buttonPanel.setOpaque(false);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        // ================= FORM CONTAINER =================

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.setBackground(WHITE());

        JLabel formTitle = new JLabel("Product Details");

        formTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 16)
        );

        formTitle.setForeground(TEXT);

        formTitle.setBorder(
            new EmptyBorder(8, 12, 0, 0)
        );

        bottomPanel.add(formTitle, BorderLayout.NORTH);
        bottomPanel.add(formPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        // ================= CONTENT LAYOUT =================

        JPanel topPanel = new JPanel(new BorderLayout(5, 8));
        topPanel.setOpaque(false);

        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 12));
        centerPanel.setOpaque(false);

        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(bottomPanel, BorderLayout.SOUTH);

        main.add(topPanel, BorderLayout.NORTH);
        main.add(centerPanel, BorderLayout.CENTER);

        add(sidebar, BorderLayout.WEST);
        add(main, BorderLayout.CENTER);

        // ================= BUTTON ACTIONS =================

        btnAdd.addActionListener(e -> addProduct());

        btnUpdate.addActionListener(e -> updateProduct());

        btnDelete.addActionListener(e -> deleteProduct());

        btnClear.addActionListener(e -> clearForm());

        btnSearch.addActionListener(e -> searchProducts());

        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            loadProducts();
            clearForm();
        });

        productTable.getSelectionModel()
            .addListSelectionListener(e -> {

                if (!e.getValueIsAdjusting()) {
                    fillFormFromTable();
                }
            });

        // LOAD DATABASE

        loadProducts();

        setVisible(true);
    }

    // ================= SIDEBAR NAVIGATION =================

    private void addNav(
        JPanel sidebar,
        String text,
        boolean active,
        String page
    ) {

        JButton button = createNavButton(text, active);

        button.addActionListener(e -> {

            switch (page) {

                case "Dashboard":
                    new DashboardFrame();
                    dispose();
                    break;

                case "Products":
                    break;

                case "Suppliers":
                    new SupplierFrame();
                    dispose();
                    break;

                case "Purchases":
                    new PurchaseFrame();
                    dispose();
                    break;

                case "Sales":
                    new SaleFrame();
                    dispose();
                    break;

                case "Reports":
                    new ReportFrame();
                    dispose();
                    break;
            }
        });

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(10));
    }

    private JButton createNavButton(String text, boolean active) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Segoe UI", Font.BOLD, 12)
        );

        button.setForeground(Color.WHITE);

        button.setBackground(
            active ? BLUE : NAVY
        );

        button.setFocusPainted(false);

        button.setBorder(
            new EmptyBorder(12, 7, 12, 5)
        );

        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 43)
        );

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // ================= FORM FIELD =================

    private void addField(
        JPanel panel,
        GridBagConstraints gbc,
        int row,
        int column,
        String label,
        JTextField field
    ) {

        gbc.gridx = column;
        gbc.gridy = row;
        gbc.weightx = 0;

        JLabel lbl = new JLabel(label);

        lbl.setFont(
            new Font("Segoe UI", Font.BOLD, 12)
        );

        lbl.setForeground(TEXT);

        panel.add(lbl, gbc);

        gbc.gridx = column + 1;
        gbc.weightx = 1;

        field.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        field.setPreferredSize(
            new Dimension(160, 32)
        );

        panel.add(field, gbc);
    }

    // ================= BUTTON DESIGN =================

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Segoe UI", Font.BOLD, 12)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(color);

        button.setFocusPainted(false);

        button.setBorder(
            new EmptyBorder(9, 15, 9, 15)
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    private Color WHITE() {
        return Color.WHITE;
    }

    // ================= LOAD PRODUCTS =================

    private void loadProducts() {

        tableModel.setRowCount(0);

        try {

            List<Product> products = dao.getAllProducts();

            for (Product p : products) {

                tableModel.addRow(new Object[] {
                    p.getProductId(),
                    p.getProductName(),
                    p.getCategory(),
                    p.getQuantity(),
                    p.getPrice()
                });
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load products: " + ex.getMessage()
            );
        }
    }

    // ================= ADD PRODUCT =================

    private void addProduct() {

        try {

            String name = txtName.getText().trim();
            String category = txtCategory.getText().trim();

            if (name.isEmpty() || category.isEmpty()
                || txtQuantity.getText().trim().isEmpty()
                || txtPrice.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill all fields."
                );

                return;
            }

            int quantity = Integer.parseInt(
                txtQuantity.getText().trim()
            );

            double price = Double.parseDouble(
                txtPrice.getText().trim()
            );

            if (quantity < 0 || price < 0) {

                JOptionPane.showMessageDialog(
                    this, "Quantity and price cannot be negative."
                );

                return;
            }

            Product product = new Product(
                0, name, category, quantity, price
            );

            if (dao.addProduct(product)) {

                JOptionPane.showMessageDialog(
                    this, "Product added successfully!"
                );

                loadProducts();
                clearForm();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Failed to add product."
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Enter valid quantity and price."
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this, "Error: " + ex.getMessage()
            );
        }
    }

    // ================= SELECT PRODUCT =================

    private void fillFormFromTable() {

        int row = productTable.getSelectedRow();

        if (row >= 0) {

            txtName.setText(
                tableModel.getValueAt(row, 1).toString()
            );

            txtCategory.setText(
                tableModel.getValueAt(row, 2).toString()
            );

            txtQuantity.setText(
                tableModel.getValueAt(row, 3).toString()
            );

            txtPrice.setText(
                tableModel.getValueAt(row, 4).toString()
            );
        }
    }

    // ================= UPDATE PRODUCT =================

    private void updateProduct() {

        int row = productTable.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(
                this, "Please select a product."
            );

            return;
        }

        try {

            int id = Integer.parseInt(
                tableModel.getValueAt(row, 0).toString()
            );

            String name = txtName.getText().trim();
            String category = txtCategory.getText().trim();

            if (name.isEmpty() || category.isEmpty()
                || txtQuantity.getText().trim().isEmpty()
                || txtPrice.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill all fields."
                );

                return;
            }

            int quantity = Integer.parseInt(
                txtQuantity.getText().trim()
            );

            double price = Double.parseDouble(
                txtPrice.getText().trim()
            );

            if (quantity < 0 || price < 0) {

                JOptionPane.showMessageDialog(
                    this, "Invalid quantity or price."
                );

                return;
            }

            Product product = new Product(
                id, name, category, quantity, price
            );

            if (dao.updateProduct(product)) {

                JOptionPane.showMessageDialog(
                    this, "Product updated successfully!"
                );

                loadProducts();
                clearForm();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Product update failed."
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Enter valid numeric values."
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this, "Error: " + ex.getMessage()
            );
        }
    }

    // ================= DELETE PRODUCT =================

    private void deleteProduct() {

        int row = productTable.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(
                this, "Please select a product."
            );

            return;
        }

        int id = Integer.parseInt(
            tableModel.getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this product?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            if (dao.deleteProduct(id)) {

                JOptionPane.showMessageDialog(
                    this, "Product deleted successfully!"
                );

                loadProducts();
                clearForm();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Delete failed. Product may be linked to purchases or sales."
                );
            }
        }
    }

    // ================= SEARCH PRODUCTS =================

    private void searchProducts() {

        String search = txtSearch.getText()
            .trim().toLowerCase();

        tableModel.setRowCount(0);

        try {

            List<Product> products = dao.getAllProducts();

            for (Product p : products) {

                if (
                    p.getProductName().toLowerCase().contains(search)
                    || p.getCategory().toLowerCase().contains(search)
                    || String.valueOf(p.getProductId()).contains(search)
                ) {

                    tableModel.addRow(new Object[] {
                        p.getProductId(),
                        p.getProductName(),
                        p.getCategory(),
                        p.getQuantity(),
                        p.getPrice()
                    });
                }
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this, "Search error: " + ex.getMessage()
            );
        }
    }

    // ================= CLEAR FORM =================

    private void clearForm() {

        txtName.setText("");
        txtCategory.setText("");
        txtQuantity.setText("");
        txtPrice.setText("");

        productTable.clearSelection();
    }
}
