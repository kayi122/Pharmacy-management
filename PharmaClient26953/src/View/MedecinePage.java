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
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.table.DefaultTableCellRenderer;
/**
 *
 * @author USER
 */
public class MedecinePage extends javax.swing.JFrame {

 private JPanel mainPanel;
    private JPanel leftSidePanel;
    private JPanel rightContentPanel;
    private JPanel formPanel;
    private JPanel navigationPanel;
    
    // Form Fields
    private JTextField medIdField;
    private JTextField medNameField;
    private JTextField batchNoField;
    private JTextField quantityField;
    private JTextField priceField;
    private JTextField expiryDateField;
    private JComboBox<Company> companyComboBox;
    private JComboBox<Agent> agentComboBox;
    
    // Buttons
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;
    private JButton searchButton;
    private JButton refreshButton;
    private JButton expiringButton;
    
    // Navigation Buttons
    private JButton dashboardButton;
    private JButton companyButton;
    private JButton agentButton;
    private JButton exitButton;
    
    // Table and Data
    private JTable medicineTable;
    private DefaultTableModel tableModel;
    private JScrollPane tableScrollPane;
    private JTextField searchField;
    
    // Status and Info
    private JLabel statusLabel;
    private JLabel recordCountLabel;
    private JProgressBar loadingBar;
    
    // Data Access
    private MedecineDao medecineDao;
    private AgentDao agentDao;
    private CompanyDao companyDao;
    private List<Medecine> currentMedicineList;
    
    // Colors - Same as Login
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
    
    // ✅ FIXED CONSTRUCTOR ORDER
    public MedecinePage() {
        try {
            medecineDao = new MedecineDao();
            agentDao = new AgentDao();
            companyDao = new CompanyDao();
            initializeComponents();
            setupTable();          // ✅ FIXED: Called BEFORE setupLayout
            setupLayout();         // ✅ FIXED: Called AFTER setupTable
            setupEventListeners();
            loadMedicineData();
            setFormProperties();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error initializing Medicine Page: " + e.getMessage());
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
        
        // ✅ FIXED: Create form fields properly
        medIdField = createCleanTextField("Auto-Generated");
        medIdField.setEditable(false);
        medIdField.setBackground(new Color(240, 240, 240));
        
        medNameField = createCleanTextField("Medicine Name");
        batchNoField = createCleanTextField("Batch Number");
        quantityField = createCleanTextField("Quantity");
        priceField = createCleanTextField("Price ($)");
        expiryDateField = createCleanTextField("Expiry Date (YYYY-MM-DD)");
        
        // ✅ FIXED: Combo boxes with proper initialization
        companyComboBox = new JComboBox<>();
        agentComboBox = new JComboBox<>();
        setupComboBox(companyComboBox);
        setupComboBox(agentComboBox);
        
        // Load combo box data
        loadComboBoxData();
        
        // ✅ FIXED: Buttons with proper functionality
        addButton = createStyledButton("ADD MEDICINE", SUCCESS_COLOR);
        updateButton = createStyledButton("UPDATE", PRIMARY_BLUE);
        deleteButton = createStyledButton("DELETE", ERROR_COLOR);
        clearButton = createStyledButton("CLEAR FORM", LIGHT_TEXT);
        searchButton = createStyledButton("SEARCH", ACCENT_COLOR);
        refreshButton = createStyledButton("REFRESH", SECONDARY_BLUE);
        expiringButton = createStyledButton("EXPIRING SOON", WARNING_COLOR);
        
        // ✅ ADDED: Navigation buttons
        dashboardButton = createNavigationButton("🏠 DASHBOARD", PRIMARY_BLUE);
        companyButton = createNavigationButton("🏢 COMPANIES", ACCENT_COLOR);
        agentButton = createNavigationButton("👤 AGENTS", SECONDARY_BLUE);
        exitButton = createNavigationButton("🚪 EXIT", ERROR_COLOR);
        
        // Search field
        searchField = createCleanTextField("Search medicines...");
        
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
    
    // ✅ FIXED: setupTable method with proper initialization
    private void setupTable() {
        try {
            System.out.println("Setting up medicine table...");
            
            String[] columnNames = {
                "ID", "Medicine Name", "Batch No", "Quantity", 
                "Price", "Expiry Date", "Company", "Agent"
            };
            
            tableModel = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            
            medicineTable = new JTable(tableModel);
            medicineTable.setFont(TABLE_FONT);
            medicineTable.setRowHeight(35);
            medicineTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            medicineTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            medicineTable.getTableHeader().setBackground(PRIMARY_BLUE);
            medicineTable.getTableHeader().setForeground(Color.WHITE);
            medicineTable.setGridColor(new Color(189, 195, 199));
            medicineTable.setSelectionBackground(new Color(PRIMARY_BLUE.getRed(), PRIMARY_BLUE.getGreen(), PRIMARY_BLUE.getBlue(), 100));
            
            // ✅ CRITICAL: Create tableScrollPane here
            tableScrollPane = new JScrollPane(medicineTable);
            tableScrollPane.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
            tableScrollPane.getViewport().setBackground(Color.WHITE);
            tableScrollPane.setPreferredSize(new Dimension(600, 400));
            
            // Enhanced cell renderer for expiry date warnings
            medicineTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, 
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    
                    if (!isSelected && column == 5) { // Expiry date column
                        try {
                            String expiryDateStr = value.toString();
                            if (!expiryDateStr.isEmpty()) {
                                Date expiryDate = new SimpleDateFormat("yyyy-MM-dd").parse(expiryDateStr);
                                Date currentDate = new Date();
                                long diffInDays = (expiryDate.getTime() - currentDate.getTime()) / (1000 * 60 * 60 * 24);
                                
                                if (diffInDays < 0) {
                                    component.setBackground(new Color(ERROR_COLOR.getRed(), ERROR_COLOR.getGreen(), ERROR_COLOR.getBlue(), 100));
                                } else if (diffInDays <= 14) {
                                    component.setBackground(new Color(WARNING_COLOR.getRed(), WARNING_COLOR.getGreen(), WARNING_COLOR.getBlue(), 100));
                                } else {
                                    component.setBackground(Color.WHITE);
                                }
                            } else {
                                component.setBackground(Color.WHITE);
                            }
                        } catch (Exception e) {
                            component.setBackground(Color.WHITE);
                        }
                    } else if (!isSelected) {
                        component.setBackground(Color.WHITE);
                    }
                    
                    return component;
                }
            });
            
            // Table selection listener
            medicineTable.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    loadSelectedMedicine();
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
        JLabel titleLabel = new JLabel("MEDICINE", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subTitleLabel = new JLabel("MANAGEMENT", SwingConstants.CENTER);
        subTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        subTitleLabel.setForeground(Color.WHITE);
        subTitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // ✅ ADDED: Navigation panel
        navigationPanel = createNavigationPanel();
        
        content.add(titleLabel);
        content.add(Box.createVerticalStrut(5));
        content.add(subTitleLabel);
        content.add(Box.createVerticalStrut(30));
        content.add(navigationPanel);
        content.add(Box.createVerticalGlue());
        
        leftSidePanel.add(content, BorderLayout.CENTER);
    }
    
    // ✅ ADDED: Navigation panel with all buttons
    private JPanel createNavigationPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        dashboardButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        companyButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        agentButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(dashboardButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(companyButton);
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
        actionPanel.add(expiringButton);
        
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
        JLabel formTitle = new JLabel("Medicine Details");
        formTitle.setFont(TITLE_FONT);
        formTitle.setForeground(TEXT_COLOR);
        formTitle.setBorder(new EmptyBorder(0, 0, 20, 0));
        
        // Form fields
        JPanel fieldsPanel = new JPanel();
        fieldsPanel.setLayout(new BoxLayout(fieldsPanel, BoxLayout.Y_AXIS));
        fieldsPanel.setOpaque(false);
        
        fieldsPanel.add(createFieldPanel("Medicine ID:", medIdField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Medicine Name:", medNameField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Batch Number:", batchNoField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Quantity:", quantityField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Price:", priceField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Expiry Date:", expiryDateField));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Company:", companyComboBox));
        fieldsPanel.add(Box.createVerticalStrut(12));
        fieldsPanel.add(createFieldPanel("Agent:", agentComboBox));
        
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
    
    // ✅ FIXED: createTableSection with null check
    private JPanel createTableSection() {
        JPanel section = new JPanel(new BorderLayout());
        section.setBackground(BACKGROUND_COLOR);
        section.setBorder(new EmptyBorder(0, 10, 0, 0));
        
        // Table title
        JLabel tableTitle = new JLabel("Medicine Inventory");
        tableTitle.setFont(TITLE_FONT);
        tableTitle.setForeground(TEXT_COLOR);
        tableTitle.setBorder(new EmptyBorder(0, 0, 20, 0));
        
        section.add(tableTitle, BorderLayout.NORTH);
        
        // ✅ CRITICAL FIX: Check if tableScrollPane exists
        if (tableScrollPane != null) {
            section.add(tableScrollPane, BorderLayout.CENTER);
        } else {
            JPanel placeholder = new JPanel();
            placeholder.setBackground(Color.WHITE);
            placeholder.add(new JLabel("Table loading..."));
            section.add(placeholder, BorderLayout.CENTER);
            System.err.println("Warning: tableScrollPane is null in createTableSection()");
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
        // Medicine CRUD buttons
        addButton.addActionListener(e -> addMedicine());
        updateButton.addActionListener(e -> updateMedicine());
        deleteButton.addActionListener(e -> deleteMedicine());
        clearButton.addActionListener(e -> clearForm());
        searchButton.addActionListener(e -> searchMedicines());
        refreshButton.addActionListener(e -> loadMedicineData());
        expiringButton.addActionListener(e -> showExpiringMedicines());
        
        // ✅ ADDED: Navigation button listeners
        dashboardButton.addActionListener(e -> goToDashboard());
        companyButton.addActionListener(e -> goToCompany());
        agentButton.addActionListener(e -> goToAgent());
        exitButton.addActionListener(e -> exitApplication());
        
        // Enter key for search
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    searchMedicines();
                }
            }
        });
    }
    
    // ✅ FIXED: Load combo box data from database
    private void loadComboBoxData() {
        try {
            // Load companies from database
            List<Company> companies = companyDao.findAll();
            companyComboBox.removeAllItems();
            if (companies != null) {
                for (Company company : companies) {
                    companyComboBox.addItem(company);
                }
            } else {
                // Add default companies if none in database
                companyComboBox.addItem(new Company("PharmaCorp", 15, "contact@pharmacorp.com"));
                companyComboBox.addItem(new Company("MediCare Inc", 8, "info@medicare.com"));
                companyComboBox.addItem(new Company("HealthPlus", 12, "support@healthplus.com"));
            }
            
            // Load agents from database
            List<Agent> agents = agentDao.findAll();
            agentComboBox.removeAllItems();
            if (agents != null) {
                for (Agent agent : agents) {
                    agentComboBox.addItem(agent);
                }
            } else {
                // Add default message if no agents
                agentComboBox.addItem(new Agent("Default Agent", "000", "agent@pharmpack.com"));
            }
            
        } catch (Exception e) {
            System.err.println("Error loading combo box data: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // ✅ FIXED: Add medicine functionality
    private void addMedicine() {
        if (!validateForm()) {
            return;
        }
        
        showLoading(true);
        showStatus("Adding new medicine...", PRIMARY_BLUE);
        
        SwingWorker<Medecine, Void> worker = new SwingWorker<Medecine, Void>() {
            @Override
            protected Medecine doInBackground() throws Exception {
                Medecine medicine = createMedicineFromForm();
                return medecineDao.saveMedicine(medicine);
            }
            
            @Override
            protected void done() {
                try {
                    Medecine result = get();
                    if (result != null) {
                        showStatus("✅ Medicine added successfully! ID: " + result.getMedId(), SUCCESS_COLOR);
                        clearForm();
                        loadMedicineData();
                    } else {
                        showStatus("❌ Failed to add medicine", ERROR_COLOR);
                    }
                } catch (Exception e) {
                    showStatus("❌ Error adding medicine: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    // ✅ FIXED: Update medicine functionality
    private void updateMedicine() {
        if (medIdField.getText().trim().isEmpty() || medIdField.getText().equals("Auto-Generated")) {
            showStatus("⚠️ Please select a medicine from the table to update", WARNING_COLOR);
            return;
        }
        
        if (!validateForm()) {
            return;
        }
        
        showLoading(true);
        showStatus("Updating medicine...", PRIMARY_BLUE);
        
        SwingWorker<Medecine, Void> worker = new SwingWorker<Medecine, Void>() {
            @Override
            protected Medecine doInBackground() throws Exception {
                Medecine medicine = createMedicineFromForm();
                medicine.setMedId(Long.parseLong(medIdField.getText()));
                return medecineDao.updateMedicine(medicine);
            }
            
            @Override
            protected void done() {
                try {
                    Medecine result = get();
                    if (result != null) {
                        showStatus("✅ Medicine updated successfully!", SUCCESS_COLOR);
                        clearForm();
                        loadMedicineData();
                    } else {
                        showStatus("❌ Failed to update medicine", ERROR_COLOR);
                    }
                } catch (Exception e) {
                    showStatus("❌ Error updating medicine: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    // ✅ FIXED: Delete medicine functionality
    private void deleteMedicine() {
        if (medIdField.getText().trim().isEmpty() || medIdField.getText().equals("Auto-Generated")) {
            showStatus("⚠️ Please select a medicine from the table to delete", WARNING_COLOR);
            return;
        }
        
        int option = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this medicine?\n" +
            "Medicine: " + getFieldText(medNameField, "Medicine Name") + "\n" +
            "This action cannot be undone!",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (option == JOptionPane.YES_OPTION) {
            showLoading(true);
            showStatus("Deleting medicine...", PRIMARY_BLUE);
            
            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                @Override
                protected Boolean doInBackground() throws Exception {
                    Long medId = Long.parseLong(medIdField.getText());
                    return medecineDao.deleteMedicine(medId);
                }
                
                @Override
                protected void done() {
                    try {
                        Boolean result = get();
                        if (result) {
                            showStatus("✅ Medicine deleted successfully!", SUCCESS_COLOR);
                            clearForm();
                            loadMedicineData();
                        } else {
                            showStatus("❌ Failed to delete medicine", ERROR_COLOR);
                        }
                    } catch (Exception e) {
                        showStatus("❌ Error deleting medicine: " + e.getMessage(), ERROR_COLOR);
                        e.printStackTrace();
                    } finally {
                        showLoading(false);
                    }
                }
            };
            worker.execute();
        }
    }
    
    private void searchMedicines() {
        String searchTerm = getFieldText(searchField, "Search medicines...");
        if (searchTerm.isEmpty()) {
            loadMedicineData();
            return;
        }
        
        showLoading(true);
        showStatus("Searching medicines...", PRIMARY_BLUE);
        
        SwingWorker<List<Medecine>, Void> worker = new SwingWorker<List<Medecine>, Void>() {
            @Override
            protected List<Medecine> doInBackground() throws Exception {
                List<Medecine> allMedicines = medecineDao.findAll();
                if (allMedicines == null) return null;
                
                return allMedicines.stream()
                    .filter(med -> med.getMedName().toLowerCase().contains(searchTerm.toLowerCase()) ||
                                  med.getBatchNo().toLowerCase().contains(searchTerm.toLowerCase()))
                    .collect(java.util.stream.Collectors.toList());
            }
            
            @Override
            protected void done() {
                try {
                    List<Medecine> results = get();
                    currentMedicineList = results;
                    updateTable(results);
                    updateRecordCount(results != null ? results.size() : 0);
                    showStatus("🔍 Search completed. Found " + (results != null ? results.size() : 0) + " medicines", SUCCESS_COLOR);
                } catch (Exception e) {
                    showStatus("❌ Error searching medicines: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void showExpiringMedicines() {
        showLoading(true);
        showStatus("Loading expiring medicines...", WARNING_COLOR);
        
        SwingWorker<List<Medecine>, Void> worker = new SwingWorker<List<Medecine>, Void>() {
            @Override
            protected List<Medecine> doInBackground() throws Exception {
                return medecineDao.findExpiringSoon();
            }
            
            @Override
            protected void done() {
                try {
                    List<Medecine> expiringMedicines = get();
                    currentMedicineList = expiringMedicines;
                    updateTable(expiringMedicines);
                    updateRecordCount(expiringMedicines != null ? expiringMedicines.size() : 0);
                    
                    if (expiringMedicines != null && !expiringMedicines.isEmpty()) {
                        showStatus("⚠️ Found " + expiringMedicines.size() + " medicines expiring soon!", WARNING_COLOR);
                        
                        JOptionPane.showMessageDialog(MedecinePage.this,
                            "⚠️ EXPIRY ALERT!\n\n" +
                            "Found " + expiringMedicines.size() + " medicines expiring within 14 days.\n" +
                            "Please check the inventory and take necessary action.",
                            "Medicine Expiry Warning",
                            JOptionPane.WARNING_MESSAGE);
                    } else {
                        showStatus("✅ No medicines expiring soon", SUCCESS_COLOR);
                    }
                } catch (Exception e) {
                    showStatus("❌ Error loading expiring medicines: " + e.getMessage(), ERROR_COLOR);
                    e.printStackTrace();
                } finally {
                    showLoading(false);
                }
            }
        };
        worker.execute();
    }
    
    private void loadMedicineData() {
        showLoading(true);
        showStatus("Loading medicines from database...", PRIMARY_BLUE);
        
        SwingWorker<List<Medecine>, Void> worker = new SwingWorker<List<Medecine>, Void>() {
            @Override
            protected List<Medecine> doInBackground() throws Exception {
                Thread.sleep(500); // Simulate loading
                return medecineDao.findAll();
            }
            
            @Override
            protected void done() {
                try {
                    currentMedicineList = get();
                    updateTable(currentMedicineList);
                    updateRecordCount(currentMedicineList != null ? currentMedicineList.size() : 0);
                    showStatus("✅ Medicines loaded successfully", SUCCESS_COLOR);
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
    
    private void updateTable(List<Medecine> medicines) {
        tableModel.setRowCount(0);
        
        if (medicines != null) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            
            for (Medecine medicine : medicines) {
                Object[] row = {
                    medicine.getMedId(),
                    medicine.getMedName(),
                    medicine.getBatchNo(),
                    medicine.getQuantity(),
                    String.format("$%.2f", medicine.getPrice()),
                    medicine.getExpiryDate() != null ? dateFormat.format(medicine.getExpiryDate()) : "",
                    medicine.getCompany() != null ? medicine.getCompany().getName() : "N/A",
                    medicine.getAgent() != null ? medicine.getAgent().getName() : "N/A"
                };
                tableModel.addRow(row);
            }
        }
    }
    
    private void loadSelectedMedicine() {
        int selectedRow = medicineTable.getSelectedRow();
        if (selectedRow >= 0 && currentMedicineList != null && selectedRow < currentMedicineList.size()) {
            Medecine medicine = currentMedicineList.get(selectedRow);
            
            medIdField.setText(medicine.getMedId().toString());
            medIdField.setForeground(TEXT_COLOR);
            
            setFieldText(medNameField, medicine.getMedName(), "Medicine Name");
            setFieldText(batchNoField, medicine.getBatchNo(), "Batch Number");
            setFieldText(quantityField, String.valueOf(medicine.getQuantity()), "Quantity");
            setFieldText(priceField, String.valueOf(medicine.getPrice()), "Price ($)");
            
            if (medicine.getExpiryDate() != null) {
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                setFieldText(expiryDateField, dateFormat.format(medicine.getExpiryDate()), "Expiry Date (YYYY-MM-DD)");
            }
            
            if (medicine.getCompany() != null) {
                companyComboBox.setSelectedItem(medicine.getCompany());
            }
            if (medicine.getAgent() != null) {
                agentComboBox.setSelectedItem(medicine.getAgent());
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
        String medName = getFieldText(medNameField, "Medicine Name");
        String batchNo = getFieldText(batchNoField, "Batch Number");
        String quantity = getFieldText(quantityField, "Quantity");
        String price = getFieldText(priceField, "Price ($)");
        String expiryDate = getFieldText(expiryDateField, "Expiry Date (YYYY-MM-DD)");
        
        if (medName.isEmpty()) {
            showStatus("⚠️ Medicine name is required", WARNING_COLOR);
            medNameField.requestFocus();
            return false;
        }
        
        if (batchNo.isEmpty()) {
            showStatus("⚠️ Batch number is required", WARNING_COLOR);
            batchNoField.requestFocus();
            return false;
        }
        
        if (quantity.isEmpty()) {
            showStatus("⚠️ Quantity is required", WARNING_COLOR);
            quantityField.requestFocus();
            return false;
        }
        
        try {
            int qty = Integer.parseInt(quantity);
            if (qty < 0) {
                showStatus("⚠️ Quantity must be a positive number", WARNING_COLOR);
                quantityField.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            showStatus("⚠️ Quantity must be a valid number", WARNING_COLOR);
            quantityField.requestFocus();
            return false;
        }
        
        if (price.isEmpty()) {
            showStatus("⚠️ Price is required", WARNING_COLOR);
            priceField.requestFocus();
            return false;
        }
        
        try {
            double priceValue = Double.parseDouble(price);
            if (priceValue < 0) {
                showStatus("⚠️ Price must be a positive number", WARNING_COLOR);
                priceField.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            showStatus("⚠️ Price must be a valid number", WARNING_COLOR);
            priceField.requestFocus();
            return false;
        }
        
        if (expiryDate.isEmpty()) {
            showStatus("⚠️ Expiry date is required", WARNING_COLOR);
            expiryDateField.requestFocus();
            return false;
        }
        
        if (!isValidDateFormat(expiryDate)) {
            showStatus("⚠️ Expiry date must be in YYYY-MM-DD format", WARNING_COLOR);
            expiryDateField.requestFocus();
            return false;
        }
        
        if (companyComboBox.getSelectedItem() == null) {
            showStatus("⚠️ Please select a company", WARNING_COLOR);
            return false;
        }
        
        if (agentComboBox.getSelectedItem() == null) {
            showStatus("⚠️ Please select an agent", WARNING_COLOR);
            return false;
        }
        
        return true;
    }
    
    private Medecine createMedicineFromForm() {
        Medecine medicine = new Medecine();
        
        medicine.setMedName(getFieldText(medNameField, "Medicine Name"));
        medicine.setBatchNo(getFieldText(batchNoField, "Batch Number"));
        medicine.setQuantity(Integer.parseInt(getFieldText(quantityField, "Quantity")));
        medicine.setPrice(Double.parseDouble(getFieldText(priceField, "Price ($)")));
        
        // Parse expiry date
        String expiryDateStr = getFieldText(expiryDateField, "Expiry Date (YYYY-MM-DD)");
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            medicine.setExpiryDate(dateFormat.parse(expiryDateStr));
        } catch (Exception e) {
            medicine.setExpiryDate(new Date());
        }
        
        medicine.setCompany((Company) companyComboBox.getSelectedItem());
        medicine.setAgent((Agent) agentComboBox.getSelectedItem());
        medicine.setExpiryNotified(false);
        medicine.setExpired(false);
        
        return medicine;
    }
    
    private void clearForm() {
        medIdField.setText("Auto-Generated");
        medIdField.setForeground(Color.GRAY);
        setFieldToPlaceholder(medNameField, "Medicine Name");
        setFieldToPlaceholder(batchNoField, "Batch Number");
        setFieldToPlaceholder(quantityField, "Quantity");
        setFieldToPlaceholder(priceField, "Price ($)");
        setFieldToPlaceholder(expiryDateField, "Expiry Date (YYYY-MM-DD)");
        
        if (companyComboBox.getItemCount() > 0) {
            companyComboBox.setSelectedIndex(0);
        }
        if (agentComboBox.getItemCount() > 0) {
            agentComboBox.setSelectedIndex(0);
        }
        medicineTable.clearSelection();
    }
    
    private void setFieldToPlaceholder(JTextField field, String placeholder) {
        field.setText(placeholder);
        field.setForeground(Color.GRAY);
    }
    
    private String getFieldText(JTextField field, String placeholder) {
        String text = field.getText().trim();
        return text.equals(placeholder) ? "" : text;
    }
    
    private boolean isValidDateFormat(String date) {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            dateFormat.setLenient(false);
            dateFormat.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    // ✅ ADDED: Navigation methods
    private void goToDashboard() {
        int option = JOptionPane.showConfirmDialog(this,
            "Navigate to Dashboard?",
            "Confirm Navigation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (option == JOptionPane.YES_OPTION) {
            this.dispose();
            // TODO: Open Dashboard window
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(null, "Dashboard feature coming soon!", "Info", JOptionPane.INFORMATION_MESSAGE);
                // new Dashboard().setVisible(true);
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
            // TODO: Open Company management window
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(null, "Company Management feature coming soon!", "Info", JOptionPane.INFORMATION_MESSAGE);
                // new CompanyPage().setVisible(true);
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
            // TODO: Open Agent management window
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(null, "Agent Management feature coming soon!", "Info", JOptionPane.INFORMATION_MESSAGE);
                // new AgentPage().setVisible(true);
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
        expiringButton.setEnabled(!loading);
    }
    
    private void updateRecordCount(int count) {
        recordCountLabel.setText("Total Records: " + count);
    }
    
    private void setFormProperties() {
        setTitle("PharmPack - Medicine Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setResizable(true);
        setMinimumSize(new Dimension(1000, 600));
    }

    /**
     * Creates new form MedecinePage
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
            new MedecinePage().setVisible(true);
        });
    }

    private static class currentMedicineList {

        public currentMedicineList() {
        }
    }
}
    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

