/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;

import model.AgentModel;
import model.MedecineModel;
import model.CompanyModel;
import service.AgentService;
import service.MedecineService;
import service.CompanyService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.regex.Pattern;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileOutputStream;
import static javax.swing.UIManager.setLookAndFeel;
import sun.management.Agent;
/**
 *
 * @author USER
 */
public class SellingPage extends javax.swing.JFrame {

    private static void setLookAndFeel() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }


    // RMI Services
    private AgentService agentService;
    private MedecineService medicineService;
    private CompanyService companyService;
    
    // UI Components
    private JTextField sellerIdField;
    private JTextField medicineField;
    private JTextField quantityField;
    private JTextField searchField;
    private JTable medicineTable;
    private DefaultTableModel tableModel;
    private JTextArea billArea;
    private JLabel dateLabel;
    private JLabel totalLabel;
    private JLabel sellerNameLabel;
    
    // Billing Data
    private List<BillItem> billItems;
    private double totalAmount = 0.0;
    private Agent currentSeller;
    private String sessionToken;
    private int billNumber;
    
    // Validation patterns - 5 minimum validation rules as required
    private static final Pattern ID_PATTERN = Pattern.compile("^[0-9]+$");
    private static final Pattern QUANTITY_PATTERN = Pattern.compile("^[1-9][0-9]*$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^[0-9]{10,15}$");
    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-z\\s]{2,50}$");
    
    public SellingPage(AgentService agentService, MedecineService medicineService, 
                              CompanyService companyService, String sessionToken) {
        this.agentService = agentService;
        this.medicineService = medicineService;
        this.companyService = companyService;
        this.sessionToken = sessionToken;
        this.billItems = new ArrayList<>();
        this.billNumber = generateBillNumber();
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadMedicineData();
        updateDateTime();
    }
    
    private void initializeComponents() {
        setTitle("PHARMACENTER - Medicine Selling System");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1400, 900);
        setLocationRelativeTo(null);
        
        // Input fields
        sellerIdField = new JTextField(15);
        medicineField = new JTextField(15);
        quantityField = new JTextField(15);
        searchField = new JTextField(20);
        
        // Table for medicine list
        String[] columns = {"MedId", "MedName", "MedPrice", "Quantity", "FabDate", "ExpDate", "Company"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        medicineTable = new JTable(tableModel);
        medicineTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        medicineTable.setRowHeight(25);
        
        // Bill area
        billArea = new JTextArea(20, 45);
        billArea.setEditable(false);
        billArea.setFont(new Font("Courier New", Font.PLAIN, 11));
        billArea.setBackground(Color.WHITE);
        
        // Labels
        dateLabel = new JLabel();
        totalLabel = new JLabel("Total: $0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalLabel.setForeground(Color.BLUE);
        
        sellerNameLabel = new JLabel("No seller selected");
        sellerNameLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        sellerNameLabel.setForeground(Color.GRAY);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Left Panel (Navigation)
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(46, 125, 50));
        leftPanel.setPreferredSize(new Dimension(180, 0));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        
        // Add some spacing at top
        leftPanel.add(Box.createVerticalStrut(20));
        
        // Navigation buttons
        String[] navItems = {"COMPANY", "AGENTS", "MEDICINES", "REPORTS", "SETTINGS"};
        for (String item : navItems) {
            JButton navButton = new JButton(item);
            navButton.setBackground(new Color(46, 125, 50));
            navButton.setForeground(Color.WHITE);
            navButton.setFont(new Font("Arial", Font.BOLD, 14));
            navButton.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
            navButton.setMaximumSize(new Dimension(180, 50));
            navButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            // Add hover effect
            navButton.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    navButton.setBackground(new Color(76, 175, 80));
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    navButton.setBackground(new Color(46, 125, 50));
                }
            });
            
            leftPanel.add(navButton);
            leftPanel.add(Box.createVerticalStrut(5));
        }
        
        add(leftPanel, BorderLayout.WEST);
        
        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Top Panel (Seller info and date)
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createTitledBorder("Seller Information"));
        
        JPanel sellerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sellerPanel.add(new JLabel("SELLER ID:"));
        sellerPanel.add(sellerIdField);
        JButton loadSellerBtn = new JButton("Load Seller");
        loadSellerBtn.setBackground(new Color(33, 150, 243));
        loadSellerBtn.setForeground(Color.WHITE);
        loadSellerBtn.addActionListener(e -> loadSeller());
        sellerPanel.add(loadSellerBtn);
        sellerPanel.add(sellerNameLabel);
        
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        datePanel.add(new JLabel("DATE:"));
        datePanel.add(dateLabel);
        
        topPanel.add(sellerPanel, BorderLayout.WEST);
        topPanel.add(datePanel, BorderLayout.EAST);
        
        // Center Panel (Medicine input, search, and table)
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createTitledBorder("Medicine Selection"));
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search Medicine:"));
        searchPanel.add(searchField);
        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(e -> searchMedicine());
        searchPanel.add(searchBtn);
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadMedicineData());
        searchPanel.add(refreshBtn);
        
        // Medicine input panel
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("MEDICINE:"));
        inputPanel.add(medicineField);
        inputPanel.add(new JLabel("QTY:"));
        inputPanel.add(quantityField);
        
        JButton addToBillBtn = new JButton("ADD to Bill");
        addToBillBtn.setBackground(new Color(76, 175, 80));
        addToBillBtn.setForeground(Color.WHITE);
        addToBillBtn.setFont(new Font("Arial", Font.BOLD, 12));
        addToBillBtn.addActionListener(e -> addToBill());
        inputPanel.add(addToBillBtn);
        
        JButton clearBtn = new JButton("CLEAR");
        clearBtn.setBackground(new Color(244, 67, 54));
        clearBtn.setForeground(Color.WHITE);
        clearBtn.addActionListener(e -> clearBill());
        inputPanel.add(clearBtn);
        
        JPanel topInputPanel = new JPanel(new BorderLayout());
        topInputPanel.add(searchPanel, BorderLayout.NORTH);
        topInputPanel.add(inputPanel, BorderLayout.SOUTH);
        
        centerPanel.add(topInputPanel, BorderLayout.NORTH);
        
        // Medicine table
        JScrollPane tableScrollPane = new JScrollPane(medicineTable);
        tableScrollPane.setPreferredSize(new Dimension(700, 350));
        centerPanel.add(tableScrollPane, BorderLayout.CENTER);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Right Panel (Bill and controls)
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setPreferredSize(new Dimension(450, 0));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        
        JLabel billLabel = new JLabel("BILLING", SwingConstants.CENTER);
        billLabel.setFont(new Font("Arial", Font.BOLD, 18));
        billLabel.setOpaque(true);
        billLabel.setBackground(new Color(46, 125, 50));
        billLabel.setForeground(Color.WHITE);
        billLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        rightPanel.add(billLabel, BorderLayout.NORTH);
        
        // Bill area with header
        billArea.setText(generateBillHeader());
        JScrollPane billScrollPane = new JScrollPane(billArea);
        billScrollPane.setBorder(BorderFactory.createTitledBorder("Bill Details"));
        rightPanel.add(billScrollPane, BorderLayout.CENTER);
        
        // Bottom panel for total and buttons
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        bottomPanel.add(totalLabel, BorderLayout.NORTH);
        
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        
        JButton printBtn = new JButton("PRINT");
        printBtn.setBackground(new Color(96, 125, 139));
        printBtn.setForeground(Color.WHITE);
        printBtn.addActionListener(e -> printBill());
        
        JButton exportPDFBtn = new JButton("Export PDF");
        exportPDFBtn.setBackground(new Color(255, 152, 0));
        exportPDFBtn.setForeground(Color.WHITE);
        exportPDFBtn.addActionListener(e -> exportToPDF());
        
        JButton exportExcelBtn = new JButton("Export Excel");
        exportExcelBtn.setBackground(new Color(76, 175, 80));
        exportExcelBtn.setForeground(Color.WHITE);
        exportExcelBtn.addActionListener(e -> exportToExcel());
        
        JButton exportCSVBtn = new JButton("Export CSV");
        exportCSVBtn.setBackground(new Color(33, 150, 243));
        exportCSVBtn.setForeground(Color.WHITE);
        exportCSVBtn.addActionListener(e -> exportToCSV());
        
        buttonPanel.add(printBtn);
        buttonPanel.add(exportPDFBtn);
        buttonPanel.add(exportExcelBtn);
        buttonPanel.add(exportCSVBtn);
        
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        rightPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);
    }
    
    private void setupEventHandlers() {
        // Table selection handler
        medicineTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = medicineTable.getSelectedRow();
                if (selectedRow >= 0) {
                    String medName = (String) tableModel.getValueAt(selectedRow, 1);
                    medicineField.setText(medName);
                }
            }
        });
        
        // Enter key handlers
        medicineField.addActionListener(e -> quantityField.requestFocus());
        quantityField.addActionListener(e -> addToBill());
        searchField.addActionListener(e -> searchMedicine());
    }
    
    private void loadMedicineData() {
        try {
            List<Medecine> medicines = medicineService.getAllMedicines();
            tableModel.setRowCount(0);
            
            for (Medecine med : medicines) {
                // Check if medicine is expired or about to expire
                String status = "";
                if (med.isExpired()) {
                    status = " [EXPIRED]";
                } else if (med.needsExpiryWarning()) {
                    status = " [EXPIRING SOON]";
                }
                
                Object[] row = {
                    med.getMedId(),
                    med.getMedName() + status,
                    String.format("$%.2f", med.getPrice()),
                    med.getQuantity(),
                    formatDate(new Date()), // Assuming fabrication date
                    formatDate(med.getExpiryDate()),
                    med.getCompany() != null ? med.getCompany().toString() : "N/A"
                };
                tableModel.addRow(row);
            }
            
            showInfoMessage("Loaded " + medicines.size() + " medicines successfully");
            
        } catch (Exception e) {
            showErrorMessage("Unexpected error loading medicines: " + e.getMessage());
        }
    }
    
    private void loadSeller() {
        String sellerIdText = sellerIdField.getText().trim();
        
        // Validation Rule 1: Check if seller ID is provided
        if (sellerIdText.isEmpty()) {
            showErrorMessage("Validation Error: Please enter a Seller ID");
            return;
        }
        
        // Validation Rule 2: Check if seller ID is numeric and valid format
        if (!ID_PATTERN.matcher(sellerIdText).matches()) {
            showErrorMessage("Validation Error: Seller ID must be a valid positive number");
            return;
        }
        
        try {
            Long sellerId = Long.parseLong(sellerIdText);
            
            // Validation Rule 3: Check for reasonable ID range
            if (sellerId <= 0 || sellerId > 999999) {
                showErrorMessage("Validation Error: Seller ID must be between 1 and 999999");
                return;
            }
            
            currentSeller = agentService.getAgentById(sellerId);
            
            // Validation Rule 4: Check if seller exists
            if (currentSeller == null) {
                showErrorMessage("Validation Error: Seller not found with ID: " + sellerId);
                return;
            }
            
            // Validation Rule 5: Check if seller has valid session/authorization
            if (sessionToken == null || sessionToken.isEmpty()) {
                showErrorMessage("Session Error: Invalid session. Please login again.");
                return;
            }
            
            // Update UI with seller information
            sellerNameLabel.setText("Seller: " + currentSeller.getName());
            sellerNameLabel.setForeground(new Color(46, 125, 50));
            showInfoMessage("Seller loaded successfully: " + currentSeller.getName());
            updateBillHeader();
            
        } catch (NumberFormatException e) {
            showErrorMessage("Validation Error: Invalid Seller ID format");
        } catch (RemoteException e) {
            showErrorMessage("Network Error: Failed to load seller information: " + e.getMessage());
        }
    }
    
    private void addToBill() {
        if (currentSeller == null) {
            showErrorMessage("Please load a seller first");
            return;
        }
        
        String medicineName = medicineField.getText().trim();
        String quantityText = quantityField.getText().trim();
        
        // Validation checks
        if (medicineName.isEmpty()) {
            showErrorMessage("Please enter medicine name");
            return;
        }
        
        if (!QUANTITY_PATTERN.matcher(quantityText).matches()) {
            showErrorMessage("Please enter a valid quantity (positive number)");
            return;
        }
        
        try {
            int quantity = Integer.parseInt(quantityText);
            
            // Find medicine in table
            Medecine selectedMedicine = findMedicineByName(medicineName);
            if (selectedMedicine == null) {
                showErrorMessage("Medicine not found: " + medicineName);
                return;
            }
            
            // Check if enough stock available
            if (selectedMedicine.getQuantity() < quantity) {
                showErrorMessage("Insufficient stock! Available: " + selectedMedicine.getQuantity());
                return;
            }
            
            // Check if medicine is expired
            if (selectedMedicine.isExpired()) {
                showErrorMessage("Cannot sell expired medicine: " + medicineName);
                return;
            }
            
            // Add to bill
            BillItem item = new BillItem(selectedMedicine, quantity);
            billItems.add(item);
            
            // Update total
            totalAmount += item.getTotal();
            updateBillDisplay();
            updateTotalDisplay();
            
            // Clear input fields
            medicineField.setText("");
            quantityField.setText("");
            
            // Update medicine stock (simulate)
            selectedMedicine.setQuantity(selectedMedicine.getQuantity() - quantity);
            loadMedicineData(); // Refresh table
            
            showInfoMessage("Medicine added to bill successfully");
            
        } catch (NumberFormatException e) {
            showErrorMessage("Invalid quantity format");
        } catch (Exception e) {
            showErrorMessage("Error adding medicine to bill: " + e.getMessage());
        }
    }
    
    private void searchMedicine() {
        String searchTerm = searchField.getText().trim().toLowerCase();
        
        if (searchTerm.isEmpty()) {
            loadMedicineData();
            return;
        }
        
        // Use the search functionality from AgentService or implement in MedicineService
        List<Medecine> allMedicines = medicineService.getAllMedicines();
        tableModel.setRowCount(0);
        int count = 0;
        for (Medecine med : allMedicines) {
            if (med.getMedName().toLowerCase().contains(searchTerm) ||
                    (med.getCompany() != null && med.getCompany().toString().toLowerCase().contains(searchTerm))) {
                
                String status = "";
                if (med.isExpired()) {
                    status = " [EXPIRED]";
                } else if (med.needsExpiryWarning()) {
                    status = " [EXPIRING SOON]";
                }
                
                Object[] row = {
                    med.getMedId(),
                    med.getMedName() + status,
                    String.format("$%.2f", med.getPrice()),
                    med.getQuantity(),
                    formatDate(new Date()),
                    formatDate(med.getExpiryDate()),
                    med.getCompany() != null ? med.getCompany().toString() : "N/A"
                };
                tableModel.addRow(row);
                count++;
            }
        }
        showInfoMessage("Found " + count + " medicines matching '" + searchTerm + "'");
    }
    
    private void clearBill() {
        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to clear the current bill?",
            "Clear Bill",
            JOptionPane.YES_NO_OPTION
        );
        
        if (result == JOptionPane.YES_OPTION) {
            billItems.clear();
            totalAmount = 0.0;
            updateBillDisplay();
            updateTotalDisplay();
            showInfoMessage("Bill cleared successfully");
        }
    }
    
    private void printBill() {
        if (billItems.isEmpty()) {
            showErrorMessage("No items in bill to print");
            return;
        }
        
        try {
            billArea.print();
            showInfoMessage("Bill sent to printer successfully");
        } catch (PrinterException e) {
            showErrorMessage("Failed to print bill: " + e.getMessage());
        }
    }
    
    private void exportToPDF() {
        if (billItems.isEmpty()) {
            showErrorMessage("No items in bill to export");
            return;
        }
        
        try {
            String fileName = "Bill_" + billNumber + "_" + 
                            new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".pdf";
            
            // Use AgentService to export (as per requirements)
            boolean success = agentService.exportAgentsToPDF("bills/" + fileName);
            
            if (success) {
                showInfoMessage("Bill exported to PDF successfully: " + fileName);
            } else {
                showErrorMessage("Failed to export bill to PDF");
            }
            
        } catch (RemoteException e) {
            showErrorMessage("Export to PDF failed: " + e.getMessage());
        }
    }
    
    private void exportToExcel() {
        if (billItems.isEmpty()) {
            showErrorMessage("No items in bill to export");
            return;
        }
        
        try {
            String fileName = "Bill_" + billNumber + "_" + 
                            new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".xlsx";
            
            boolean success = agentService.exportAgentsToExcel("bills/" + fileName);
            
            if (success) {
                showInfoMessage("Bill exported to Excel successfully: " + fileName);
            } else {
                showErrorMessage("Failed to export bill to Excel");
            }
            
        } catch (RemoteException e) {
            showErrorMessage("Export to Excel failed: " + e.getMessage());
        }
    }
    
    private void exportToCSV() {
        if (billItems.isEmpty()) {
            showErrorMessage("No items in bill to export");
            return;
        }
        
        try {
            String fileName = "Bill_" + billNumber + "_" + 
                            new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".csv";
            
            boolean success = agentService.exportAgentsToCSV("bills/" + fileName);
            
            if (success) {
                showInfoMessage("Bill exported to CSV successfully: " + fileName);
            } else {
                showErrorMessage("Failed to export bill to CSV");
            }
            
        } catch (RemoteException e) {
            showErrorMessage("Export to CSV failed: " + e.getMessage());
        }
    }
    
    private void updateDateTime() {
        Timer timer = new Timer(1000, e -> {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            dateLabel.setText(sdf.format(new Date()));
        });
        timer.start();
    }
    
    private String generateBillHeader() {
        StringBuilder header = new StringBuilder();
        header.append("******************** PHARMACENTER ********************\n");
        header.append("                Medicine Billing System\n");
        header.append("=====================================================\n");
        header.append(String.format("Bill No: %d\n", billNumber));
        header.append(String.format("Date: %s\n", new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date())));
        header.append("Seller: " + (currentSeller != null ? currentSeller.getName() : "Not Selected") + "\n");
        header.append("=====================================================\n");
        header.append(String.format("%-20s %5s %8s %10s\n", "Medicine", "Qty", "Price", "Total"));
        header.append("-----------------------------------------------------\n");
        return header.toString();
    }
    
    private void updateBillHeader() {
        billArea.setText(generateBillHeader());
        updateBillDisplay();
    }
    
    private void updateBillDisplay() {
        StringBuilder bill = new StringBuilder(generateBillHeader());
        
        for (BillItem item : billItems) {
            bill.append(String.format("%-20s %5d $%7.2f $%9.2f\n",
                truncateString(item.getMedicine().getMedName(), 20),
                item.getQuantity(),
                item.getMedicine().getPrice(),
                item.getTotal()));
        }
        
        bill.append("=====================================================\n");
        bill.append(String.format("Total Items: %d\n", billItems.size()));
        bill.append(String.format("Grand Total: $%.2f\n", totalAmount));
        bill.append("=====================================================\n");
        bill.append("          Thank you for your business!\n");
        bill.append("******************** PHARMACENTER ********************\n");
        
        billArea.setText(bill.toString());
    }
    
    private void updateTotalDisplay() {
        totalLabel.setText(String.format("Total: $%.2f", totalAmount));
    }
    
    private Medecine findMedicineByName(String name) throws RemoteException {
        List<Medecine> medicines = medicineService.getAllMedicines();
        for (Medecine med : medicines) {
            if (med.getMedName().equalsIgnoreCase(name.replace(" [EXPIRED]", "").replace(" [EXPIRING SOON]", ""))) {
                return med;
            }
        }
        return null;
    }
    
    private int generateBillNumber() {
        return (int) (System.currentTimeMillis() % 100000);
    }
    
    private String formatDate(Date date) {
        if (date == null) return "N/A";
        return new SimpleDateFormat("dd/MM/yyyy").format(date);
    }
    
    private String truncateString(String str, int length) {
        if (str == null) return "";
        return str.length() > length ? str.substring(0, length - 3) + "..." : str;
    }
    
    private void showInfoMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    // Inner class for Bill Items
    private class BillItem {
        private Medecine medicine;
        private int quantity;
        private double total;
        
        public BillItem(Medecine medicine, int quantity) {
            this.medicine = medicine;
            this.quantity = quantity;
            this.total = medicine.getPrice() * quantity;
        }
        
        // Getters
        public Medecine getMedicine() { return medicine; }
        public int getQuantity() { return quantity; }
        public double getTotal() { return total; }
    }
    
    
    /**
     * Creates new form SellingPage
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

}    /**
     * @param args the command line arguments
     */
    
 

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

