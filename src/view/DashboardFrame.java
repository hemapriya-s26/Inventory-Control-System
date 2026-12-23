
package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import database.DBConnection;

public class DashboardFrame extends JFrame {

    private final Color NAVY = new Color(13, 48, 100);
    private final Color BLUE = new Color(0, 120, 230);
    private final Color BG = new Color(239, 245, 253);
    private final Color TEXT = new Color(20, 42, 85);
    private final Color WHITE = Color.WHITE;

    private JLabel productValue;
    private JLabel supplierValue;
    private JLabel purchaseValue;
    private JLabel salesValue;

    public DashboardFrame() {

        setTitle("Inventory Control System - Dashboard");
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= SIDEBAR =================

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(190, 750));
        sidebar.setBackground(NAVY);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 12, 20, 12));

        JLabel logo = new JLabel("▣ INVENTORY");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 19));
        logo.setForeground(WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel logoSub = new JLabel("CONTROL SYSTEM");
        logoSub.setFont(new Font("Segoe UI", Font.BOLD, 10));
        logoSub.setForeground(new Color(180, 205, 240));
        logoSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(logoSub);
        sidebar.add(Box.createVerticalStrut(45));

        addNavButton(sidebar, "⌂   Dashboard", true, "Dashboard");
        addNavButton(sidebar, "▣   Products", false, "Products");
        addNavButton(sidebar, "♟   Suppliers", false, "Suppliers");
        addNavButton(sidebar, "▣   Purchases", false, "Purchases");
        addNavButton(sidebar, "🛒   Sales", false, "Sales");
        addNavButton(sidebar, "▥   Reports", false, "Reports");

        sidebar.add(Box.createVerticalGlue());

        JButton logout = createNavButton("⇥   Logout", false);

        logout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        sidebar.add(logout);

        // ================= TOP HEADER =================

        JPanel topHeader = new JPanel(new BorderLayout());
        topHeader.setBackground(NAVY);
        topHeader.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel systemTitle = new JLabel(
            "📦  Inventory Control System"
        );

        systemTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 27)
        );

        systemTitle.setForeground(WHITE);

        JLabel admin = new JLabel("●  admin  ⌄");
        admin.setFont(new Font("Segoe UI", Font.BOLD, 15));
        admin.setForeground(WHITE);

        topHeader.add(systemTitle, BorderLayout.WEST);
        topHeader.add(admin, BorderLayout.EAST);

        // ================= MAIN CONTENT =================

        JPanel content = new JPanel(new BorderLayout(20, 20));
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel heading = new JLabel("⌂  Dashboard");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 27));
        heading.setForeground(TEXT);

        JPanel headingPanel = new JPanel(new BorderLayout());
        headingPanel.setOpaque(false);
        headingPanel.add(heading, BorderLayout.WEST);

        // ================= STATISTICS CARDS =================

        JPanel cards = new JPanel(new GridLayout(2, 2, 18, 18));
        cards.setOpaque(false);

        productValue = new JLabel("0");
        supplierValue = new JLabel("0");
        purchaseValue = new JLabel("0");
        salesValue = new JLabel("₹ 0.00");

        cards.add(createStatCard(
            "▣", "Total Products", productValue
        ));

        cards.add(createStatCard(
            "♟", "Total Suppliers", supplierValue
        ));

        cards.add(createStatCard(
            "🚚", "Total Purchases", purchaseValue
        ));

        cards.add(createStatCard(
            "🛒", "Total Sales Revenue", salesValue
        ));

        // ================= WELCOME PANEL =================

        JPanel welcomePanel = new JPanel(new BorderLayout(20, 10));
        welcomePanel.setBackground(new Color(205, 228, 255));

        welcomePanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(170, 205, 240)
                ),
                new EmptyBorder(20, 25, 20, 25)
            )
        );

        JLabel welcomeIcon = new JLabel("📊");
        welcomeIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 55));

        JPanel welcomeText = new JPanel();
        welcomeText.setOpaque(false);
        welcomeText.setLayout(
            new BoxLayout(welcomeText, BoxLayout.Y_AXIS)
        );

        JLabel welcomeTitle = new JLabel(
            "Welcome to Inventory Control System"
        );

        welcomeTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        welcomeTitle.setForeground(TEXT);

        JLabel welcomeSubtitle = new JLabel(
            "Efficient. Organized. Productive."
        );

        welcomeSubtitle.setFont(
            new Font("Segoe UI", Font.ITALIC, 13)
        );

        welcomeSubtitle.setForeground(new Color(45, 75, 120));

        welcomeText.add(welcomeTitle);
        welcomeText.add(Box.createVerticalStrut(8));
        welcomeText.add(welcomeSubtitle);

        welcomePanel.add(welcomeIcon, BorderLayout.WEST);
        welcomePanel.add(welcomeText, BorderLayout.CENTER);

        // ================= CENTER LAYOUT =================

        JPanel center = new JPanel(new BorderLayout(18, 18));
        center.setOpaque(false);

        center.add(headingPanel, BorderLayout.NORTH);
        center.add(cards, BorderLayout.CENTER);
        center.add(welcomePanel, BorderLayout.SOUTH);

        content.add(center, BorderLayout.CENTER);

        // ================= ADD COMPONENTS =================

        add(sidebar, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(topHeader, BorderLayout.NORTH);
        rightPanel.add(content, BorderLayout.CENTER);

        add(rightPanel, BorderLayout.CENTER);

        // LOAD DATABASE DATA

        loadDashboardData();

        setVisible(true);
    }

    // ================= NAVIGATION BUTTON =================

    private void addNavButton(
        JPanel sidebar,
        String text,
        boolean active,
        String page
    ) {

        JButton button = createNavButton(text, active);

        button.addActionListener(e -> {

            switch (page) {

                case "Products":
                    new ProductsFrame();
                    break;

                case "Suppliers":
                    new SupplierFrame();
                    break;

                case "Purchases":
                    new PurchaseFrame();
                    break;

                case "Sales":
                    new SaleFrame();
                    break;

                case "Reports":
                    new ReportFrame();
                    break;

                default:
                    break;
            }
        });

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(12));
    }

    private JButton createNavButton(
        String text,
        boolean active
    ) {

        JButton button = new JButton(text);

        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(WHITE);
        button.setBackground(
            active ? BLUE : NAVY
        );

        button.setBorder(
            new EmptyBorder(12, 12, 12, 8)
        );

        button.setFocusPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 45)
        );

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ================= STATISTICS CARD =================

    private JPanel createStatCard(
        String iconText,
        String title,
        JLabel value
    ) {

        JPanel card = new JPanel(new BorderLayout(15, 10));

        card.setBackground(WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(205, 220, 240)
                ),
                new EmptyBorder(20, 20, 20, 20)
            )
        );

        JLabel icon = new JLabel(iconText);
        icon.setFont(new Font("Segoe UI Emoji", Font.BOLD, 38));
        icon.setForeground(BLUE);

        JPanel details = new JPanel();
        details.setOpaque(false);

        details.setLayout(
            new BoxLayout(details, BoxLayout.Y_AXIS)
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 16)
        );

        titleLabel.setForeground(TEXT);

        value.setFont(
            new Font("Segoe UI", Font.BOLD, 25)
        );

        value.setForeground(TEXT);

        details.add(titleLabel);
        details.add(Box.createVerticalStrut(10));
        details.add(value);

        card.add(icon, BorderLayout.WEST);
        card.add(details, BorderLayout.CENTER);

        return card;
    }

    // ================= DATABASE STATISTICS =================

    private void loadDashboardData() {

        String sqlProducts =
            "SELECT COUNT(*) FROM products";

        String sqlSuppliers =
            "SELECT COUNT(*) FROM suppliers";

        String sqlPurchases =
            "SELECT COUNT(*) FROM purchases";

        String sqlSales =
            "SELECT COALESCE(SUM(total_amount), 0) FROM sales";

        try (Connection con = DBConnection.getConnection()) {

            productValue.setText(
                String.valueOf(getValue(con, sqlProducts))
            );

            supplierValue.setText(
                String.valueOf(getValue(con, sqlSuppliers))
            );

            purchaseValue.setText(
                String.valueOf(getValue(con, sqlPurchases))
            );

            double revenue = getAmount(con, sqlSales);

            salesValue.setText(
                String.format("₹ %,.2f", revenue)
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load dashboard data: "
                    + ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private int getValue(Connection con, String sql)
        throws Exception {

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }

    private double getAmount(Connection con, String sql)
        throws Exception {

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }
        }

        return 0;
    }
}
