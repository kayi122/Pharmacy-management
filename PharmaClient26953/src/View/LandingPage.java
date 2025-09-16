/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;
 import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
/**
 *
 * @author USER
 */
public class LandingPage extends javax.swing.JFrame implements ActionListener {

    
   // Components
    private JPanel mainPanel;
    private JPanel headerPanel;
    private JPanel contentPanel;
    private JPanel leftPanel;
    private JPanel rightPanel;
    private JButton btnSignUp;
    private JButton btnSignIn;
    private JButton btnGetStarted;
    private JLabel logoLabel;
    private JPanel illustrationPanel;
    
    // Colors - Matching the reference image
    private final Color BACKGROUND_START = new Color(0, 180, 219);
    private final Color BACKGROUND_END = new Color(38, 198, 218);
    private final Color WHITE = Color.WHITE;
    private final Color PRIMARY_BLUE = new Color(77, 208, 225);
    private final Color SECONDARY_BLUE = new Color(52, 152, 219);
    private final Color DARK_TEXT = new Color(44, 62, 80);
    private final Color LIGHT_TEXT = new Color(127, 140, 141);
    private final Color CARD_COLOR = new Color(255, 255, 255, 250);
    
    // Fonts
    private final Font LOGO_FONT = new Font("Arial", Font.BOLD, 28);
    private final Font NAV_FONT = new Font("Arial", Font.PLAIN, 14);
    private final Font TITLE_FONT = new Font("Arial", Font.BOLD, 56);
    private final Font DESC_FONT = new Font("Arial", Font.PLAIN, 18);
    private final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 16);
    
    public LandingPage() {
        initializeComponents();
        setupLayout();
        setupEventListeners();
        setFormProperties();
    }
    
    private void initializeComponents() {
        // Create main panel with custom background
        mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Create gradient background matching the image
                GradientPaint gradient = new GradientPaint(
                    0, 0, BACKGROUND_START,
                    getWidth(), getHeight(), BACKGROUND_END
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        
        headerPanel = new JPanel();
        contentPanel = new JPanel();
        leftPanel = new JPanel();
        rightPanel = new JPanel();
        illustrationPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawPharmacyIllustration(g);
            }
        };
        
        // Create buttons
        btnSignUp = createStyledButton("Sign up", false);
        btnSignIn = createStyledButton("Sign in", true);
        btnGetStarted = createGetStartedButton();
        
        // Create logo
        logoLabel = new JLabel("PHARMPACK");
        
        // Style components
        styleComponents();
    }
    
    private JButton createStyledButton(String text, boolean filled) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (filled) {
                    // Filled button style
                    Color bgColor = getModel().isRollover() ? PRIMARY_BLUE.darker() : PRIMARY_BLUE;
                    g2d.setColor(bgColor);
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                    g2d.setColor(WHITE);
                } else {
                    // Outline button style
                    Color borderColor = getModel().isRollover() ? PRIMARY_BLUE.darker() : PRIMARY_BLUE;
                    g2d.setColor(WHITE);
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                    g2d.setStroke(new BasicStroke(2));
                    g2d.setColor(borderColor);
                    g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 25, 25);
                    g2d.setColor(borderColor);
                }
                
                // Draw text
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 2;
                g2d.drawString(getText(), x, y);
            }
        };
        
        button.setFont(NAV_FONT);
        button.setPreferredSize(new Dimension(100, 40));
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private JButton createGetStartedButton() {
        JButton button = new JButton("GET STARTED") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Button background with gradient
                Color startColor = getModel().isRollover() ? PRIMARY_BLUE.darker() : PRIMARY_BLUE;
                Color endColor = startColor.darker();
                GradientPaint gradient = new GradientPaint(0, 0, startColor, 0, getHeight(), endColor);
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                
                // Shadow effect
                if (getModel().isRollover()) {
                    g2d.setColor(new Color(0, 0, 0, 30));
                    g2d.fillRoundRect(3, 3, getWidth() - 3, getHeight() - 3, 30, 30);
                }
                
                // Text
                g2d.setColor(WHITE);
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int textX = (getWidth() - fm.stringWidth("GET STARTED") - 20) / 2;
                int textY = (getHeight() + fm.getAscent()) / 2 - 2;
                g2d.drawString("GET STARTED", textX, textY);
                
                // Arrow
                int arrowX = textX + fm.stringWidth("GET STARTED") + 10;
                int arrowY = getHeight() / 2;
                g2d.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2d.drawLine(arrowX, arrowY, arrowX + 12, arrowY);
                g2d.drawLine(arrowX + 8, arrowY - 4, arrowX + 12, arrowY);
                g2d.drawLine(arrowX + 8, arrowY + 4, arrowX + 12, arrowY);
            }
        };
        
        button.setFont(BUTTON_FONT);
        button.setPreferredSize(new Dimension(200, 55));
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private void styleComponents() {
        // Logo styling
        logoLabel.setFont(LOGO_FONT);
        logoLabel.setForeground(PRIMARY_BLUE);
        
        // Panel styling
        headerPanel.setOpaque(false);
        contentPanel.setOpaque(false);
        leftPanel.setOpaque(false);
        rightPanel.setOpaque(false);
        illustrationPanel.setOpaque(false);
        illustrationPanel.setPreferredSize(new Dimension(600, 500));
    }
    
    private void setupLayout() {
        mainPanel.setLayout(new BorderLayout());
        
        // Header Panel with navigation
        setupHeaderPanel();
        
        // Content Panel
        setupContentPanel();
        
        // Main Panel
        JPanel whiteContainer = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw rounded white background
                g2d.setColor(CARD_COLOR);
                RoundRectangle2D roundedRectangle = new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 40, 40);
                g2d.fill(roundedRectangle);
                
                // Add subtle shadow
                g2d.setColor(new Color(0, 0, 0, 10));
                g2d.fillRoundRect(5, 5, getWidth() - 10, getHeight() - 10, 40, 40);
            }
        };
        whiteContainer.setLayout(new BorderLayout());
        whiteContainer.setBorder(new EmptyBorder(0, 0, 0, 0));
        whiteContainer.add(headerPanel, BorderLayout.NORTH);
        whiteContainer.add(contentPanel, BorderLayout.CENTER);
        
        // Add margin around the white container
        JPanel containerWrapper = new JPanel(new BorderLayout());
        containerWrapper.setOpaque(false);
        containerWrapper.setBorder(new EmptyBorder(30, 30, 30, 30));
        containerWrapper.add(whiteContainer, BorderLayout.CENTER);
        
        mainPanel.add(containerWrapper, BorderLayout.CENTER);
        add(mainPanel);
    }
    
    private void setupHeaderPanel() {
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBorder(new EmptyBorder(25, 40, 25, 40));
        headerPanel.setBackground(CARD_COLOR);
        
        // Logo section
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        logoPanel.setOpaque(false);
        logoPanel.add(logoLabel);
        
        // Navigation section
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 0));
        navPanel.setOpaque(false);
        
        String[] navItems = {"HOME", "ABOUT", "SERVICE", "CONTACT"};
        for (String item : navItems) {
            JLabel navLabel = new JLabel(item);
            navLabel.setFont(NAV_FONT);
            navLabel.setForeground(LIGHT_TEXT);
            navLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            // Add hover effect
            navLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    navLabel.setForeground(PRIMARY_BLUE);
                }
                
                @Override
                public void mouseExited(MouseEvent e) {
                    navLabel.setForeground(LIGHT_TEXT);
                }
            });
            
            navPanel.add(navLabel);
        }
        
        // Auth buttons section
        JPanel authPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        authPanel.setOpaque(false);
        authPanel.add(btnSignUp);
        authPanel.add(btnSignIn);
        
        headerPanel.add(logoPanel, BorderLayout.WEST);
        headerPanel.add(navPanel, BorderLayout.CENTER);
        headerPanel.add(authPanel, BorderLayout.EAST);
    }
    
    private void setupContentPanel() {
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(50, 40, 50, 40));
        
        // Left Panel (Text Content)
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(new EmptyBorder(50, 0, 0, 50));
        
        // Title - matching the image
        JLabel titleLabel1 = new JLabel("PHARMACY");
        titleLabel1.setFont(TITLE_FONT);
        titleLabel1.setForeground(DARK_TEXT);
        titleLabel1.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel titleLabel2 = new JLabel("STORE");
        titleLabel2.setFont(TITLE_FONT);
        titleLabel2.setForeground(PRIMARY_BLUE);
        titleLabel2.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Description - matching the image style
        JLabel descriptionLabel = new JLabel("<html>Complete pharmacy management solution for modern healthcare.<br>Manage inventory, prescriptions, sales analytics with our<br>advanced and user-friendly pharmacy system.</html>");
        descriptionLabel.setFont(DESC_FONT);
        descriptionLabel.setForeground(LIGHT_TEXT);
        descriptionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Features list (Enhanced feature)
        JPanel featuresPanel = new JPanel();
        featuresPanel.setLayout(new BoxLayout(featuresPanel, BoxLayout.Y_AXIS));
        featuresPanel.setOpaque(false);
        featuresPanel.setBorder(new EmptyBorder(30, 0, 30, 0));
        
        String[] features = {
            "✓ Real-time Inventory Management",
            "✓ Prescription Processing & Tracking", 
            "✓ Advanced Sales Analytics",
            "✓ Multi-user Agent System"
        };
        
        for (String feature : features) {
            JLabel featureLabel = new JLabel(feature);
            featureLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            featureLabel.setForeground(new Color(39, 174, 96));
            featureLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            featureLabel.setBorder(new EmptyBorder(5, 0, 5, 0));
            featuresPanel.add(featureLabel);
        }
        
        leftPanel.add(titleLabel1);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(titleLabel2);
        leftPanel.add(Box.createVerticalStrut(30));
        leftPanel.add(descriptionLabel);
        leftPanel.add(featuresPanel);
        leftPanel.add(btnGetStarted);
        btnGetStarted.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Right Panel (Illustration)
        rightPanel.setLayout(new BorderLayout());
        rightPanel.add(illustrationPanel, BorderLayout.CENTER);
        
        contentPanel.add(leftPanel, BorderLayout.WEST);
        contentPanel.add(rightPanel, BorderLayout.EAST);
    }
    
    private void drawPharmacyIllustration(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        
        // Background decorative circles (matching the image)
        g2d.setColor(new Color(77, 208, 225, 30));
        g2d.fillOval(centerX - 200, centerY - 200, 400, 400);
        
        g2d.setColor(new Color(77, 208, 225, 20));
        g2d.fillOval(centerX + 100, centerY - 250, 200, 200);
        
        // Enhanced Medicine Box (main focus like in image)
        drawEnhancedMedicineBox(g2d, centerX - 80, centerY - 60);
        
        // Pills blister pack
        drawBlisterPack(g2d, centerX - 150, centerY + 80);
        
        // Medicine bottles
        drawMedicineBottle(g2d, centerX + 100, centerY - 40, new Color(52, 152, 219));
        drawMedicineBottle(g2d, centerX + 150, centerY + 20, new Color(46, 204, 113));
        
        // Syringe (enhanced)
        drawSyringe(g2d, centerX + 80, centerY - 150);
        
        // Scattered pills (colorful like in image)
        drawColorfulPills(g2d, centerX, centerY);
        
        // Medical cross symbols
        drawMedicalCross(g2d, centerX - 220, centerY - 100, 25, new Color(46, 204, 113));
        drawMedicalCross(g2d, centerX + 220, centerY + 100, 20, new Color(231, 76, 60));
        
        // Floating hexagons (enhanced feature)
        drawFloatingHexagons(g2d, centerX, centerY);
    }
    
    private void drawEnhancedMedicineBox(Graphics2D g2d, int x, int y) {
        // Main box with gradient
        GradientPaint boxGradient = new GradientPaint(x, y, PRIMARY_BLUE, x + 120, y + 100, PRIMARY_BLUE.darker());
        g2d.setPaint(boxGradient);
        g2d.fillRoundRect(x, y, 120, 100, 20, 20);
        
        // Medical cross on box
        g2d.setColor(WHITE);
        g2d.fillRoundRect(x + 50, y + 20, 20, 60, 8, 8);
        g2d.fillRoundRect(x + 30, y + 40, 60, 20, 8, 8);
        
        // Box label
        g2d.setColor(WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 10));
        g2d.drawString("PHARMPACK", x + 25, y + 85);
        
        // 3D effect
        g2d.setColor(new Color(0, 0, 0, 50));
        g2d.fillRoundRect(x + 3, y + 3, 120, 100, 20, 20);
    }
    
    private void drawBlisterPack(Graphics2D g2d, int x, int y) {
        // Pack background
        g2d.setColor(new Color(236, 240, 241));
        g2d.fillRoundRect(x, y, 80, 40, 8, 8);
        g2d.setColor(new Color(189, 195, 199));
        g2d.drawRoundRect(x, y, 80, 40, 8, 8);
        
        // Pills in pack
        Color[] pillColors = {
            new Color(231, 76, 60),   // Red
            new Color(243, 156, 18),  // Orange
            new Color(46, 204, 113),  // Green
            PRIMARY_BLUE
        };
        
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 2; j++) {
                g2d.setColor(pillColors[(i + j) % pillColors.length]);
                g2d.fillOval(x + 10 + (i * 15), y + 8 + (j * 15), 12, 12);
                g2d.setColor(new Color(0, 0, 0, 30));
                g2d.drawOval(x + 10 + (i * 15), y + 8 + (j * 15), 12, 12);
            }
        }
    }
    
    private void drawMedicineBottle(Graphics2D g2d, int x, int y, Color bottleColor) {
        // Bottle with gradient
        GradientPaint bottleGradient = new GradientPaint(x, y, bottleColor, x + 30, y + 60, bottleColor.darker());
        g2d.setPaint(bottleGradient);
        g2d.fillRoundRect(x, y, 30, 60, 10, 10);
        
        // Bottle cap
        g2d.setColor(WHITE);
        g2d.fillOval(x + 3, y - 8, 24, 12);
        
        // Label
        g2d.setColor(WHITE);
        g2d.fillRoundRect(x + 3, y + 20, 24, 25, 4, 4);
        g2d.setColor(bottleColor.darker());
        g2d.setFont(new Font("Arial", Font.BOLD, 8));
        g2d.drawString("RX", x + 10, y + 35);
    }
    
    private void drawSyringe(Graphics2D g2d, int x, int y) {
        // Syringe body
        g2d.setColor(new Color(220, 220, 220));
        g2d.fillRoundRect(x, y, 80, 12, 6, 6);
        
        // Needle
        g2d.setColor(new Color(149, 165, 166));
        g2d.fillRect(x + 80, y + 3, 20, 6);
        
        // Plunger
        g2d.setColor(PRIMARY_BLUE);
        g2d.fillRoundRect(x - 15, y - 2, 18, 16, 4, 4);
        
        // Measurement marks
        g2d.setColor(new Color(100, 100, 100));
        for (int i = 0; i < 6; i++) {
            g2d.drawLine(x + 10 + (i * 12), y, x + 10 + (i * 12), y + 12);
        }
    }
    
    private void drawColorfulPills(Graphics2D g2d, int centerX, int centerY) {
        Color[] pillColors = {
            new Color(231, 76, 60),   // Red
            new Color(243, 156, 18),  // Orange  
            new Color(46, 204, 113),  // Green
            new Color(155, 89, 182),  // Purple
            PRIMARY_BLUE,
            new Color(241, 196, 15)   // Yellow
        };
        
        int[][] positions = {
            {centerX - 180, centerY + 150}, {centerX + 180, centerY - 80},
            {centerX - 100, centerY - 180}, {centerX + 160, centerY + 180},
            {centerX - 250, centerY + 50}, {centerX + 200, centerY - 150}
        };
        
        for (int i = 0; i < positions.length; i++) {
            int x = positions[i][0];
            int y = positions[i][1];
            Color pillColor = pillColors[i % pillColors.length];
            
            // Pill shadow
            g2d.setColor(new Color(0, 0, 0, 30));
            g2d.fillOval(x + 2, y + 2, 18, 18);
            
            // Main pill
            GradientPaint pillGradient = new GradientPaint(x, y, pillColor, x + 18, y + 18, pillColor.darker());
            g2d.setPaint(pillGradient);
            g2d.fillOval(x, y, 18, 18);
            
            // Highlight
            g2d.setColor(new Color(255, 255, 255, 100));
            g2d.fillOval(x + 3, y + 3, 8, 8);
        }
    }
    
    private void drawMedicalCross(Graphics2D g2d, int x, int y, int size, Color crossColor) {
        // Cross background
        g2d.setColor(WHITE);
        g2d.fillRoundRect(x, y, size, size, 8, 8);
        
        // Cross lines
        g2d.setColor(crossColor);
        int crossWidth = size / 4;
        g2d.fillRoundRect(x + (size - crossWidth) / 2, y + crossWidth, crossWidth, size - 2 * crossWidth, 3, 3);
        g2d.fillRoundRect(x + crossWidth, y + (size - crossWidth) / 2, size - 2 * crossWidth, crossWidth, 3, 3);
    }
    
    private void drawFloatingHexagons(Graphics2D g2d, int centerX, int centerY) {
        // Enhanced feature: Floating hexagons for modern look
        g2d.setColor(new Color(77, 208, 225, 60));
        
        int[][] hexPositions = {
            {centerX - 200, centerY - 150}, {centerX + 220, centerY - 100},
            {centerX - 150, centerY + 200}, {centerX + 180, centerY + 150}
        };
        
        for (int[] pos : hexPositions) {
            drawHexagon(g2d, pos[0], pos[1], 20);
        }
    }
    
    private void drawHexagon(Graphics2D g2d, int x, int y, int size) {
        int[] xPoints = new int[6];
        int[] yPoints = new int[6];
        
        for (int i = 0; i < 6; i++) {
            xPoints[i] = (int) (x + size * Math.cos(i * Math.PI / 3));
            yPoints[i] = (int) (y + size * Math.sin(i * Math.PI / 3));
        }
        
        g2d.fillPolygon(xPoints, yPoints, 6);
    }
    
    private void setupEventListeners() {
        btnSignUp.addActionListener(this);
        btnSignIn.addActionListener(this);
        btnGetStarted.addActionListener(this);
    }
    
    private void setFormProperties() {
        setTitle("PharmPack Solutions - Modern Pharmacy Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1300, 800);
        setLocationRelativeTo(null);
        setResizable(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSignUp) {
            openRegistrationForm();
        } else if (e.getSource() == btnSignIn) {
            openLoginForm();
        } else if (e.getSource() == btnGetStarted) {
            getStarted();
        }
    }
    
    private void openRegistrationForm() {
        JOptionPane.showMessageDialog(this,
            "Registration form will be opened here",
            "Registration",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void openLoginForm() {
        this.dispose();
        SwingUtilities.invokeLater(() -> {
            try {
                // Open your login form here
                new PharmPackLoginPage().setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null,
                    "Login form will be opened here",
                    "Login",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
    
    private void getStarted() {
        int option = JOptionPane.showOptionDialog(this,
            "Welcome to PharmPack Solutions!\n\nChoose an option to get started:",
            "Get Started",
            JOptionPane.YES_NO_CANCEL_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            new String[]{"Login as Agent", "Register New Agent", "View Demo"},
            "Login as Agent");
        
        switch (option) {
            case 0: // Login
                openLoginForm();
                break;
            case 1: // Register
                openRegistrationForm();
                break;
            case 2: // Demo
                JOptionPane.showMessageDialog(this,
                    "Demo mode will be available soon!",
                    "Demo",
                    JOptionPane.INFORMATION_MESSAGE);
                break;
        }
    }
    
    // Placeholder for login form class
    private static class PharmPackLoginPage extends JFrame {
        public PharmPackLoginPage() {
            setTitle("PharmPack Login");
            setSize(600, 400);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            JLabel label = new JLabel("Login Form - Replace with your actual login form", SwingConstants.CENTER);
            add(label);
        }
    }
    // Components

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

  public static void main(String[] args) {
    SwingUtilities.invokeLater(new Runnable() {
        @Override
        public void run() {
            try {
                new LandingPage().setVisible(true);
            } catch (Exception e) {
                System.err.println("Error creating landing page: " + e.getMessage());
                e.printStackTrace();
            }
        }
    });
} 
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

