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
import dao.*;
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
public class AgentPage extends javax.swing.JFrame {

    private JPanel mainPanel;
    private JPanel leftSidePanel;
    private JPanel rightContentPanel;
    private JPanel formPanel;
    private JPanel navigationPanel;
    
    // Form Fields
    private JTextField agentIdField;
    private JTextField agentNameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JComboBox<Company> companyComboBox;
    
    // Buttons
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;
    private JButton searchButton;
    private JButton refreshButton;
    private JButton viewMedicinesButton;
    private JButton assignMedicineButton;
    private JButton changeCompanyButton;
    
    // Navigation Buttons
    private JButton dashboardButton;
    private JButton medicineButton;
    private JButton companyButton;
    private JButton exitButton;
    
    // Table and Data
    private JTable agentTable;
    private DefaultTableModel tableModel;
    private JScrollPane tableScrollPane;
    private JTextField searchField;
    
    // Status and Info
    private JLabel statusLabel;
    private JLabel recordCountLabel;
    private JProgressBar loadingBar;
    
    // Data Access
    private AgentDao agentDao;
    private CompanyDao companyDao;
    private MedecineDao medecineDao;
    private List<Agent> currentAgentList;
    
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
    
    public AgentPage() {
        try {
            // Initialize DAOs with error handling
            try {
                agentDao = new AgentDao();
            } catch (Exception e) {
                System.err.println("Error initializing AgentDao: " + e.getMessage());
                agentDao = null;
            }
            
            try {
                companyDao = new CompanyDao();
            } catch (Exception e) {
                System.err.println("Error initializing CompanyDao: " + e.getMessage());
                companyDao = null;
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
            loadAgentData();
            loadComboBoxData();
            setFormProperties();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error initializing Agent Page: " + e.getMessage());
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
        agentIdField = createCleanTextField("Auto-Generated");
        agentIdField.setEditable(false);
        agentIdField.setBackground(new Color(240, 240, 240));
        
        agentNameField = createCleanTextField("Agent Name");
        phoneField = createCleanTextField("Phone Number");
        emailField = createCleanTextField("Email Address");
        
        // Password field
        passwordField = new JPasswordField();
        passwordField.setFont(FIELD_FONT);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        passwordField.setPreferredSize(new Dimension(200, 38));
        passwordField.setMaximumSize(new Dimension(200, 38));
        
        // Company combo box
        companyComboBox = new JComboBox<>();
        setupComboBox(companyComboBox);
        
        // Buttons
        addButton = createStyledButton("ADD AGENT", SUCCESS_COLOR);
        updateButton = createStyledButton("UPDATE", PRIMARY_BLUE);
        deleteButton = createStyledButton("DELETE", ERROR_COLOR);
        clearButton = createStyledButton("CLEAR FORM", LIGHT_TEXT);
        searchButton = createStyledButton("SEARCH", ACCENT_COLOR);
        refreshButton = createStyledButton("REFRESH", SECONDARY_BLUE);
        viewMedicinesButton = createStyledButton("VIEW MEDICINES", WARNING_COLOR);
        assignMedicineButton = createStyledButton("ASSIGN MEDICINE", ACCENT_COLOR);
        changeCompanyButton = createStyledButton("CHANGE COMPANY", WARNING_COLOR);
        
        // Navigation buttons
        dashboardButton = createNavigationButton("🏠 DASHBOARD", PRIMARY_BLUE);
        medicineButton = createNavigationButton("💊 MEDICINES", SUCCESS_COLOR);
        companyButton = createNavigationButton("🏢 COMPANIES", ACCENT_COLOR);
        exitButton = createNavigationButton("🚪 EXIT", ERROR_COLOR);
        
        // Search field
        searchField = createCleanTextField("Search agents...");
        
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
    
    private void setupComboBox(JComboBox<?> comboBox) {
        comboBox.setFont(FIELD_FONT);
        comboBox.setPreferredSize(new Dimension(200, 38));
        comboBox.setMaximumSize(new Dimension(200, 38));
        comboBox.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
        comboBox.setBackground(Color.WHITE);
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
            System.out.println("Setting up agent table...");
            
            String[] columnNames = {
                "ID", "Agent Name", "Phone", "Email", "Company", "Medicines Count"
            };
            
            tableModel = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            
            agentTable = new JTable(tableModel);
            agentTable.setFont(TABLE_FONT);
            agentTable.setRowHeight(35);
            agentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            agentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            agentTable.getTableHeader().setBackground(PRIMARY_BLUE);
            agentTable.getTableHeader().setForeground(Color.WHITE);
            agentTable.setGridColor(new Color(189, 195, 199));
            agentTable.setSelectionBackground(new Color(PRIMARY_BLUE.getRed(), PRIMARY_BLUE.getGreen(), PRIMARY_BLUE.getBlue(), 100));
            
            // Column widths
            agentTable.getColumnModel().getColumn(0).setPreferredWidth(50);   // ID
            agentTable.getColumnModel().getColumn(1).setPreferredWidth(150);  // Name
            agentTable.getColumnModel().getColumn(2).setPreferredWidth(120);  // Phone
            agentTable.getColumnModel().getColumn(3).setPreferredWidth(180);  // Email
            agentTable.getColumnModel().getColumn(4).setPreferredWidth(150);  // Company
            agentTable.getColumnModel().getColumn(5).setPreferredWidth(120);  // Medicines Count
            
            tableScrollPane = new JScrollPane(agentTable);
            tableScrollPane.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
            tableScrollPane.getViewport().setBackground(Color.WHITE);
            tableScrollPane.setPreferredSize(new Dimension(600, 400));
            
            // Enhanced cell renderer
            agentTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, 
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    
                    if (!isSelected) {
                        // Highlight agents with many medicines
                        if (column == 5 && value != null) { // Medicines count column
                            try {
                                int medicineCount = Integer.parseInt(value.toString());
                                if (medicineCount >= 10) {
                                    component.setBackground(new Color(SUCCESS_COLOR.getRed(), SUCCESS_COLOR.getGreen(), SUCCESS_COLOR.getBlue(), 50));
                                } else if (medicineCount >= 5) {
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
            agentTable.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    loadSelectedAgent();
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
        JLabel titleLabel = new JLabel("AGENT", SwingConstants.CENTER);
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
        companyButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(dashboardButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(medicineButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(companyButton);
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
        actionPanel.add(assignMedicineButton);
        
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
        JLabel formTitle = new JLabel("Agent Details");
        formTitle.setFont(TITLE_FONT);
        formTitle.setForeground(TEXT_COLOR);
        formTitle.setBorder(new EmptyBorder(0, 0, 20, 0));
        
        // Form fields
        JPanel fieldsPanel = new JPanel();
        fieldsPanel.setLayout(new BoxLayout(fieldsPanel, BoxLayout.Y_AXIS));
        fieldsPanel.setOpaque(false);
        
        fieldsPanel.add(createFieldPanel("Agent ID:", agentIdField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Agent Name:", agentNameField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Phone Number:", phoneField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Email Address:", emailField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Password:", passwordField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Company:", companyComboBox));
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        buttonsPanel.setOpaque(false);
        buttonsPanel.setBorder(new EmptyBorder(25, 0, 0, 0));
        buttonsPanel.add(addButton);
        buttonsPanel.add(updateButton);
        buttonsPanel.add(deleteButton);
        buttonsPanel.add(clearButton);
        buttonsPanel.add(assignMedicineButton);
        buttonsPanel.add(changeCompanyButton);
        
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
        panel.setMaximumSize(new Dimension(250, 60));
        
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
        JLabel tableTitle = new JLabel("Agent Directory");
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
        // Agent CRUD buttons
        addButton.addActionListener(e -> addAgent());
        updateButton.addActionListener(e -> updateAgent());
        deleteButton.addActionListener(e -> deleteAgent());
        clearButton.addActionListener(e -> clearForm());
        searchButton.addActionListener(e -> searchAgents());
        refreshButton.addActionListener(e -> loadAgentData());
        viewMedicinesButton.addActionListener(e -> viewAgentMedicines());
        assignMedicineButton.addActionListener(e -> assignMedicineToAgent());
        changeCompanyButton.addActionListener(e -> changeAgentCompany());
        
        // Navigation button listeners
        dashboardButton.addActionListener(e -> goToDashboard());
        medicineButton.addActionListener(e -> goToMedicine());
        companyButton.addActionListener(e -> goToCompany());
        exitButton.addActionListener(e -> exitApplication());
        
        // Enter key for search
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    searchAgents();
                }
            }
        });
    }
    
    // Load combo box data from database
    private void loadComboBoxData() {
        try {
            if (companyDao != null) {
                List<Company> companies = getAllCompanies();
                companyComboBox.removeAllItems();
                if (companies != null && !companies.isEmpty()) {
                    for (Company company : companies) {
                        companyComboBox.addItem(company);
                    }
                } else {
                    // Add default company if none in database
                    Company defaultCompany = new Company();
                    defaultCompany.setName("No Company");
                    defaultCompany.setCompanyId(0);
                    companyComboBox.addItem(defaultCompany);
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading combo box data: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void addAgent() {
        if (!validateForm()) {
            return;
        }
        
        if (agentDao == null) {
            showStatus("❌ Agent database service not available", ERROR_COLOR);
            return;
        }
        
        showLoading(true);
        showStatus("Updating agent...", PRIMARY_BLUE);
        
        SwingWorker<Agent, Void> worker = new SwingWorker<Agent, Void>() {
            @Override
            protected Agent doInBackground() throws Exception {
                Agent agent = createAgentFromForm();
                setAgentId(agent, Integer.parseInt(agentIdField.getText()));
                return updateAgentInDao(agent);
            }
            
            @Override
            protected void done() {
                try {
                    Agent result = get();
                    if (result != null) {
                        showStatus("✅ Agent updated successfully!", SUCCESS_COLOR);
                        clearForm();
                        loadAgentData();
                    } else {
                        showStatus("❌ Failed to update agent", ERROR_COLOR);
                    }
                } catch (Exception e) {
                    showStatus("❌ Error updating agent: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void deleteAgent() {
        if (agentIdField.getText().trim().isEmpty() || agentIdField.getText().equals("Auto-Generated")) {
            showStatus("⚠️ Please select an agent from the table to delete", WARNING_COLOR);
            return;
        }
        
        if (agentDao == null) {
            showStatus("❌ Agent database service not available", ERROR_COLOR);
            return;
        }
        
        int option = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this agent?\n" +
            "Agent: " + getFieldText(agentNameField, "Agent Name") + "\n" +
            "This will also affect related medicines!\n" +
            "This action cannot be undone!",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (option == JOptionPane.YES_OPTION) {
            showLoading(true);
            showStatus("Deleting agent...", PRIMARY_BLUE);
            
            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                @Override
                protected Boolean doInBackground() throws Exception {
                    int agentId = Integer.parseInt(agentIdField.getText());
                    return deleteAgentFromDao(agentId);
                }
                
                @Override
                protected void done() {
                    try {
                        Boolean result = get();
                        if (result != null && result) {
                            showStatus("✅ Agent deleted successfully!", SUCCESS_COLOR);
                            clearForm();
                            loadAgentData();
                        } else {
                            showStatus("❌ Failed to delete agent", ERROR_COLOR);
                        }
                    } catch (Exception e) {
                        showStatus("❌ Error deleting agent: " + e.getMessage(), ERROR_COLOR);
                        e.printStackTrace();
                    } finally {
                        showLoading(false);
                    }
                }
            };
            worker.execute();
        }
    }
    
    private void searchAgents() {
        String searchTerm = getFieldText(searchField, "Search agents...");
        if (searchTerm.isEmpty()) {
            loadAgentData();
            return;
        }
        
        if (agentDao == null) {
            showStatus("❌ Agent database service not available", ERROR_COLOR);
            return;
        }
        
        showLoading(true);
        showStatus("Searching agents...", PRIMARY_BLUE);
        
        SwingWorker<List<Agent>, Void> worker = new SwingWorker<List<Agent>, Void>() {
            @Override
            protected List<Agent> doInBackground() throws Exception {
                List<Agent> allAgents = getAllAgents();
                if (allAgents == null) return new ArrayList<>();
                
                return allAgents.stream()
                    .filter(agent -> agent.getName().toLowerCase().contains(searchTerm.toLowerCase()) ||
                                    agent.getEmail().toLowerCase().contains(searchTerm.toLowerCase()) ||
                                    (agent.getPhone() != null && agent.getPhone().toLowerCase().contains(searchTerm.toLowerCase())))
                    .collect(java.util.stream.Collectors.toList());
            }
            
            @Override
            protected void done() {
                try {
                    List<Agent> results = get();
                    currentAgentList = results;
                    updateTable(results);
                    updateRecordCount(results != null ? results.size() : 0);
                    showStatus("🔍 Search completed. Found " + (results != null ? results.size() : 0) + " agents", SUCCESS_COLOR);
                } catch (Exception e) {
                    showStatus("❌ Error searching agents: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void viewAgentMedicines() {
        if (agentIdField.getText().trim().isEmpty() || agentIdField.getText().equals("Auto-Generated")) {
            showStatus("⚠️ Please select an agent to view their medicines", WARNING_COLOR);
            return;
        }
        
        showLoading(true);
        showStatus("Loading agent medicines...", PRIMARY_BLUE);
        
        SwingWorker<List<Medecine>, Void> worker = new SwingWorker<List<Medecine>, Void>() {
            @Override
            protected List<Medecine> doInBackground() throws Exception {
                int agentId = Integer.parseInt(agentIdField.getText());
                return getAgentMedicines(agentId);
            }
            
            @Override
            protected void done() {
                try {
                    List<Medecine> medicines = get();
                    showMedicinesDialog(medicines, getFieldText(agentNameField, "Agent Name"));
                    showStatus("✅ Agent medicines loaded successfully", SUCCESS_COLOR);
                } catch (Exception e) {
                    showStatus("❌ Error loading agent medicines: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void assignMedicineToAgent() {
        if (agentIdField.getText().trim().isEmpty() || agentIdField.getText().equals("Auto-Generated")) {
            showStatus("⚠️ Please select an agent to assign medicine", WARNING_COLOR);
            return;
        }
        
        // Get all available medicines
        showLoading(true);
        showStatus("Loading available medicines...", PRIMARY_BLUE);
        
        SwingWorker<List<Medecine>, Void> worker = new SwingWorker<List<Medecine>, Void>() {
            @Override
            protected List<Medecine> doInBackground() throws Exception {
                return getAllMedicines();
            }
            
            @Override
            protected void done() {
                try {
                    List<Medecine> allMedicines = get();
                    showAssignMedicineDialog(allMedicines);
                    showStatus("✅ Medicine assignment dialog opened", SUCCESS_COLOR);
                } catch (Exception e) {
                    showStatus("❌ Error loading medicines: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void changeAgentCompany() {
        if (agentIdField.getText().trim().isEmpty() || agentIdField.getText().equals("Auto-Generated")) {
            showStatus("⚠️ Please select an agent to change company", WARNING_COLOR);
            return;
        }
        
        List<Company> companies = getAllCompanies();
        if (companies == null || companies.isEmpty()) {
            showStatus("❌ No companies available", ERROR_COLOR);
            return;
        }
        
        Company selectedCompany = (Company) JOptionPane.showInputDialog(
            this,
            "Select new company for agent:",
            "Change Agent Company",
            JOptionPane.QUESTION_MESSAGE,
            null,
            companies.toArray(),
            null
        );
        
        if (selectedCompany != null) {
            showLoading(true);
            showStatus("Changing agent company...", PRIMARY_BLUE);
            
            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                @Override
                protected Boolean doInBackground() throws Exception {
                    int agentId = Integer.parseInt(agentIdField.getText());
                    return changeAgentCompanyInDao(agentId, selectedCompany.getCompanyId());
                }
                
                @Override
                protected void done() {
                    try {
                        Boolean result = get();
                        if (result != null && result) {
                            showStatus("✅ Agent company changed successfully!", SUCCESS_COLOR);
                            loadAgentData();
                        } else {
                            showStatus("❌ Failed to change agent company", ERROR_COLOR);
                        }
                    } catch (Exception e) {
                        showStatus("❌ Error changing agent company: " + e.getMessage(), ERROR_COLOR);
                        e.printStackTrace();
                    } finally {
                        showLoading(false);
                    }
                }
            };
            worker.execute();
        }
    }
    
    // Helper methods for DAO operations with reflection
    private Agent saveAgent(Agent agent) {
        try {
            if (hasMethod(agentDao.getClass(), "save", Agent.class)) {
                return (Agent) agentDao.getClass().getMethod("save", Agent.class).invoke(agentDao, agent);
            } else if (hasMethod(agentDao.getClass(), "saveAgent", Agent.class)) {
                return (Agent) agentDao.getClass().getMethod("saveAgent", Agent.class).invoke(agentDao, agent);
            } else if (hasMethod(agentDao.getClass(), "create", Agent.class)) {
                return (Agent) agentDao.getClass().getMethod("create", Agent.class).invoke(agentDao, agent);
            } else {
                throw new RuntimeException("No suitable save method found in AgentDao");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error saving agent: " + e.getMessage(), e);
        }
    }
    
    private Agent updateAgentInDao(Agent agent) {
        try {
            if (hasMethod(agentDao.getClass(), "update", Agent.class)) {
                return (Agent) agentDao.getClass().getMethod("update", Agent.class).invoke(agentDao, agent);
            } else if (hasMethod(agentDao.getClass(), "updateAgent", Agent.class)) {
                return (Agent) agentDao.getClass().getMethod("updateAgent", Agent.class).invoke(agentDao, agent);
            } else {
                throw new RuntimeException("No suitable update method found in AgentDao");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error updating agent: " + e.getMessage(), e);
        }
    }
    
    private Boolean deleteAgentFromDao(int agentId) {
        try {
            if (hasMethod(agentDao.getClass(), "delete", int.class)) {
                return (Boolean) agentDao.getClass().getMethod("delete", int.class).invoke(agentDao, agentId);
            } else if (hasMethod(agentDao.getClass(), "deleteAgent", int.class)) {
                return (Boolean) agentDao.getClass().getMethod("deleteAgent", int.class).invoke(agentDao, agentId);
            } else if (hasMethod(agentDao.getClass(), "delete", Long.class)) {
                return (Boolean) agentDao.getClass().getMethod("delete", Long.class).invoke(agentDao, Long.valueOf(agentId));
            } else {
                throw new RuntimeException("No suitable delete method found in AgentDao");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error deleting agent: " + e.getMessage(), e);
        }
    }
    
    private Boolean changeAgentCompanyInDao(int agentId, int companyId) {
        try {
            if (hasMethod(agentDao.getClass(), "changeAgentCompany", int.class, int.class)) {
                return (Boolean) agentDao.getClass().getMethod("changeAgentCompany", int.class, int.class).invoke(agentDao, agentId, companyId);
            } else {
                // Fallback: get agent, change company, update
                Agent agent = getAgentById(agentId);
                if (agent != null) {
                    Company company = getCompanyById(companyId);
                    setAgentCompany(agent, company);
                    Agent updated = updateAgentInDao(agent);
                    return updated != null;
                }
                return false;
            }
        } catch (Exception e) {
            System.err.println("Error changing agent company: " + e.getMessage());
            return false;
        }
    }
    
    // Helper methods to safely get data
    @SuppressWarnings("unchecked")
    private List<Agent> getAllAgents() {
        if (agentDao == null) return new ArrayList<>();
        
        try {
            if (hasMethod(agentDao.getClass(), "findAll")) {
                return (List<Agent>) agentDao.getClass().getMethod("findAll").invoke(agentDao);
            } else if (hasMethod(agentDao.getClass(), "getAll")) {
                return (List<Agent>) agentDao.getClass().getMethod("getAll").invoke(agentDao);
            } else {
                System.err.println("No suitable findAll method found in AgentDao");
                return new ArrayList<>();
            }
        } catch (Exception e) {
            System.err.println("Error getting all agents: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    @SuppressWarnings("unchecked")
    private List<Company> getAllCompanies() {
        if (companyDao == null) return new ArrayList<>();
        
        try {
            if (hasMethod(companyDao.getClass(), "findAll")) {
                return (List<Company>) companyDao.getClass().getMethod("findAll").invoke(companyDao);
            } else if (hasMethod(companyDao.getClass(), "getAll")) {
                return (List<Company>) companyDao.getClass().getMethod("getAll").invoke(companyDao);
            } else {
                return new ArrayList<>();
            }
        } catch (Exception e) {
            System.err.println("Error getting all companies: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    @SuppressWarnings("unchecked")
    private List<Medecine> getAllMedicines() {
        if (medecineDao == null) return new ArrayList<>();
        
        try {
            if (hasMethod(medecineDao.getClass(), "findAll")) {
                return (List<Medecine>) medecineDao.getClass().getMethod("findAll").invoke(medecineDao);
            } else if (hasMethod(medecineDao.getClass(), "getAll")) {
                return (List<Medecine>) medecineDao.getClass().getMethod("getAll").invoke(medecineDao);
            } else {
                return new ArrayList<>();
            }
        } catch (Exception e) {
            System.err.println("Error getting all medicines: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    @SuppressWarnings("unchecked")
    private List<Medecine> getAgentMedicines(int agentId) {
        if (medecineDao == null) return new ArrayList<>();
        
        try {
            if (hasMethod(medecineDao.getClass(), "findByAgentId", int.class)) {
                return (List<Medecine>) medecineDao.getClass().getMethod("findByAgentId", int.class).invoke(medecineDao, agentId);
            } else {
                // Fallback: get all medicines and filter by agent
                List<Medecine> allMedicines = getAllMedicines();
                return allMedicines.stream()
                    .filter(med -> med.getAgent() != null && getAgentIdFromMedicine(med) == agentId)
                    .collect(java.util.stream.Collectors.toList());
            }
        } catch (Exception e) {
            System.err.println("Error getting agent medicines: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    private Agent getAgentById(int agentId) {
        try {
            if (hasMethod(agentDao.getClass(), "findById", int.class)) {
                return (Agent) agentDao.getClass().getMethod("findById", int.class).invoke(agentDao, agentId);
            } else if (hasMethod(agentDao.getClass(), "getById", int.class)) {
                return (Agent) agentDao.getClass().getMethod("getById", int.class).invoke(agentDao, agentId);
            } else {
                return null;
            }
        } catch (Exception e) {
            System.err.println("Error getting agent by ID: " + e.getMessage());
            return null;
        }
    }
    
    private Company getCompanyById(int companyId) {
        try {
            if (hasMethod(companyDao.getClass(), "findById", int.class)) {
                return (Company) companyDao.getClass().getMethod("findById", int.class).invoke(companyDao, companyId);
            } else if (hasMethod(companyDao.getClass(), "getById", int.class)) {
                return (Company) companyDao.getClass().getMethod("getById", int.class).invoke(companyDao, companyId);
            } else {
                return null;
            }
        } catch (Exception e) {
            System.err.println("Error getting company by ID: " + e.getMessage());
            return null;
        }
    }
    
    // Helper methods to safely access Agent properties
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
    
    private void setAgentId(Agent agent, int id) {
        try {
            if (hasMethod(agent.getClass(), "setAgentId", int.class)) {
                agent.getClass().getMethod("setAgentId", int.class).invoke(agent, id);
            } else if (hasMethod(agent.getClass(), "setId", int.class)) {
                agent.getClass().getMethod("setId", int.class).invoke(agent, id);
            }
        } catch (Exception e) {
            System.err.println("Error setting agent ID: " + e.getMessage());
        }
    }
    
    private void setAgentCompany(Agent agent, Company company) {
        try {
            if (hasMethod(agent.getClass(), "setCompany", Company.class)) {
                agent.getClass().getMethod("setCompany", Company.class).invoke(agent, company);
            }
        } catch (Exception e) {
            System.err.println("Error setting agent company: " + e.getMessage());
        }
    }
    
    private int getAgentIdFromMedicine(Medecine medicine) {
        try {
            Agent agent = medicine.getAgent();
            if (agent != null) {
                if (hasMethod(agent.getClass(), "getAgentId")) {
                    Object id = agent.getClass().getMethod("getAgentId").invoke(agent);
                    return id != null ? Integer.parseInt(id.toString()) : 0;
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting agent ID from medicine: " + e.getMessage());
        }
        return 0;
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
    
    private void showMedicinesDialog(List<Medecine> medicines, String agentName) {
        JDialog dialog = new JDialog(this, "Medicines for " + agentName, true);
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
    
    private void showAssignMedicineDialog(List<Medecine> medicines) {
        if (medicines == null || medicines.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No medicines available to assign", "No Medicines", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        JDialog dialog = new JDialog(this, "Assign Medicine to Agent", true);
        dialog.setSize(600, 400);
        dialog.setLocationRelativeTo(this);
        
        String[] columnNames = {"Select", "ID", "Medicine Name", "Batch No", "Company"};
        DefaultTableModel dialogTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 0 ? Boolean.class : String.class;
            }
            
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 0; // Only checkbox column is editable
            }
        };
        
        for (Medecine medicine : medicines) {
            Object[] row = {
                false, // Checkbox
                medicine.getMedId(),
                medicine.getMedName(),
                medicine.getBatchNo(),
                medicine.getCompany() != null ? medicine.getCompany().getName() : "N/A"
            };
            dialogTableModel.addRow(row);
        }
        
        JTable dialogTable = new JTable(dialogTableModel);
        dialogTable.setFont(TABLE_FONT);
        dialogTable.setRowHeight(30);
        
        JScrollPane scrollPane = new JScrollPane(dialogTable);
        dialog.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton assignButton = createStyledButton("ASSIGN SELECTED", SUCCESS_COLOR);
        JButton cancelButton = createStyledButton("CANCEL", ERROR_COLOR);
        
        assignButton.addActionListener(e -> {
            List<Medecine> selectedMedicines = new ArrayList<>();
            for (int i = 0; i < dialogTableModel.getRowCount(); i++) {
                Boolean selected = (Boolean) dialogTableModel.getValueAt(i, 0);
                if (selected != null && selected) {
                    selectedMedicines.add(medicines.get(i));
                }
            }
            
            if (!selectedMedicines.isEmpty()) {
                assignMedicinesToAgent(selectedMedicines);
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Please select at least one medicine to assign", "No Selection", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(assignButton);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(cancelButton);
        
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void assignMedicinesToAgent(List<Medecine> medicines) {
        showLoading(true);
        showStatus("Assigning medicines to agent...", PRIMARY_BLUE);
        
        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                int agentId = Integer.parseInt(agentIdField.getText());
                int successCount = 0;
                
                for (Medecine medicine : medicines) {
                    try {
                        if (assignMedicineToAgentInDao(agentId, medicine.getMedId())) {
                            successCount++;
                        }
                    } catch (Exception e) {
                        System.err.println("Error assigning medicine " + medicine.getMedId() + " to agent " + agentId + ": " + e.getMessage());
                    }
                }
                
                return successCount > 0;
            }
            
            @Override
            protected void done() {
                try {
                    Boolean result = get();
                    if (result != null && result) {
                        showStatus("✅ Medicines assigned successfully!", SUCCESS_COLOR);
                        loadAgentData();
                    } else {
                        showStatus("❌ Failed to assign medicines", ERROR_COLOR);
                    }
                } catch (Exception e) {
                    showStatus("❌ Error assigning medicines: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private Boolean assignMedicineToAgentInDao(int agentId, Long medicineId) {
        try {
            if (hasMethod(agentDao.getClass(), "assignMedicine", int.class, Long.class)) {
                return (Boolean) agentDao.getClass().getMethod("assignMedicine", int.class, Long.class).invoke(agentDao, agentId, medicineId);
            } else if (hasMethod(agentDao.getClass(), "assignMedicineToAgent", int.class, Long.class)) {
                return (Boolean) agentDao.getClass().getMethod("assignMedicineToAgent", int.class, Long.class).invoke(agentDao, agentId, medicineId);
            } else {
                // Fallback: update medicine to set agent
                if (medecineDao != null) {
                    Medecine medicine = getMedicineById(medicineId);
                    if (medicine != null) {
                        Agent agent = getAgentById(agentId);
                        medicine.setAgent(agent);
                        return updateMedicine(medicine) != null;
                    }
                }
                return false;
            }
        } catch (Exception e) {
            System.err.println("Error assigning medicine to agent: " + e.getMessage());
            return false;
        }
    }
    
    private Medecine getMedicineById(Long medicineId) {
        try {
            if (hasMethod(medecineDao.getClass(), "findById", Long.class)) {
                return (Medecine) medecineDao.getClass().getMethod("findById", Long.class).invoke(medecineDao, medicineId);
            } else if (hasMethod(medecineDao.getClass(), "getById", Long.class)) {
                return (Medecine) medecineDao.getClass().getMethod("getById", Long.class).invoke(medecineDao, medicineId);
            }
        } catch (Exception e) {
            System.err.println("Error getting medicine by ID: " + e.getMessage());
        }
        return null;
    }
    
    private Medecine updateMedicine(Medecine medicine) {
        try {
            if (hasMethod(medecineDao.getClass(), "update", Medecine.class)) {
                return (Medecine) medecineDao.getClass().getMethod("update", Medecine.class).invoke(medecineDao, medicine);
            } else if (hasMethod(medecineDao.getClass(), "updateMedicine", Medecine.class)) {
                return (Medecine) medecineDao.getClass().getMethod("updateMedicine", Medecine.class).invoke(medecineDao, medicine);
            }
        } catch (Exception e) {
            System.err.println("Error updating medicine: " + e.getMessage());
        }
        return null;
    }
    
    private void loadAgentData() {
        showLoading(true);
        showStatus("Loading agents from database...", PRIMARY_BLUE);
        
        SwingWorker<List<Agent>, Void> worker = new SwingWorker<List<Agent>, Void>() {
            @Override
            protected List<Agent> doInBackground() throws Exception {
                Thread.sleep(500); // Simulate loading
                return getAllAgents();
            }
            
            @Override
            protected void done() {
                try {
                    currentAgentList = get();
                    updateTable(currentAgentList);
                    updateRecordCount(currentAgentList != null ? currentAgentList.size() : 0);
                    showStatus("✅ Agents loaded successfully", SUCCESS_COLOR);
                } catch (Exception e) {
                    showStatus("❌ Error loading agents: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void updateTable(List<Agent> agents) {
        tableModel.setRowCount(0);
        
        if (agents != null) {
            for (Agent agent : agents) {
                // Get medicine count for agent
                int medicineCount = 0;
                try {
                    List<Medecine> medicines = getAgentMedicines(Integer.parseInt(getAgentId(agent)));
                    medicineCount = medicines != null ? medicines.size() : 0;
                } catch (Exception e) {
                    // Use 0 as default if error occurs
                    System.err.println("Error getting medicine count for agent " + getAgentId(agent) + ": " + e.getMessage());
                }
                
                // Get company name
                String companyName = "N/A";
                try {
                    if (hasMethod(agent.getClass(), "getCompany")) {
                        Company company = (Company) agent.getClass().getMethod("getCompany").invoke(agent);
                        companyName = company != null ? company.getName() : "N/A";
                    }
                } catch (Exception e) {
                    // Use N/A as default
                }
                
                Object[] row = {
                    getAgentId(agent),
                    agent.getName(),
                    agent.getPhone() != null ? agent.getPhone() : "N/A",
                    agent.getEmail() != null ? agent.getEmail() : "N/A",
                    companyName,
                    medicineCount
                };
                tableModel.addRow(row);
            }
        }
    }
    
    private void loadSelectedAgent() {
        int selectedRow = agentTable.getSelectedRow();
        if (selectedRow >= 0 && currentAgentList != null && selectedRow < currentAgentList.size()) {
            Agent agent = currentAgentList.get(selectedRow);
            
            agentIdField.setText(getAgentId(agent));
            agentIdField.setForeground(TEXT_COLOR);
            
            setFieldText(agentNameField, agent.getName(), "Agent Name");
            setFieldText(phoneField, agent.getPhone(), "Phone Number");
            setFieldText(emailField, agent.getEmail(), "Email Address");
            passwordField.setText(""); // Don't show password for security
            
            // Set company selection
            try {
                if (hasMethod(agent.getClass(), "getCompany")) {
                    Company company = (Company) agent.getClass().getMethod("getCompany").invoke(agent);
                    if (company != null) {
                        companyComboBox.setSelectedItem(company);
                    }
                }
            } catch (Exception e) {
                System.err.println("Error setting company selection: " + e.getMessage());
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
        String agentName = getFieldText(agentNameField, "Agent Name");
        String phone = getFieldText(phoneField, "Phone Number");
        String email = getFieldText(emailField, "Email Address");
        String password = new String(passwordField.getPassword());
        
        if (agentName.isEmpty()) {
            showStatus("⚠️ Agent name is required", WARNING_COLOR);
            agentNameField.requestFocus();
            return false;
        }
        
        if (phone.isEmpty()) {
            showStatus("⚠️ Phone number is required", WARNING_COLOR);
            phoneField.requestFocus();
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
        
        // Only validate password for new agents (when ID is auto-generated)
        if (agentIdField.getText().equals("Auto-Generated") && password.trim().isEmpty()) {
            showStatus("⚠️ Password is required for new agents", WARNING_COLOR);
            passwordField.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private Agent createAgentFromForm() {
        Agent agent = new Agent();
        
        agent.setName(getFieldText(agentNameField, "Agent Name"));
        agent.setPhone(getFieldText(phoneField, "Phone Number"));
        agent.setEmail(getFieldText(emailField, "Email Address"));
        
        String password = new String(passwordField.getPassword());
        if (!password.trim().isEmpty()) {
            agent.setPassword(password);
        }
        
        // Set company if selected
        Company selectedCompany = (Company) companyComboBox.getSelectedItem();
        if (selectedCompany != null && selectedCompany.getCompanyId() != 0) {
            try {
                if (hasMethod(agent.getClass(), "setCompany", Company.class)) {
                    agent.getClass().getMethod("setCompany", Company.class).invoke(agent, selectedCompany);
                }
            } catch (Exception e) {
                System.err.println("Error setting company for agent: " + e.getMessage());
            }
        }
        
        return agent;
    }
    
    private void clearForm() {
        agentIdField.setText("Auto-Generated");
        agentIdField.setForeground(Color.GRAY);
        setFieldToPlaceholder(agentNameField, "Agent Name");
        setFieldToPlaceholder(phoneField, "Phone Number");
        setFieldToPlaceholder(emailField, "Email Address");
        passwordField.setText("");
        
        if (companyComboBox.getItemCount() > 0) {
            companyComboBox.setSelectedIndex(0);
        }
        
        agentTable.clearSelection();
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
    
    private void goToCompany() {
        int option = JOptionPane.showConfirmDialog(this,
            "Navigate to Company Management?",
            "Confirm Navigation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (option == JOptionPane.YES_OPTION) {
            this.dispose();
            SwingUtilities.invokeLater(() -> {
                new CompanyPage().setVisible(true);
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
        assignMedicineButton.setEnabled(!loading);
        changeCompanyButton.setEnabled(!loading);
    }
    
    private void updateRecordCount(int count) {
        recordCountLabel.setText("Total Records: " + count);
    }
    
    private void setFormProperties() {
        setTitle("PharmPack - Agent Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setResizable(true);
        setMinimumSize(new Dimension(1000, 600));
    }private void updateAgent() {
        if (agentIdField.getText().trim().isEmpty() || agentIdField.getText().equals("Auto-Generated")) {
            showStatus("⚠️ Please select an agent from the table to update", WARNING_COLOR);
            return;
        }
        
        if (!validateForm()) {
            return;
        }
             if (agentDao == null) {
            showStatus("❌ Agent database service not available", ERROR_COLOR);
            return;
        }
        
        showLoading(true);
        showStatus("Adding new agent...", PRIMARY_BLUE);
        
        SwingWorker<Agent, Void> worker = new SwingWorker<Agent, Void>() {
            @Override
            protected Agent doInBackground() throws Exception {
                Agent agent = createAgentFromForm();
                return saveAgent(agent);
            }
            
            @Override
            protected void done() {
                try {
                    Agent result = get();
                    if (result != null) {
                        showStatus("✅ Agent added successfully! ID: " + getAgentId(result), SUCCESS_COLOR);
                        clearForm();
                        loadAgentData();
                    } else {
                        showStatus("❌ Failed to add agent", ERROR_COLOR);
                    }
                } catch (Exception e) {
                    showStatus("❌ Error adding agent: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
   
    /**
     * Creates new form AgentPage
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
            new AgentPage().setVisible(true);
        });
    }
}
     
    /**
     * @param args the command line arguments
     */
   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

