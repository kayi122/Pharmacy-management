/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;
import Dao.AgentDao;
import Model.Medecine;
import Model.Agent;
import Model.Company;
import dao.CompanyDao;
import dao.MedecineDao;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.ArrayList;
/**
 *
 * @author USER
 */
public class CompanyPage extends javax.swing.JFrame {

    private JPanel mainPanel;
    private JPanel leftSidePanel;
    private JPanel rightContentPanel;
    private JPanel formPanel;
    private JPanel navigationPanel;
    
    // Form Fields
    private JTextField companyIdField;
    private JTextField companyNameField;
    private JTextField experienceYearsField;
    private JTextField emailField;
    private JTextField phoneNoField;
    private JTextArea addressArea;
    private JScrollPane addressScrollPane;
    
    // Buttons
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;
    private JButton searchButton;
    private JButton refreshButton;
    private JButton viewMedicinesButton;
    private JButton viewAgentsButton;
    
    // Navigation Buttons
    private JButton dashboardButton;
    private JButton medicineButton;
    private JButton agentButton;
    private JButton exitButton;
    
    // Table and Data
    private JTable companyTable;
    private DefaultTableModel tableModel;
    private JScrollPane tableScrollPane;
    private JTextField searchField;
    
    // Status and Info
    private JLabel statusLabel;
    private JLabel recordCountLabel;
    private JProgressBar loadingBar;
    
    // Data Access
    private CompanyDao companyDao;
    private AgentDao agentDao;
    private MedecineDao medecineDao;
    private List<Company> currentCompanyList;
    
    // Colors - Same as Medicine Page
    private final Color PRIMARY_BLUE = new Color(41, 128, 185);
    private final Color SECONDARY_BLUE = new Color(52, 152, 219);
    private final Color ACCENT_COLOR = new Color(26, 188, 156);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_COLOR = new Color(44, 62, 80);
    private final Color LIGHT_TEXT = new Color(127, 140, 141);
    private final Color SUCCESS_COLOR = new Color(39, 174, 96);
    private final Color ERROR_COLOR = new Color(231, 76, 60);
    private final Color WARNING_COLOR = new Color(243, 156, 18);
    
    // Fonts
    private final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    private final Font SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font FIELD_FONT = new Font("Segoe UI", Font.PLAIN, 13);
    private final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 14);
    private final Font TABLE_FONT = new Font("Segoe UI", Font.PLAIN, 12);
    
    public CompanyPage() {
        try {
            // Initialize DAOs with error handling
            try {
                companyDao = new CompanyDao();
            } catch (Exception e) {
                System.err.println("Error initializing CompanyDao: " + e.getMessage());
                companyDao = null;
            }
            
            try {
                agentDao = new AgentDao();
            } catch (Exception e) {
                System.err.println("Error initializing AgentDao: " + e.getMessage());
                agentDao = null;
            }
            
            try {
                medecineDao = new MedecineDao();
            } catch (Exception e) {
                System.err.println("Error initializing MedecineDao: " + e.getMessage());
                medecineDao = null;
            }
            
            initializeComponents();
            setupTable();
            setupLayout();
            setupEventListeners();
            loadCompanyData();
            setFormProperties();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error initializing Company Page: " + e.getMessage());
        }
    }
    
    private void initializeComponents() {
        // Main panel
        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);
        
        // Left side panel with gradient
        leftSidePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, PRIMARY_BLUE,
                    getWidth(), getHeight(), SECONDARY_BLUE
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        leftSidePanel.setPreferredSize(new Dimension(280, 800));
        
        // Right content panel
        rightContentPanel = new JPanel(new BorderLayout());
        rightContentPanel.setBackground(BACKGROUND_COLOR);
        
        // Form panel
        formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            new EmptyBorder(25, 25, 25, 25)
        ));
        
        // Create form fields
        companyIdField = createCleanTextField("Auto-Generated");
        companyIdField.setEditable(false);
        companyIdField.setBackground(new Color(240, 240, 240));
        
        companyNameField = createCleanTextField("Company Name");
        experienceYearsField = createCleanTextField("Experience Years");
        emailField = createCleanTextField("Email Address");
        phoneNoField = createCleanTextField("Phone Number");
        
        // Address text area
        addressArea = new JTextArea(3, 20);
        addressArea.setFont(FIELD_FONT);
        addressArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        addressScrollPane = new JScrollPane(addressArea);
        addressScrollPane.setPreferredSize(new Dimension(200, 80));
        addressScrollPane.setMaximumSize(new Dimension(200, 80));
        
        // Buttons
        addButton = createStyledButton("ADD COMPANY", SUCCESS_COLOR);
        updateButton = createStyledButton("UPDATE", PRIMARY_BLUE);
        deleteButton = createStyledButton("DELETE", ERROR_COLOR);
        clearButton = createStyledButton("CLEAR FORM", LIGHT_TEXT);
        searchButton = createStyledButton("SEARCH", ACCENT_COLOR);
        refreshButton = createStyledButton("REFRESH", SECONDARY_BLUE);
        viewMedicinesButton = createStyledButton("VIEW MEDICINES", WARNING_COLOR);
        viewAgentsButton = createStyledButton("VIEW AGENTS", ACCENT_COLOR);
        
        // Navigation buttons
        dashboardButton = createNavigationButton("🏠 DASHBOARD", PRIMARY_BLUE);
        medicineButton = createNavigationButton("💊 MEDICINES", SUCCESS_COLOR);
        agentButton = createNavigationButton("👤 AGENTS", SECONDARY_BLUE);
        exitButton = createNavigationButton("🚪 EXIT", ERROR_COLOR);
        
        // Search field
        searchField = createCleanTextField("Search companies...");
        
        // Status components
        statusLabel = new JLabel(" ");
        statusLabel.setFont(FIELD_FONT);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        recordCountLabel = new JLabel("Total Records: 0");
        recordCountLabel.setFont(FIELD_FONT);
        recordCountLabel.setForeground(LIGHT_TEXT);
        
        loadingBar = new JProgressBar();
        loadingBar.setVisible(false);
        loadingBar.setPreferredSize(new Dimension(200, 4));
        loadingBar.setForeground(PRIMARY_BLUE);
    }
    
    private JTextField createCleanTextField(String placeholder) {
        JTextField field = new JTextField(placeholder);
        field.setFont(FIELD_FONT);
        field.setForeground(Color.GRAY);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        field.setPreferredSize(new Dimension(200, 38));
        field.setMaximumSize(new Dimension(200, 38));
        
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(TEXT_COLOR);
                }
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY_BLUE, 2),
                    BorderFactory.createEmptyBorder(9, 11, 9, 11)
                ));
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().trim().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                }
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                    BorderFactory.createEmptyBorder(10, 12, 10, 12)
                ));
            }
        });
        
        return field;
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setPreferredSize(new Dimension(140, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private JButton createNavigationButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        button.setPreferredSize(new Dimension(200, 45));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.brighter());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void setupTable() {
        try {
            System.out.println("Setting up company table...");
            
            String[] columnNames = {
                "ID", "Company Name", "Experience (Years)", "Email", 
                "Phone", "Address", "Medicines Count", "Agents Count"
            };
            
            tableModel = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            
            companyTable = new JTable(tableModel);
            companyTable.setFont(TABLE_FONT);
            companyTable.setRowHeight(35);
            companyTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            companyTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            companyTable.getTableHeader().setBackground(PRIMARY_BLUE);
            companyTable.getTableHeader().setForeground(Color.WHITE);
            companyTable.setGridColor(new Color(189, 195, 199));
            companyTable.setSelectionBackground(new Color(PRIMARY_BLUE.getRed(), PRIMARY_BLUE.getGreen(), PRIMARY_BLUE.getBlue(), 100));
            
            // Column widths
            companyTable.getColumnModel().getColumn(0).setPreferredWidth(50);   // ID
            companyTable.getColumnModel().getColumn(1).setPreferredWidth(150);  // Name
            companyTable.getColumnModel().getColumn(2).setPreferredWidth(100);  // Experience
            companyTable.getColumnModel().getColumn(3).setPreferredWidth(150);  // Email
            companyTable.getColumnModel().getColumn(4).setPreferredWidth(120);  // Phone
            companyTable.getColumnModel().getColumn(5).setPreferredWidth(200);  // Address
            companyTable.getColumnModel().getColumn(6).setPreferredWidth(100);  // Medicines
            companyTable.getColumnModel().getColumn(7).setPreferredWidth(100);  // Agents
            
            tableScrollPane = new JScrollPane(companyTable);
            tableScrollPane.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
            tableScrollPane.getViewport().setBackground(Color.WHITE);
            tableScrollPane.setPreferredSize(new Dimension(600, 400));
            
            // Enhanced cell renderer
            companyTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, 
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    
                    if (!isSelected) {
                        // Highlight companies with high experience
                        if (column == 2 && value != null) { // Experience column
                            try {
                                int experience = Integer.parseInt(value.toString());
                                if (experience >= 15) {
                                    component.setBackground(new Color(SUCCESS_COLOR.getRed(), SUCCESS_COLOR.getGreen(), SUCCESS_COLOR.getBlue(), 50));
                                } else if (experience >= 10) {
                                    component.setBackground(new Color(WARNING_COLOR.getRed(), WARNING_COLOR.getGreen(), WARNING_COLOR.getBlue(), 50));
                                } else {
                                    component.setBackground(Color.WHITE);
                                }
                            } catch (Exception e) {
                                component.setBackground(Color.WHITE);
                            }
                        } else {
                            component.setBackground(Color.WHITE);
                        }
                    }
                    
                    return component;
                }
            });
            
            // Table selection listener
            companyTable.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    loadSelectedCompany();
                }
            });
            
            System.out.println("Table setup completed successfully");
            
        } catch (Exception e) {
            System.err.println("Error in setupTable: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void setupLayout() {
        setupLeftPanel();
        setupRightPanel();
        
        mainPanel.add(leftSidePanel, BorderLayout.WEST);
        mainPanel.add(rightContentPanel, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private void setupLeftPanel() {
        leftSidePanel.setLayout(new BorderLayout());
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(30, 20, 30, 20));
        
        // Title
        JLabel titleLabel = new JLabel("COMPANY", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subTitleLabel = new JLabel("MANAGEMENT", SwingConstants.CENTER);
        subTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        subTitleLabel.setForeground(Color.WHITE);
        subTitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Navigation panel
        navigationPanel = createNavigationPanel();
        
        content.add(titleLabel);
        content.add(Box.createVerticalStrut(5));
        content.add(subTitleLabel);
        content.add(Box.createVerticalStrut(30));
        content.add(navigationPanel);
        content.add(Box.createVerticalGlue());
        
        leftSidePanel.add(content, BorderLayout.CENTER);
    }
    
    private JPanel createNavigationPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        dashboardButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        medicineButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        agentButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(dashboardButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(medicineButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(agentButton);
        panel.add(Box.createVerticalStrut(20));
        panel.add(exitButton);
        
        return panel;
    }
    
    private void setupRightPanel() {
        rightContentPanel.setLayout(new BorderLayout());
        
        // Top panel with search and actions
        JPanel topPanel = createTopPanel();
        
        // Center panel with form and table
        JPanel centerPanel = createCenterPanel();
        
        // Bottom panel with status
        JPanel bottomPanel = createBottomPanel();
        
        rightContentPanel.add(topPanel, BorderLayout.NORTH);
        rightContentPanel.add(centerPanel, BorderLayout.CENTER);
        rightContentPanel.add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(20, 20, 10, 20));
        
        // Search section
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setOpaque(false);
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(Box.createHorizontalStrut(10));
        searchPanel.add(searchField);
        searchPanel.add(Box.createHorizontalStrut(10));
        searchPanel.add(searchButton);
        
        // Action buttons
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actionPanel.setOpaque(false);
        actionPanel.add(refreshButton);
        actionPanel.add(Box.createHorizontalStrut(5));
        actionPanel.add(viewMedicinesButton);
        actionPanel.add(Box.createHorizontalStrut(5));
        actionPanel.add(viewAgentsButton);
        
        panel.add(searchPanel, BorderLayout.WEST);
        panel.add(actionPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(0, 20, 10, 20));
        
        // Form section
        JPanel formSection = createFormSection();
        
        // Table section
        JPanel tableSection = createTableSection();
        
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, formSection, tableSection);
        splitPane.setDividerLocation(350);
        splitPane.setResizeWeight(0.35);
        splitPane.setBorder(null);
        
        panel.add(splitPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createFormSection() {
        JPanel section = new JPanel(new BorderLayout());
        section.setBackground(BACKGROUND_COLOR);
        section.setBorder(new EmptyBorder(0, 0, 0, 10));
        
        // Form title
        JLabel formTitle = new JLabel("Company Details");
        formTitle.setFont(TITLE_FONT);
        formTitle.setForeground(TEXT_COLOR);
        formTitle.setBorder(new EmptyBorder(0, 0, 20, 0));
        
        // Form fields
        JPanel fieldsPanel = new JPanel();
        fieldsPanel.setLayout(new BoxLayout(fieldsPanel, BoxLayout.Y_AXIS));
        fieldsPanel.setOpaque(false);
        
        fieldsPanel.add(createFieldPanel("Company ID:", companyIdField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Company Name:", companyNameField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Experience Years:", experienceYearsField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Email Address:", emailField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Phone Number:", phoneNoField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Address:", addressScrollPane));
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonsPanel.setOpaque(false);
        buttonsPanel.setBorder(new EmptyBorder(25, 0, 0, 0));
        buttonsPanel.add(addButton);
        buttonsPanel.add(updateButton);
        buttonsPanel.add(deleteButton);
        buttonsPanel.add(clearButton);
        
        formPanel.add(formTitle);
        formPanel.add(fieldsPanel);
        formPanel.add(buttonsPanel);
        
        section.add(formPanel, BorderLayout.CENTER);
        
        return section;
    }
    
    private JPanel createFieldPanel(String labelText, JComponent field) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(250, field instanceof JScrollPane ? 100 : 60));
        
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT_COLOR);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(field);
        
        return panel;
    }
    
    private JPanel createTableSection() {
        JPanel section = new JPanel(new BorderLayout());
        section.setBackground(BACKGROUND_COLOR);
        section.setBorder(new EmptyBorder(0, 10, 0, 0));
        
        // Table title
        JLabel tableTitle = new JLabel("Company Directory");
        tableTitle.setFont(TITLE_FONT);
        tableTitle.setForeground(TEXT_COLOR);
        tableTitle.setBorder(new EmptyBorder(0, 0, 20, 0));
        
        section.add(tableTitle, BorderLayout.NORTH);
        
        if (tableScrollPane != null) {
            section.add(tableScrollPane, BorderLayout.CENTER);
        } else {
            JPanel placeholder = new JPanel();
            placeholder.setBackground(Color.WHITE);
            placeholder.add(new JLabel("Table loading..."));
            section.add(placeholder, BorderLayout.CENTER);
        }
        
        return section;
    }
    
    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(10, 20, 20, 20));
        
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setOpaque(false);
        statusPanel.add(recordCountLabel);
        statusPanel.add(Box.createHorizontalStrut(20));
        statusPanel.add(loadingBar);
        
        JPanel messagePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        messagePanel.setOpaque(false);
        messagePanel.add(statusLabel);
        
        panel.add(statusPanel, BorderLayout.WEST);
        panel.add(messagePanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void setupEventListeners() {
        // Company CRUD buttons
        addButton.addActionListener(e -> addCompany());
        updateButton.addActionListener(e -> updateCompany());
        deleteButton.addActionListener(e -> deleteCompany());
        clearButton.addActionListener(e -> clearForm());
        searchButton.addActionListener(e -> searchCompanies());
        refreshButton.addActionListener(e -> loadCompanyData());
        viewMedicinesButton.addActionListener(e -> viewCompanyMedicines());
        viewAgentsButton.addActionListener(e -> viewCompanyAgents());
        
        // Navigation button listeners
        dashboardButton.addActionListener(e -> goToDashboard());
        medicineButton.addActionListener(e -> goToMedicine());
        agentButton.addActionListener(e -> goToAgent());
        exitButton.addActionListener(e -> exitApplication());
        
        // Enter key for search
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    searchCompanies();
                }
            }
        });
    }
    
    private void addCompany() {
        if (!validateForm()) {
            return;
        }
        
        if (companyDao == null) {
            showStatus("❌ Company database service not available", ERROR_COLOR);
            return;
        }
        
        showLoading(true);
        showStatus("Adding new company...", PRIMARY_BLUE);
        
        SwingWorker<Company, Void> worker = new SwingWorker<Company, Void>() {
            @Override
            protected Company doInBackground() throws Exception {
                Company company = createCompanyFromForm();
                // Use appropriate method name based on your DAO implementation
                try {
                    if (hasMethod(companyDao.getClass(), "saveCompany")) {
                        return (Company) companyDao.getClass().getMethod("saveCompany", Company.class).invoke(companyDao, company);
                    } else if (hasMethod(companyDao.getClass(), "save")) {
                        return (Company) companyDao.getClass().getMethod("save", Company.class).invoke(companyDao, company);
                    } else if (hasMethod(companyDao.getClass(), "create")) {
                        return (Company) companyDao.getClass().getMethod("create", Company.class).invoke(companyDao, company);
                    } else {
                        throw new RuntimeException("No suitable save method found in CompanyDao");
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Error saving company: " + e.getMessage(), e);
                }
            }
            
            @Override
            protected void done() {
                try {
                    Company result = get();
                    if (result != null) {
                        showStatus("✅ Company added successfully! ID: " + result.getCompanyId(), SUCCESS_COLOR);
                        clearForm();
                        loadCompanyData();
                    } else {
                        showStatus("❌ Failed to add company", ERROR_COLOR);
                    }
                } catch (Exception e) {
                    showStatus("❌ Error adding company: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void updateCompany() {
        if (companyIdField.getText().trim().isEmpty() || companyIdField.getText().equals("Auto-Generated")) {
            showStatus("⚠️ Please select a company from the table to update", WARNING_COLOR);
            return;
        }
        
        if (!validateForm()) {
            return;
        }
        
        if (companyDao == null) {
            showStatus("❌ Company database service not available", ERROR_COLOR);
            return;
        }
        
        showLoading(true);
        showStatus("Updating company...", PRIMARY_BLUE);
        
        SwingWorker<Company, Void> worker = new SwingWorker<Company, Void>() {
            @Override
            protected Company doInBackground() throws Exception {
                Company company = createCompanyFromForm();
                company.setCompanyId(Integer.parseInt(companyIdField.getText()));
                try {
                    if (hasMethod(companyDao.getClass(), "updateCompany")) {
                        return (Company) companyDao.getClass().getMethod("updateCompany", Company.class).invoke(companyDao, company);
                    } else if (hasMethod(companyDao.getClass(), "update")) {
                        return (Company) companyDao.getClass().getMethod("update", Company.class).invoke(companyDao, company);
                    } else {
                        throw new RuntimeException("No suitable update method found in CompanyDao");
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Error updating company: " + e.getMessage(), e);
                }
            }
            
            @Override
            protected void done() {
                try {
                    Company result = get();
                    if (result != null) {
                        showStatus("✅ Company updated successfully!", SUCCESS_COLOR);
                        clearForm();
                        loadCompanyData();
                    } else {
                        showStatus("❌ Failed to update company", ERROR_COLOR);
                    }
                } catch (Exception e) {
                    showStatus("❌ Error updating company: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void deleteCompany() {
        if (companyIdField.getText().trim().isEmpty() || companyIdField.getText().equals("Auto-Generated")) {
            showStatus("⚠️ Please select a company from the table to delete", WARNING_COLOR);
            return;
        }
        
        if (companyDao == null) {
            showStatus("❌ Company database service not available", ERROR_COLOR);
            return;
        }
        
        int option = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this company?\n" +
            "Company: " + getFieldText(companyNameField, "Company Name") + "\n" +
            "This will also affect related medicines and agents!\n" +
            "This action cannot be undone!",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (option == JOptionPane.YES_OPTION) {
            showLoading(true);
            showStatus("Deleting company...", PRIMARY_BLUE);
            
            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                @Override
                protected Boolean doInBackground() throws Exception {
                    int companyId = Integer.parseInt(companyIdField.getText());
                    try {
                        if (hasMethod(companyDao.getClass(), "deleteCompany")) {
                            return (Boolean) companyDao.getClass().getMethod("deleteCompany", int.class).invoke(companyDao, companyId);
                        } else if (hasMethod(companyDao.getClass(), "delete")) {
                            return (Boolean) companyDao.getClass().getMethod("delete", int.class).invoke(companyDao, companyId);
                        } else {
                            throw new RuntimeException("No suitable delete method found in CompanyDao");
                        }
                    } catch (Exception e) {
                        throw new RuntimeException("Error deleting company: " + e.getMessage(), e);
                    }
                }
                
                @Override
                protected void done() {
                    try {
                        Boolean result = get();
                        if (result != null && result) {
                            showStatus("✅ Company deleted successfully!", SUCCESS_COLOR);
                            clearForm();
                            loadCompanyData();
                        } else {
                            showStatus("❌ Failed to delete company", ERROR_COLOR);
                        }
                    } catch (Exception e) {
                        showStatus("❌ Error deleting company: " + e.getMessage(), ERROR_COLOR);
                        e.printStackTrace();
                    } finally {
                        showLoading(false);
                    }
                }
            };
            worker.execute();
        }
    }
    
    private void searchCompanies() {
        String searchTerm = getFieldText(searchField, "Search companies...");
        if (searchTerm.isEmpty()) {
            loadCompanyData();
            return;
        }
        
        if (companyDao == null) {
            showStatus("❌ Company database service not available", ERROR_COLOR);
            return;
        }
        
        showLoading(true);
        showStatus("Searching companies...", PRIMARY_BLUE);
        
        SwingWorker<List<Company>, Void> worker = new SwingWorker<List<Company>, Void>() {
            @Override
            protected List<Company> doInBackground() throws Exception {
                List<Company> allCompanies = getAllCompanies();
                if (allCompanies == null) return new ArrayList<>();
                
                return allCompanies.stream()
                    .filter(company -> company.getName().toLowerCase().contains(searchTerm.toLowerCase()) ||
                                      company.getEmail().toLowerCase().contains(searchTerm.toLowerCase()) ||
                                      (company.getAddress() != null && company.getAddress().toLowerCase().contains(searchTerm.toLowerCase())))
                    .collect(java.util.stream.Collectors.toList());
            }
            
            @Override
            protected void done() {
                try {
                    List<Company> results = get();
                    currentCompanyList = results;
                    updateTable(results);
                    updateRecordCount(results != null ? results.size() : 0);
                    showStatus("🔍 Search completed. Found " + (results != null ? results.size() : 0) + " companies", SUCCESS_COLOR);
                } catch (Exception e) {
                    showStatus("❌ Error searching companies: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void viewCompanyMedicines() {
        if (companyIdField.getText().trim().isEmpty() || companyIdField.getText().equals("Auto-Generated")) {
            showStatus("⚠️ Please select a company to view its medicines", WARNING_COLOR);
            return;
        }
        
        showLoading(true);
        showStatus("Loading company medicines...", PRIMARY_BLUE);
        
        SwingWorker<List<Medecine>, Void> worker = new SwingWorker<List<Medecine>, Void>() {
            @Override
            protected List<Medecine> doInBackground() throws Exception {
                int companyId = Integer.parseInt(companyIdField.getText());
                return getCompanyMedicines(companyId);
            }
            
            @Override
            protected void done() {
                try {
                    List<Medecine> medicines = get();
                    showMedicinesDialog(medicines, getFieldText(companyNameField, "Company Name"));
                    showStatus("✅ Company medicines loaded successfully", SUCCESS_COLOR);
                } catch (Exception e) {
                    showStatus("❌ Error loading company medicines: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void viewCompanyAgents() {
        if (companyIdField.getText().trim().isEmpty() || companyIdField.getText().equals("Auto-Generated")) {
            showStatus("⚠️ Please select a company to view its agents", WARNING_COLOR);
            return;
        }
        
        showLoading(true);
        showStatus("Loading company agents...", PRIMARY_BLUE);
        
        SwingWorker<List<Agent>, Void> worker = new SwingWorker<List<Agent>, Void>() {
            @Override
            protected List<Agent> doInBackground() throws Exception {
                int companyId = Integer.parseInt(companyIdField.getText());
                return getCompanyAgents(companyId);
            }
            
            @Override
            protected void done() {
                try {
                    List<Agent> agents = get();
                    showAgentsDialog(agents, getFieldText(companyNameField, "Company Name"));
                    showStatus("✅ Company agents loaded successfully", SUCCESS_COLOR);
                } catch (Exception e) {
                    showStatus("❌ Error loading company agents: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    // Helper method to safely get all companies
    @SuppressWarnings("unchecked")
    private List<Company> getAllCompanies() {
        if (companyDao == null) return new ArrayList<>();
        
        try {
            if (hasMethod(companyDao.getClass(), "findAll")) {
                return (List<Company>) companyDao.getClass().getMethod("findAll").invoke(companyDao);
            } else if (hasMethod(companyDao.getClass(), "getAll")) {
                return (List<Company>) companyDao.getClass().getMethod("getAll").invoke(companyDao);
            } else {
                System.err.println("No suitable findAll method found in CompanyDao");
                return new ArrayList<>();
            }
        } catch (Exception e) {
            System.err.println("Error getting all companies: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    // Helper method to safely get company medicines
    @SuppressWarnings("unchecked")
    private List<Medecine> getCompanyMedicines(int companyId) {
        if (medecineDao == null) return new ArrayList<>();
        
        try {
            if (hasMethod(medecineDao.getClass(), "findByCompanyId")) {
                return (List<Medecine>) medecineDao.getClass().getMethod("findByCompanyId", int.class).invoke(medecineDao, companyId);
            } else {
                // Fallback: get all medicines and filter by company
                List<Medecine> allMedicines;
                if (hasMethod(medecineDao.getClass(), "findAll")) {
                    allMedicines = (List<Medecine>) medecineDao.getClass().getMethod("findAll").invoke(medecineDao);
                } else {
                    return new ArrayList<>();
                }
                
                return allMedicines.stream()
                    .filter(med -> med.getCompany() != null && med.getCompany().getCompanyId() == companyId)
                    .collect(java.util.stream.Collectors.toList());
            }
        } catch (Exception e) {
            System.err.println("Error getting company medicines: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    // Helper method to safely get company agents
    @SuppressWarnings("unchecked")
    private List<Agent> getCompanyAgents(int companyId) {
        if (agentDao == null) return new ArrayList<>();
        
        try {
            if (hasMethod(agentDao.getClass(), "findByCompanyId")) {
                return (List<Agent>) agentDao.getClass().getMethod("findByCompanyId", int.class).invoke(agentDao, companyId);
            } else {
                // Fallback: get all agents and filter by company
                List<Agent> allAgents;
                if (hasMethod(agentDao.getClass(), "findAll")) {
                    allAgents = (List<Agent>) agentDao.getClass().getMethod("findAll").invoke(agentDao);
                } else {
                    return new ArrayList<>();
                }
                
                return allAgents.stream()
                    .filter(agent -> agent.getCompany() != null && agent.getCompany().getCompId() == companyId)
                    .collect(java.util.stream.Collectors.toList());
            }
        } catch (Exception e) {
            System.err.println("Error getting company agents: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    // Helper method to check if a method exists
    private boolean hasMethod(Class<?> clazz, String methodName, Class<?>... parameterTypes) {
        try {
            clazz.getMethod(methodName, parameterTypes);
            return true;
        } catch (NoSuchMethodException e) {
            return false;
        }
    }
    
    private void showMedicinesDialog(List<Medecine> medicines, String companyName) {
        JDialog dialog = new JDialog(this, "Medicines for " + companyName, true);
        dialog.setSize(800, 500);
        dialog.setLocationRelativeTo(this);
        
        String[] columnNames = {"ID", "Medicine Name", "Batch No", "Quantity", "Price", "Expiry Date"};
        DefaultTableModel dialogTableModel = new DefaultTableModel(columnNames, 0);
        
        if (medicines != null) {
            for (Medecine medicine : medicines) {
                Object[] row = {
                    medicine.getMedId(),
                    medicine.getMedName(),
                    medicine.getBatchNo(),
                    medicine.getQuantity(),
                    String.format("$%.2f", medicine.getPrice()),
                    medicine.getExpiryDate() != null ? medicine.getExpiryDate().toString() : "N/A"
                };
                dialogTableModel.addRow(row);
            }
        }
        
        JTable dialogTable = new JTable(dialogTableModel);
        dialogTable.setFont(TABLE_FONT);
        dialogTable.setRowHeight(30);
        
        JScrollPane scrollPane = new JScrollPane(dialogTable);
        dialog.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton closeButton = createStyledButton("CLOSE", ERROR_COLOR);
        closeButton.addActionListener(e -> dialog.dispose());
        
        JLabel countLabel = new JLabel("Total Medicines: " + (medicines != null ? medicines.size() : 0));
        countLabel.setFont(FIELD_FONT);
        
        buttonPanel.add(countLabel);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(closeButton);
        
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void showAgentsDialog(List<Agent> agents, String companyName) {
        JDialog dialog = new JDialog(this, "Agents for " + companyName, true);
        dialog.setSize(600, 400);
        dialog.setLocationRelativeTo(this);
        
        String[] columnNames = {"ID", "Agent Name", "Phone", "Email"};
        DefaultTableModel dialogTableModel = new DefaultTableModel(columnNames, 0);
        
        if (agents != null) {
            for (Agent agent : agents) {
                Object[] row = {
                    getAgentId(agent),
                    agent.getName(),
                    getAgentPhone(agent),
                    getAgentEmail(agent)
                };
                dialogTableModel.addRow(row);
            }
        }
        
        JTable dialogTable = new JTable(dialogTableModel);
        dialogTable.setFont(TABLE_FONT);
        dialogTable.setRowHeight(30);
        
        JScrollPane scrollPane = new JScrollPane(dialogTable);
        dialog.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton closeButton = createStyledButton("CLOSE", ERROR_COLOR);
        closeButton.addActionListener(e -> dialog.dispose());
        
        JLabel countLabel = new JLabel("Total Agents: " + (agents != null ? agents.size() : 0));
        countLabel.setFont(FIELD_FONT);
        
        buttonPanel.add(countLabel);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(closeButton);
        
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    // Helper methods to safely get agent properties
    private String getAgentId(Agent agent) {
        try {
            if (hasMethod(agent.getClass(), "getAgentId")) {
                Object id = agent.getClass().getMethod("getAgentId").invoke(agent);
                return id != null ? id.toString() : "N/A";
            } else if (hasMethod(agent.getClass(), "getId")) {
                Object id = agent.getClass().getMethod("getId").invoke(agent);
                return id != null ? id.toString() : "N/A";
            }
        } catch (Exception e) {
            System.err.println("Error getting agent ID: " + e.getMessage());
        }
        return "N/A";
    }
    
    private String getAgentPhone(Agent agent) {
        try {
            if (hasMethod(agent.getClass(), "getPhoneNo")) {
                Object phone = agent.getClass().getMethod("getPhoneNo").invoke(agent);
                return phone != null ? phone.toString() : "N/A";
            } else if (hasMethod(agent.getClass(), "getPhone")) {
                Object phone = agent.getClass().getMethod("getPhone").invoke(agent);
                return phone != null ? phone.toString() : "N/A";
            }
        } catch (Exception e) {
            System.err.println("Error getting agent phone: " + e.getMessage());
        }
        return "N/A";
    }
    
    private String getAgentEmail(Agent agent) {
        try {
            if (hasMethod(agent.getClass(), "getEmail")) {
                Object email = agent.getClass().getMethod("getEmail").invoke(agent);
                return email != null ? email.toString() : "N/A";
            }
        } catch (Exception e) {
            System.err.println("Error getting agent email: " + e.getMessage());
        }
        return "N/A";
    }
    
    private void loadCompanyData() {
        showLoading(true);
        showStatus("Loading companies from database...", PRIMARY_BLUE);
        
        SwingWorker<List<Company>, Void> worker = new SwingWorker<List<Company>, Void>() {
            @Override
            protected List<Company> doInBackground() throws Exception {
                Thread.sleep(500); // Simulate loading
                return getAllCompanies();
            }
            
            @Override
            protected void done() {
                try {
                    currentCompanyList = get();
                    updateTable(currentCompanyList);
                    updateRecordCount(currentCompanyList != null ? currentCompanyList.size() : 0);
                    showStatus("✅ Companies loaded successfully", SUCCESS_COLOR);
                } catch (Exception e) {
                    showStatus("❌ Error loading companies: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void updateTable(List<Company> companies) {
        tableModel.setRowCount(0);
        
        if (companies != null) {
            for (Company company : companies) {
                // Get counts for medicines and agents
                int medicineCount = 0;
                int agentCount = 0;
                
                try {
                    List<Medecine> medicines = getCompanyMedicines(company.getCompanyId());
                    medicineCount = medicines != null ? medicines.size() : 0;
                    
                    List<Agent> agents = getCompanyAgents(company.getCompanyId());
                    agentCount = agents != null ? agents.size() : 0;
                } catch (Exception e) {
                    // Use 0 as default if error occurs
                    System.err.println("Error getting counts for company " + company.getCompanyId() + ": " + e.getMessage());
                }
                
                Object[] row = {
                    company.getCompanyId(),
                    company.getName(),
                    company.getExperienceYears(),
                    company.getEmail(),
                    company.getPhoneNo() != null ? company.getPhoneNo() : "N/A",
                    company.getAddress() != null ? company.getAddress() : "N/A",
                    medicineCount,
                    agentCount
                };
                tableModel.addRow(row);
            }
        }
    }
    
    private void loadSelectedCompany() {
        int selectedRow = companyTable.getSelectedRow();
        if (selectedRow >= 0 && currentCompanyList != null && selectedRow < currentCompanyList.size()) {
            Company company = currentCompanyList.get(selectedRow);
            
            companyIdField.setText(String.valueOf(company.getCompanyId()));
            companyIdField.setForeground(TEXT_COLOR);
            
            setFieldText(companyNameField, company.getName(), "Company Name");
            setFieldText(experienceYearsField, String.valueOf(company.getExperienceYears()), "Experience Years");
            setFieldText(emailField, company.getEmail(), "Email Address");
            setFieldText(phoneNoField, company.getPhoneNo(), "Phone Number");
            
            if (company.getAddress() != null && !company.getAddress().trim().isEmpty()) {
                addressArea.setText(company.getAddress());
            } else {
                addressArea.setText("");
            }
        }
    }
    
    private void setFieldText(JTextField field, String value, String placeholder) {
        if (value != null && !value.trim().isEmpty()) {
            field.setText(value);
            field.setForeground(TEXT_COLOR);
        } else {
            field.setText(placeholder);
            field.setForeground(Color.GRAY);
        }
    }
    
    private boolean validateForm() {
        String companyName = getFieldText(companyNameField, "Company Name");
        String experienceYears = getFieldText(experienceYearsField, "Experience Years");
        String email = getFieldText(emailField, "Email Address");
        
        if (companyName.isEmpty()) {
            showStatus("⚠️ Company name is required", WARNING_COLOR);
            companyNameField.requestFocus();
            return false;
        }
        
        if (experienceYears.isEmpty()) {
            showStatus("⚠️ Experience years is required", WARNING_COLOR);
            experienceYearsField.requestFocus();
            return false;
        }
        
        try {
            int years = Integer.parseInt(experienceYears);
            if (years < 0) {
                showStatus("⚠️ Experience years must be a positive number", WARNING_COLOR);
                experienceYearsField.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            showStatus("⚠️ Experience years must be a valid number", WARNING_COLOR);
            experienceYearsField.requestFocus();
            return false;
        }
        
        if (email.isEmpty()) {
            showStatus("⚠️ Email address is required", WARNING_COLOR);
            emailField.requestFocus();
            return false;
        }
        
        if (!isValidEmail(email)) {
            showStatus("⚠️ Please enter a valid email address", WARNING_COLOR);
            emailField.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private Company createCompanyFromForm() {
        Company company = new Company();
        
        company.setName(getFieldText(companyNameField, "Company Name"));
        company.setExperienceYears(Integer.parseInt(getFieldText(experienceYearsField, "Experience Years")));
        company.setEmail(getFieldText(emailField, "Email Address"));
        company.setPhoneNo(getFieldText(phoneNoField, "Phone Number"));
        company.setAddress(addressArea.getText().trim().isEmpty() ? null : addressArea.getText().trim());
        
        return company;
    }
    
    private void clearForm() {
        companyIdField.setText("Auto-Generated");
        companyIdField.setForeground(Color.GRAY);
        setFieldToPlaceholder(companyNameField, "Company Name");
        setFieldToPlaceholder(experienceYearsField, "Experience Years");
        setFieldToPlaceholder(emailField, "Email Address");
        setFieldToPlaceholder(phoneNoField, "Phone Number");
        addressArea.setText("");
        
        companyTable.clearSelection();
    }
    
    private void setFieldToPlaceholder(JTextField field, String placeholder) {
        field.setText(placeholder);
        field.setForeground(Color.GRAY);
    }
    
    private String getFieldText(JTextField field, String placeholder) {
        String text = field.getText().trim();
        return text.equals(placeholder) ? "" : text;
    }
    
    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
    
    // Navigation methods
    private void goToDashboard() {
        int option = JOptionPane.showConfirmDialog(this,
            "Navigate to Dashboard?",
            "Confirm Navigation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (option == JOptionPane.YES_OPTION) {
            this.dispose();
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(null, "Dashboard feature coming soon!", "Info", JOptionPane.INFORMATION_MESSAGE);
            });
        }
    }
    
    private void goToMedicine() {
        int option = JOptionPane.showConfirmDialog(this,
            "Navigate to Medicine Management?",
            "Confirm Navigation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (option == JOptionPane.YES_OPTION) {
            this.dispose();
            SwingUtilities.invokeLater(() -> {
                new MedecinePage().setVisible(true);
            });
        }
    }
    
    private void goToAgent() {
        int option = JOptionPane.showConfirmDialog(this,
            "Navigate to Agent Management?",
            "Confirm Navigation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (option == JOptionPane.YES_OPTION) {
            this.dispose();
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(null, "Agent Management feature coming soon!", "Info", JOptionPane.INFORMATION_MESSAGE);
            });
        }
    }
    
    private void exitApplication() {
        int option = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to exit the application?",
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (option == JOptionPane.YES_OPTION) {
            System.out.println("Application exiting...");
            System.exit(0);
        }
    }
    
    private void showStatus(String message, Color color) {
        statusLabel.setText(message);
        statusLabel.setForeground(color);
        
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(() -> {
                    if (statusLabel.getText().equals(message)) {
                        statusLabel.setText(" ");
                    }
                });
            }
        }, 5000);
    }
    
    private void showLoading(boolean loading) {
        loadingBar.setVisible(loading);
        if (loading) {
            loadingBar.setIndeterminate(true);
        } else {
            loadingBar.setIndeterminate(false);
        }
        
        // Disable buttons during loading
        addButton.setEnabled(!loading);
        updateButton.setEnabled(!loading);
        deleteButton.setEnabled(!loading);
        searchButton.setEnabled(!loading);
        refreshButton.setEnabled(!loading);
        viewMedicinesButton.setEnabled(!loading);
        viewAgentsButton.setEnabled(!loading);
    }
    
    private void updateRecordCount(int count) {
        recordCountLabel.setText("Total Records: " + count);
    }
    
    private void setFormProperties() {
        setTitle("PharmPack - Company Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setResizable(true);
        setMinimumSize(new Dimension(1000, 600));
    }
    
   
    /**
     * Creates new form CompanyPage
     */
   
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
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
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new CompanyPage().setVisible(true);
        });
    }
}
    /**
     * @param args the command line arguments
     */
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

