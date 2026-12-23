
package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JCheckBox showPassword;

    private final Color BLUE = new Color(0, 105, 220);
    private final Color LIGHT_BG = new Color(225, 239, 255);
    private final Color TEXT = new Color(15, 45, 95);

    public LoginFrame() {

        setTitle("Inventory Control System - Login");
        setSize(1200, 780);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // ================= LEFT PANEL =================

        JPanel leftPanel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(2, 25, 75),
                    getWidth(), getHeight(),
                    new Color(0, 100, 210)
                );

                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Decorative blue curves

                g2.setColor(new Color(0, 150, 255, 100));

                g2.fillOval(
                    -180, 300, getWidth() + 350, 450
                );

                g2.setColor(new Color(0, 80, 180));

                g2.fillOval(
                    -180, 330, getWidth() + 350, 400
                );

                g2.dispose();
            }
        };

        leftPanel.setLayout(new BoxLayout(
            leftPanel, BoxLayout.Y_AXIS
        ));

        leftPanel.setBorder(
            new EmptyBorder(55, 35, 25, 35)
        );

        // Custom inventory logo

        LogoPanel logo = new LogoPanel();
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        logo.setPreferredSize(new Dimension(150, 125));
        logo.setMaximumSize(new Dimension(150, 125));

        // Heading

        JLabel brandTitle = new JLabel("INVENTORY");

        brandTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 43)
        );

        brandTitle.setForeground(Color.WHITE);
        brandTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel brandSubtitle = new JLabel("CONTROL SYSTEM");

        brandSubtitle.setFont(
            new Font("Segoe UI", Font.BOLD, 27)
        );

        brandSubtitle.setForeground(
            new Color(65, 190, 255)
        );

        brandSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Decorative line

        JPanel line = new JPanel();
        line.setBackground(new Color(60, 180, 255));
        line.setMaximumSize(new Dimension(280, 3));
        line.setPreferredSize(new Dimension(280, 3));

        // Description

        JLabel description = new JLabel(
            "<html><div style='text-align:center;'>"
            + "Manage your products, suppliers,<br>"
            + "purchases and sales in one place."
            + "</div></html>"
        );

        description.setFont(
            new Font("Segoe UI", Font.ITALIC, 17)
        );

        description.setForeground(
            new Color(225, 240, 255)
        );

        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalStrut(25));
        leftPanel.add(logo);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(brandTitle);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(brandSubtitle);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(line);
        leftPanel.add(Box.createVerticalStrut(30));
        leftPanel.add(description);

        leftPanel.add(Box.createVerticalGlue());

        // Warehouse image area
        // Optional image: src/images/warehouse.jpg

        JLabel warehouseImage = new JLabel();

        ImageIcon warehouseIcon = new ImageIcon(
            "src/images/warehouse.jpg"
        );

        if (warehouseIcon.getIconWidth() > 0) {

            Image image = warehouseIcon.getImage()
                .getScaledInstance(
                    560, 220, Image.SCALE_SMOOTH
                );

            warehouseImage.setIcon(new ImageIcon(image));

        } else {

            warehouseImage.setText(
                "WAREHOUSE  |  INVENTORY MANAGEMENT"
            );

            warehouseImage.setForeground(Color.WHITE);
            warehouseImage.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
            );

            warehouseImage.setHorizontalAlignment(
                SwingConstants.CENTER
            );
        }

        warehouseImage.setAlignmentX(Component.CENTER_ALIGNMENT);
        warehouseImage.setPreferredSize(
            new Dimension(560, 220)
        );

        warehouseImage.setMaximumSize(
            new Dimension(560, 220)
        );

        leftPanel.add(warehouseImage);

        // ================= RIGHT PANEL =================

        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(LIGHT_BG);

        JPanel loginCard = new JPanel();

        loginCard.setLayout(
            new BoxLayout(loginCard, BoxLayout.Y_AXIS)
        );

        loginCard.setBackground(Color.WHITE);

        loginCard.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(205, 220, 245), 1
                ),
                new EmptyBorder(45, 45, 45, 45)
            )
        );

        loginCard.setPreferredSize(
            new Dimension(510, 590)
        );

        // Welcome heading

        JLabel welcome = new JLabel("Welcome Back!");

        welcome.setFont(
            new Font("Segoe UI", Font.BOLD, 39)
        );

        welcome.setForeground(TEXT);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Sign in to your account"
        );

        subtitle.setFont(
            new Font("Segoe UI", Font.PLAIN, 20)
        );

        subtitle.setForeground(
            new Color(100, 120, 160)
        );

        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Username

        JLabel userLabel = new JLabel("Username");

        styleLabel(userLabel);

        usernameField = new JTextField();

        styleField(usernameField);

        usernameField.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(175, 195, 230), 1
                ),
                new EmptyBorder(10, 15, 10, 15)
            )
        );

        // Password

        JLabel passLabel = new JLabel("Password");

        styleLabel(passLabel);

        passwordField = new JPasswordField();

        styleField(passwordField);

        passwordField.setEchoChar('\u2022');

        // Show password

        showPassword = new JCheckBox("Show password");

        showPassword.setFont(
            new Font("Segoe UI", Font.PLAIN, 15)
        );

        showPassword.setForeground(
            new Color(100, 120, 160)
        );

        showPassword.setBackground(Color.WHITE);

        showPassword.setFocusPainted(false);

        showPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        showPassword.addActionListener(e -> {

            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('\u2022');
            }
        });

        // Login button

        loginButton = new JButton("➜   LOGIN");

        loginButton.setFont(
            new Font("Segoe UI", Font.BOLD, 19)
        );

        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(BLUE);

        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);

        loginButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        loginButton.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 55)
        );

        loginButton.setPreferredSize(
            new Dimension(400, 55)
        );

        loginButton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                loginButton.setBackground(
                    new Color(0, 80, 185)
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {
                loginButton.setBackground(BLUE);
            }
        });

        // Login functionality

        loginButton.addActionListener(e -> {

            String username = usernameField.getText().trim();

            String password = new String(
                passwordField.getPassword()
            );

            if (username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Login Required",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            dispose();
            new DashboardFrame();
        });

        // Enter key login

        passwordField.addActionListener(
            e -> loginButton.doClick()
        );

        // Add components to card

        loginCard.add(welcome);
        loginCard.add(Box.createVerticalStrut(10));

        loginCard.add(subtitle);
        loginCard.add(Box.createVerticalStrut(45));

        loginCard.add(userLabel);
        loginCard.add(Box.createVerticalStrut(10));

        loginCard.add(usernameField);
        loginCard.add(Box.createVerticalStrut(28));

        loginCard.add(passLabel);
        loginCard.add(Box.createVerticalStrut(10));

        loginCard.add(passwordField);
        loginCard.add(Box.createVerticalStrut(15));

        loginCard.add(showPassword);
        loginCard.add(Box.createVerticalStrut(30));

        loginCard.add(loginButton);

        rightPanel.add(loginCard);

        // ================= FINAL LAYOUT =================

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);

        setVisible(true);
    }

    // ================= FIELD STYLE =================

    private void styleField(JTextField field) {

        field.setFont(
            new Font("Segoe UI", Font.PLAIN, 17)
        );

        field.setForeground(TEXT);

        field.setBackground(
            new Color(250, 252, 255)
        );

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(175, 195, 230), 1
                ),
                new EmptyBorder(10, 15, 10, 15)
            )
        );

        field.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 55)
        );

        field.setPreferredSize(
            new Dimension(400, 55)
        );

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // ================= LABEL STYLE =================

    private void styleLabel(JLabel label) {

        label.setFont(
            new Font("Segoe UI", Font.BOLD, 17)
        );

        label.setForeground(TEXT);

        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // ================= CUSTOM INVENTORY LOGO =================

    private class LogoPanel extends JPanel {

        public LogoPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Cube logo

            Polygon top = new Polygon(
                new int[]{35, 75, 115, 75},
                new int[]{30, 10, 30, 52},
                4
            );

            Polygon left = new Polygon(
                new int[]{35, 75, 75, 35},
                new int[]{30, 52, 105, 83},
                4
            );

            Polygon right = new Polygon(
                new int[]{75, 115, 115, 75},
                new int[]{52, 30, 83, 105},
                4
            );

            g2.setColor(Color.WHITE);
            g2.fillPolygon(top);

            g2.setColor(new Color(20, 155, 255));
            g2.fillPolygon(left);

            g2.setColor(new Color(0, 90, 210));
            g2.fillPolygon(right);

            // Cube outlines

            g2.setColor(new Color(210, 235, 255));
            g2.setStroke(new BasicStroke(2));

            g2.drawPolygon(top);
            g2.drawPolygon(left);
            g2.drawPolygon(right);

            // Blue orbit

            g2.setColor(new Color(30, 190, 255));

            g2.setStroke(
                new BasicStroke(
                    5,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
                )
            );

            g2.drawArc(
                10, 35, 135, 85, 190, 180
            );

            g2.dispose();
        }
    }
}
