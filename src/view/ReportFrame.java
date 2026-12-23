
package view;

import dao.ProductDAO;
import dao.SupplierDAO;
import dao.PurchaseDAO;
import dao.SaleDAO;

import model.Product;
import model.Supplier;
import model.Purchase;
import model.Sale;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReportFrame extends JFrame {

    private final Color BLUE = new Color(0, 105, 200);
    private final Color BG = new Color(239, 245, 253);
    private final Color TEXT = new Color(20, 42, 85);
    private final Color WHITE = Color.WHITE;

    private JTable reportTable;
    private DefaultTableModel tableModel;

    private JLabel productCount;
    private JLabel supplierCount;
    private JLabel purchaseCount;
    private JLabel salesCount;

    private JLabel revenueValue;
    private JLabel purchaseValue;
    private JLabel profitValue;

    public ReportFrame() {

        setTitle("Inventory Control System - Reports");
        setSize(1200, 780);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(25, 30, 25, 30));

        // ================= HEADER =================

        JLabel heading = new JLabel("Reports & Analytics");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setForeground(TEXT);

        JLabel subtitle = new JLabel(
            "Monitor your inventory performance and business activities"
        );

        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        header.add(heading);
        header.add(Box.createVerticalStrut(7));
        header.add(subtitle);

        // ================= STATISTICS CARDS =================

        JPanel cards = new JPanel(new GridLayout(1, 4, 18, 0));
        cards.setOpaque(false);

        productCount = new JLabel("0");
        supplierCount = new JLabel("0");
        purchaseCount = new JLabel("0");
        salesCount = new JLabel("0");

        cards.add(createCard("▣", "Total Products", productCount));
        cards.add(createCard("♟", "Total Suppliers", supplierCount));
        cards.add(createCard("🚚", "Total Purchases", purchaseCount));
        cards.add(createCard("🛒", "Total Sales", salesCount));

        // ================= FINANCIAL SUMMARY =================

        JLabel financialTitle = new JLabel("Financial Summary");

        financialTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 19)
        );

        financialTitle.setForeground(TEXT);

        JPanel financialCards = new JPanel(
            new GridLayout(1, 3, 18, 0)
        );

        financialCards.setOpaque(false);

        revenueValue = new JLabel("₹ 0.00");
        purchaseValue = new JLabel("₹ 0.00");
        profitValue = new JLabel("₹ 0.00");

        financialCards.add(
            createFinancialCard(
                "Total Revenue",
                revenueValue,
                new Color(22, 163, 74)
            )
        );

        financialCards.add(
            createFinancialCard(
                "Total Purchases",
                purchaseValue,
                BLUE
            )
        );

        financialCards.add(
            createFinancialCard(
                "Estimated Profit",
                profitValue,
                new Color(124, 58, 237)
            )
        );

        JPanel financialPanel = new JPanel(
            new BorderLayout(0, 12)
        );

        financialPanel.setOpaque(false);

        financialPanel.add(
            financialTitle,
            BorderLayout.NORTH
        );

        financialPanel.add(
            financialCards,
            BorderLayout.CENTER
        );

        // ================= REPORT TABLE =================

        tableModel = new DefaultTableModel(
            new String[]{
                "ID", "Details", "Quantity", "Date", "Amount"
            }, 0
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        reportTable = new JTable(tableModel);

        reportTable.setRowHeight(34);

        reportTable.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        reportTable.setForeground(TEXT);

        reportTable.setSelectionBackground(
            new Color(219, 234, 254)
        );

        reportTable.setSelectionForeground(TEXT);

        reportTable.setGridColor(
            new Color(215, 225, 240)
        );

        reportTable.setShowGrid(true);

        reportTable.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        reportTable.getTableHeader().setBackground(
            new Color(215, 230, 248)
        );

        reportTable.getTableHeader().setForeground(TEXT);

        reportTable.getTableHeader().setPreferredSize(
            new Dimension(0, 38)
        );

        JScrollPane scrollPane = new JScrollPane(reportTable);

        scrollPane.setBorder(
            BorderFactory.createLineBorder(
                new Color(215, 225, 240)
            )
        );

        JPanel tablePanel = new JPanel(
            new BorderLayout(10, 12)
        );

        tablePanel.setBackground(WHITE);

        tablePanel.setBorder(
            new EmptyBorder(15, 15, 15, 15)
        );

        JLabel tableTitle = new JLabel("Report Details");

        tableTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 19)
        );

        tableTitle.setForeground(TEXT);

        tablePanel.add(
            tableTitle,
            BorderLayout.NORTH
        );

        tablePanel.add(
            scrollPane,
            BorderLayout.CENTER
        );

        // ================= REPORT BUTTONS =================

        JButton btnProducts = createButton("Product Report");
        JButton btnSuppliers = createButton("Supplier Report");
        JButton btnPurchases = createButton("Purchase Report");
        JButton btnSales = createButton("Sales Report");

        JButton btnRefresh = createButton("⟳ Refresh");

        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 12, 5)
        );

        buttons.setOpaque(false);

        buttons.add(btnProducts);
        buttons.add(btnSuppliers);
        buttons.add(btnPurchases);
        buttons.add(btnSales);
        buttons.add(btnRefresh);

        // ================= CENTER LAYOUT =================

        JPanel center = new JPanel(
            new BorderLayout(18, 18)
        );

        center.setOpaque(false);

        JPanel topContent = new JPanel(
            new BorderLayout(0, 20)
        );

        topContent.setOpaque(false);

        topContent.add(
            cards,
            BorderLayout.NORTH
        );

        topContent.add(
            financialPanel,
            BorderLayout.CENTER
        );

        center.add(
            topContent,
            BorderLayout.NORTH
        );

        center.add(
            tablePanel,
            BorderLayout.CENTER
        );

        center.add(
            buttons,
            BorderLayout.SOUTH
        );

        main.add(header, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);

        add(main);

        // ================= ACTIONS =================

        btnProducts.addActionListener(e -> showProducts());

        btnSuppliers.addActionListener(e -> showSuppliers());

        btnPurchases.addActionListener(e -> showPurchases());

        btnSales.addActionListener(e -> showSales());

        btnRefresh.addActionListener(e -> loadSummary());

        // ================= LOAD DATA =================

        loadSummary();

        setVisible(true);
    }

    // ================= SUMMARY CARD =================

    private JPanel createCard(
        String iconText,
        String title,
        JLabel value
    ) {

        JPanel card = new JPanel(
            new BorderLayout(12, 10)
        );

        card.setBackground(WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(215, 225, 240)
                ),
                new EmptyBorder(18, 15, 18, 15)
            )
        );

        JLabel icon = new JLabel(iconText);

        icon.setFont(
            new Font("Segoe UI Emoji", Font.BOLD, 30)
        );

        icon.setForeground(BLUE);

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        titleLabel.setForeground(TEXT);

        value.setFont(
            new Font("Segoe UI", Font.BOLD, 25)
        );

        value.setForeground(BLUE);

        JPanel details = new JPanel();

        details.setOpaque(false);

        details.setLayout(
            new BoxLayout(details, BoxLayout.Y_AXIS)
        );

        details.add(titleLabel);
        details.add(Box.createVerticalStrut(12));
        details.add(value);

        card.add(icon, BorderLayout.WEST);
        card.add(details, BorderLayout.CENTER);

        return card;
    }

    // ================= FINANCIAL CARD =================

    private JPanel createFinancialCard(
        String title,
        JLabel value,
        Color color
    ) {

        JPanel card = new JPanel();

        card.setLayout(
            new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBackground(WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(215, 225, 240)
                ),
                new EmptyBorder(15, 18, 15, 18)
            )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        titleLabel.setForeground(TEXT);

        value.setFont(
            new Font("Segoe UI", Font.BOLD, 23)
        );

        value.setForeground(color);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(value);

        return card;
    }

    // ================= BUTTON =================

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Segoe UI", Font.BOLD, 12)
        );

        button.setForeground(WHITE);
        button.setBackground(BLUE);

        button.setFocusPainted(false);

        button.setBorder(
            new EmptyBorder(11, 17, 11, 17)
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // ================= LOAD SUMMARY =================

    private void loadSummary() {

        try {

            List<Product> products =
                new ProductDAO().getAllProducts();

            List<Supplier> suppliers =
                new SupplierDAO().getAllSuppliers();

            List<Purchase> purchases =
                new PurchaseDAO().getAllPurchases();

            List<Sale> sales =
                new SaleDAO().getAllSales();

            double revenue = 0;
            double totalPurchases = 0;

            for (Sale sale : sales) {
                revenue += sale.getTotalAmount();
            }

            for (Purchase purchase : purchases) {
                totalPurchases += purchase.getTotalAmount();
            }

            double profit = revenue - totalPurchases;

            productCount.setText(
                String.valueOf(products.size())
            );

            supplierCount.setText(
                String.valueOf(suppliers.size())
            );

            purchaseCount.setText(
                String.valueOf(purchases.size())
            );

            salesCount.setText(
                String.valueOf(sales.size())
            );

            revenueValue.setText(
                String.format("₹ %,.2f", revenue)
            );

            purchaseValue.setText(
                String.format("₹ %,.2f", totalPurchases)
            );

            profitValue.setText(
                String.format("₹ %,.2f", profit)
            );

            // Return table to default state

            tableModel.setColumnIdentifiers(
                new String[]{
                    "ID", "Details", "Quantity", "Date", "Amount"
                }
            );

            tableModel.setRowCount(0);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load report summary: "
                    + ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= PRODUCT REPORT =================

    private void showProducts() {

        tableModel.setColumnIdentifiers(
            new String[]{
                "Product ID", "Product Details",
                "Quantity", "Date", "Price"
            }
        );

        tableModel.setRowCount(0);

        List<Product> products =
            new ProductDAO().getAllProducts();

        for (Product p : products) {

            tableModel.addRow(new Object[]{
                p.getProductId(),
                p.getProductName() + " (" + p.getCategory() + ")",
                p.getQuantity(),
                "-",
                p.getPrice()
            });
        }
    }

    // ================= SUPPLIER REPORT =================

    private void showSuppliers() {

        tableModel.setColumnIdentifiers(
            new String[]{
                "Supplier ID", "Supplier Name",
                "Contact", "Email", "Address"
            }
        );

        tableModel.setRowCount(0);

        List<Supplier> suppliers =
            new SupplierDAO().getAllSuppliers();

        for (Supplier s : suppliers) {

            tableModel.addRow(new Object[]{
                s.getSupplierId(),
                s.getSupplierName(),
                s.getContact(),
                s.getEmail(),
                s.getAddress()
            });
        }
    }

    // ================= PURCHASE REPORT =================

    private void showPurchases() {

        tableModel.setColumnIdentifiers(
            new String[]{
                "Purchase ID", "Details",
                "Quantity", "Date", "Amount"
            }
        );

        tableModel.setRowCount(0);

        List<Purchase> purchases =
            new PurchaseDAO().getAllPurchases();

        for (Purchase p : purchases) {

            tableModel.addRow(new Object[]{
                p.getPurchaseId(),
                "Product ID: " + p.getProductId()
                    + ", Supplier ID: " + p.getSupplierId(),
                p.getQuantity(),
                p.getPurchaseDate(),
                p.getTotalAmount()
            });
        }
    }

    // ================= SALES REPORT =================

    private void showSales() {

        tableModel.setColumnIdentifiers(
            new String[]{
                "Sale ID", "Details",
                "Quantity", "Date", "Amount"
            }
        );

        tableModel.setRowCount(0);

        List<Sale> sales =
            new SaleDAO().getAllSales();

        for (Sale s : sales) {

            tableModel.addRow(new Object[]{
                s.getSaleId(),
                "Product ID: " + s.getProductId(),
                s.getQuantity(),
                s.getSaleDate(),
                s.getTotalAmount()
            });
        }
    }
}
