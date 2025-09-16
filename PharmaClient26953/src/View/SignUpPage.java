










// SignUpPage.java - JFrame Form for Hospital Management System Client
package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.regex.Pattern;
import model.AgentModel;
import model.PatientModel;
import service.AgentService;
import service.PatientService;

public class SignUpPage extends JFrame {
    
    // Components
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtIdentityCard;
    private JTextField txtEmail;
    private JTextField txtPhone;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;
    private JComboBox<String> cmbGender;
    private JComboBox<String> cmbUserType;
    private JTextArea txtAddress;
    private JTextField txtEmergencyContact;
    private JTextField txtAge;
    private JButton btnCreateAccount;
    private JButton btnClear;
    private JButton btnBackToLogin;
    private JCheckBox chkShowPassword;
    private JLabel lblPasswordStrength;
    private JProgressBar passwordStrengthBar;
    
    // RMI Services
    private AgentService agentService;
    private PatientService patientService;
    
    // Validation patterns
    private final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );
    private final Pattern PHONE_PATTERN = Pattern.compile("^[0-9]{10,15}$");
    private final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-z\\s]{2,50}$");
    
    public SignUpPage() {
        initializeRMIServices();
        initComponents();
        setupEventListeners();
        setLocationRelativeTo(null);
    }
    
    private void initializeRMIServices() {
        try {
            System.out.println("Attempting to connect to RMI server...");
            Registry registry = LocateRegistry.getRegistry("127.0.0.1", 6000);
            
            // Test connection first
            String[] boundNames = registry.list();
            System.out.println("Available services: " + java.util.Arrays.toString(boundNames));
            
            agentService = (AgentService) registry.lookup("agent");
            patientService = (PatientService) registry.lookup("patient");
            
            System.out.println("Successfully connected to RMI server!");
            
        } catch (java.rmi.ConnectException ce) {
            System.err.println("Cannot connect to RMI server. Make sure server is running on port 6000");
            showServerConnectionDialog();
        } catch (Exception e) {
            System.err.println("RMI Connection Error: " + e.getMessage());
            showServerConnectionDialog();
            e.printStackTrace();
        }
    }
    
    private void showServerConnectionDialog() {
        String message = "Cannot connect to Hospital Management Server.\n\n" +
                        "Please ensure:\n" +
                        "1. Server application is running\n" +
                        "2. Server is listening on port 6000\n" +
                        "3. No firewall is blocking the connection\n\n" +
                        "You can still use the form, but data won't be saved until server is available.";
        
        JOptionPane.showMessageDialog(this, message, "Server Connection Issue", JOptionPane.WARNING_MESSAGE);
    }
    
    private void initComponents() {
        setTitle("Hospital Management System - Sign Up");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 700);
        setResizable(false);
        
        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Create gradient background
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(135, 206, 250), // Light blue
                    0, getHeight(), new Color(255, 255, 255) // White
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout());
        
        // Header panel
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = createFormPanel();
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        
        // Hospital icon/logo area
        JLabel lblLogo = new JLabel("🏥", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblTitle = new JLabel("Sign up", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(new Color(51, 51, 51));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblSubtitle = new JLabel("We need a few information so you can access your appointments", SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitle.setForeground(new Color(102, 102, 102));
        lblSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        headerPanel.add(lblLogo);
        headerPanel.add(Box.createVerticalStrut(10));
        headerPanel.add(lblTitle);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(lblSubtitle);
        
        return headerPanel;
    }
    
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // User Type Selection
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        formPanel.add(new JLabel("User Type:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        cmbUserType = new JComboBox<>(new String[]{"Patient", "Agent"});
        cmbUserType.setPreferredSize(new Dimension(200, 35));
        formPanel.add(cmbUserType, gbc);
        
        // First Name and Last Name
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        formPanel.add(new JLabel("First Name:"), gbc);
        gbc.gridx = 1;
        txtFirstName = createStyledTextField("Jane");
        formPanel.add(txtFirstName, gbc);
        
        gbc.gridx = 2;
        formPanel.add(new JLabel("Last Name:"), gbc);
        gbc.gridx = 3;
        txtLastName = createStyledTextField("Cooper");
        formPanel.add(txtLastName, gbc);
        
        // Identity Card
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        formPanel.add(new JLabel("Identity Card:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtIdentityCard = createStyledTextField("000000000");
        formPanel.add(txtIdentityCard, gbc);
        
        // Age and Gender
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        formPanel.add(new JLabel("Age:"), gbc);
        gbc.gridx = 1;
        txtAge = createStyledTextField("25");
        formPanel.add(txtAge, gbc);
        
        gbc.gridx = 2;
        formPanel.add(new JLabel("Gender:"), gbc);
        gbc.gridx = 3;
        cmbGender = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        cmbGender.setPreferredSize(new Dimension(150, 35));
        formPanel.add(cmbGender, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 1;
        formPanel.add(new JLabel("E-mail:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtEmail = createStyledTextField("user@domain.com");
        formPanel.add(txtEmail, gbc);
        
        // Phone
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 1;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtPhone = createStyledTextField("1234567890");
        formPanel.add(txtPhone, gbc);
        
        // Address (for patients)
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 1;
        formPanel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtAddress = new JTextArea(3, 20);
        txtAddress.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        txtAddress.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        JScrollPane scrollAddress = new JScrollPane(txtAddress);
        scrollAddress.setPreferredSize(new Dimension(300, 80));
        formPanel.add(scrollAddress, gbc);
        
        // Emergency Contact (for patients)
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 1;
        formPanel.add(new JLabel("Emergency Contact:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtEmergencyContact = createStyledTextField("Emergency contact number");
        formPanel.add(txtEmergencyContact, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 8; gbc.gridwidth = 1;
        formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtPassword = createStyledPasswordField();
        formPanel.add(txtPassword, gbc);
        
        // Confirm Password
        gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 1;
        formPanel.add(new JLabel("Confirm Password:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtConfirmPassword = createStyledPasswordField();
        formPanel.add(txtConfirmPassword, gbc);
        
        // Show Password Checkbox
        gbc.gridx = 1; gbc.gridy = 10; gbc.gridwidth = 2;
        chkShowPassword = new JCheckBox("Show Password");
        chkShowPassword.setOpaque(false);
        formPanel.add(chkShowPassword, gbc);
        
        // Password Strength Indicator
        gbc.gridx = 0; gbc.gridy = 11; gbc.gridwidth = 1;
        formPanel.add(new JLabel("Password Strength:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        passwordStrengthBar = new JProgressBar(0, 100);
        passwordStrengthBar.setStringPainted(true);
        passwordStrengthBar.setString("Weak");
        passwordStrengthBar.setForeground(Color.RED);
        formPanel.add(passwordStrengthBar, gbc);
        
        gbc.gridx = 3; gbc.gridwidth = 1;
        lblPasswordStrength = new JLabel("Password strength: Weak");
        lblPasswordStrength.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblPasswordStrength.setForeground(Color.RED);
        formPanel.add(lblPasswordStrength, gbc);
        
        return formPanel;
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        buttonPanel.setOpaque(false);
        
        btnCreateAccount = createStyledButton("Create an new account", new Color(102, 102, 255), Color.WHITE);
        btnCreateAccount.setPreferredSize(new Dimension(200, 40));
        
        btnClear = createStyledButton("Clear", new Color(220, 220, 220), Color.BLACK);
        btnClear.setPreferredSize(new Dimension(100, 40));
        
        btnBackToLogin = createStyledButton("Back to Login", new Color(255, 165, 0), Color.WHITE);
        btnBackToLogin.setPreferredSize(new Dimension(120, 40));
        
        buttonPanel.add(btnClear);
        buttonPanel.add(btnCreateAccount);
        buttonPanel.add(btnBackToLogin);
        
        return buttonPanel;
    }
    
    private JTextField createStyledTextField(String placeholder) {
        JTextField textField = new JTextField(placeholder);
        textField.setPreferredSize(new Dimension(200, 35));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        textField.setForeground(Color.GRAY);
        
        // Add placeholder functionality
        textField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (textField.getText().equals(placeholder)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (textField.getText().isEmpty()) {
                    textField.setForeground(Color.GRAY);
                    textField.setText(placeholder);
                }
            }
        });
        
        return textField;
    }
    
    private JPasswordField createStyledPasswordField() {
        JPasswordField passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(200, 35));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return passwordField;
    }
    
    private JButton createStyledButton(String text, Color bgColor, Color textColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(textColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private void setupEventListeners() {
        // User type change listener
        cmbUserType.addActionListener(e -> toggleFieldsBasedOnUserType());
        
        // Password visibility toggle
        chkShowPassword.addActionListener(e -> {
            if (chkShowPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
                txtConfirmPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar('•');
                txtConfirmPassword.setEchoChar('•');
            }
        });
        
        // Password strength checker
        txtPassword.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                updatePasswordStrength();
            }
        });
        
        // Button listeners
        btnCreateAccount.addActionListener(e -> createAccount());
        btnClear.addActionListener(e -> clearForm());
        btnBackToLogin.addActionListener(e -> backToLogin());
        
        // Input validations
        setupInputValidations();
    }
    
    private void toggleFieldsBasedOnUserType() {
        boolean isPatient = cmbUserType.getSelectedItem().equals("Patient");
        
        txtAddress.setEnabled(isPatient);
        txtEmergencyContact.setEnabled(isPatient);
        
        if (!isPatient) {
            txtAddress.setText("");
            txtEmergencyContact.setText("");
        }
    }
    
    private void setupInputValidations() {
        // Age validation - only numbers
        txtAge.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                }
            }
        });
        
        // Phone validation - only numbers
        txtPhone.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                }
            }
        });
        
        // Identity card validation - only numbers
        txtIdentityCard.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                }
            }
        });
    }
    
    private void updatePasswordStrength() {
        String password = new String(txtPassword.getPassword());
        int strength = calculatePasswordStrength(password);
        
        passwordStrengthBar.setValue(strength);
        
        if (strength < 30) {
            passwordStrengthBar.setForeground(Color.RED);
            passwordStrengthBar.setString("Weak");
            lblPasswordStrength.setText("Password strength: Weak");
            lblPasswordStrength.setForeground(Color.RED);
        } else if (strength < 70) {
            passwordStrengthBar.setForeground(Color.ORANGE);
            passwordStrengthBar.setString("Medium");
            lblPasswordStrength.setText("Password strength: Medium");
            lblPasswordStrength.setForeground(Color.ORANGE);
        } else {
            passwordStrengthBar.setForeground(Color.GREEN);
            passwordStrengthBar.setString("Strong");
            lblPasswordStrength.setText("Password strength: Strong");
            lblPasswordStrength.setForeground(Color.GREEN);
        }
    }
    
    private int calculatePasswordStrength(String password) {
        int strength = 0;
        
        if (password.length() >= 8) strength += 25;
        if (password.matches(".*[a-z].*")) strength += 15;
        if (password.matches(".*[A-Z].*")) strength += 15;
        if (password.matches(".*[0-9].*")) strength += 15;
        if (password.matches(".*[!@#$%^&*()].*")) strength += 30;
        
        return Math.min(strength, 100);
    }
    
    private boolean validateForm() {
        StringBuilder errors = new StringBuilder();
        
        // Basic field validations
        if (isFieldEmpty(txtFirstName, "Jane")) {
            errors.append("• First name is required\n");
        } else if (!NAME_PATTERN.matcher(getFieldText(txtFirstName, "Jane")).matches()) {
            errors.append("• First name should contain only letters and spaces (2-50 characters)\n");
        }
        
        if (isFieldEmpty(txtLastName, "Cooper")) {
            errors.append("• Last name is required\n");
        } else if (!NAME_PATTERN.matcher(getFieldText(txtLastName, "Cooper")).matches()) {
            errors.append("• Last name should contain only letters and spaces (2-50 characters)\n");
        }
        
        if (isFieldEmpty(txtIdentityCard, "000000000")) {
            errors.append("• Identity card is required\n");
        } else if (getFieldText(txtIdentityCard, "000000000").length() < 9) {
            errors.append("• Identity card should be at least 9 digits\n");
        }
        
        String ageText = getFieldText(txtAge, "25");
        if (ageText.isEmpty()) {
            errors.append("• Age is required\n");
        } else {
            try {
                int age = Integer.parseInt(ageText);
                if (age < 1 || age > 120) {
                    errors.append("• Age should be between 1 and 120\n");
                }
            } catch (NumberFormatException e) {
                errors.append("• Age should be a valid number\n");
            }
        }
        
        String email = getFieldText(txtEmail, "user@domain.com");
        if (email.isEmpty()) {
            errors.append("• Email is required\n");
        } else if (!EMAIL_PATTERN.matcher(email).matches()) {
            errors.append("• Please enter a valid email address\n");
        }
        
        String phone = getFieldText(txtPhone, "1234567890");
        if (phone.isEmpty()) {
            errors.append("• Phone number is required\n");
        } else if (!PHONE_PATTERN.matcher(phone).matches()) {
            errors.append("• Phone number should be 10-15 digits\n");
        }
        
        // Password validations
        String password = new String(txtPassword.getPassword());
        String confirmPassword = new String(txtConfirmPassword.getPassword());
        
        if (password.isEmpty()) {
            errors.append("• Password is required\n");
        } else if (password.length() < 6) {
            errors.append("• Password should be at least 6 characters long\n");
        }
        
        if (!password.equals(confirmPassword)) {
            errors.append("• Passwords do not match\n");
        }
        
        // Patient-specific validations
        if (cmbUserType.getSelectedItem().equals("Patient")) {
            if (txtAddress.getText().trim().isEmpty()) {
                errors.append("• Address is required for patients\n");
            }
            
            String emergencyContact = getFieldText(txtEmergencyContact, "Emergency contact number");
            if (emergencyContact.isEmpty()) {
                errors.append("• Emergency contact is required for patients\n");
            } else if (!PHONE_PATTERN.matcher(emergencyContact).matches()) {
                errors.append("• Emergency contact should be a valid phone number\n");
            }
        }
        
        if (errors.length() > 0) {
            JOptionPane.showMessageDialog(this, 
                "Please fix the following errors:\n\n" + errors.toString(), 
                "Validation Errors", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    private boolean isFieldEmpty(JTextField field, String placeholder) {
        String text = field.getText().trim();
        return text.isEmpty() || text.equals(placeholder);
    }
    
    private String getFieldText(JTextField field, String placeholder) {
        String text = field.getText().trim();
        return text.equals(placeholder) ? "" : text;
    }
    
    private void createAccount() {
        if (!validateForm()) {
            return;
        }
        
        // Check if services are available
        if (agentService == null || patientService == null) {
            int choice = JOptionPane.showConfirmDialog(this,
                "Server connection is not available.\n" +
                "Would you like to retry connecting to the server?",
                "No Server Connection",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (choice == JOptionPane.YES_OPTION) {
                initializeRMIServices();
                if (agentService == null || patientService == null) {
                    JOptionPane.showMessageDialog(this,
                        "Still cannot connect to server.\n" +
                        "Please make sure the server is running and try again later.",
                        "Connection Failed",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } else {
                return;
            }
        }
        
        // Show loading message
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        btnCreateAccount.setEnabled(false);
        btnCreateAccount.setText("Creating Account...");
        
        // Create account in background thread to prevent UI freezing
        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                String userType = (String) cmbUserType.getSelectedItem();
                
                if (userType.equals("Patient")) {
                    return createPatientAccount();
                } else {
                    return createAgentAccount();
                }
            }
            
            @Override
            protected void done() {
                setCursor(Cursor.getDefaultCursor());
                btnCreateAccount.setEnabled(true);
                btnCreateAccount.setText("Create an new account");
                
                try {
                    boolean success = get();
                    
                    if (success) {
                        JOptionPane.showMessageDialog(SignUpPage.this,
                            "✓ Account created successfully!\n" +
                            "You can now login with your credentials.",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                        clearForm();
                    } else {
                        JOptionPane.showMessageDialog(SignUpPage.this,
                            "Failed to create account.\n" +
                            "Please check your information and try again.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(SignUpPage.this,
                        "Error creating account: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            }
        };
        
        worker.execute();
    }
    
    private boolean createPatientAccount() throws Exception {
        PatientModel patient = new PatientModel();
        
        patient.setPatientName(getFieldText(txtFirstName, "Jane") + " " + getFieldText(txtLastName, "Cooper"));
        patient.setPatientAge(Integer.parseInt(getFieldText(txtAge, "25")));
        patient.setPatientPhone(getFieldText(txtPhone, "1234567890"));
        patient.setPatientGender((String) cmbGender.getSelectedItem());
        patient.setPatientAddress(txtAddress.getText().trim());
        patient.setEmergencyContact(getFieldText(txtEmergencyContact, "Emergency contact number"));
        
        return patientService.savePatient(patient);
    }
    
    private boolean createAgentAccount() throws Exception {
        AgentModel agent = new AgentModel();
        
        agent.setAname(getFieldText(txtFirstName, "Jane") + " " + getFieldText(txtLastName, "Cooper"));
        agent.setAage(Integer.parseInt(getFieldText(txtAge, "25")));
        agent.setAphone(getFieldText(txtPhone, "1234567890"));
        agent.setApassword(new String(txtPassword.getPassword()));
        agent.setAgender((String) cmbGender.getSelectedItem());
        
        return agentService.saveAgent(agent);
    }
    
    private void clearForm() {
        // Reset text fields to placeholders
        txtFirstName.setText("Jane");
        txtFirstName.setForeground(Color.GRAY);
        txtLastName.setText("Cooper");
        txtLastName.setForeground(Color.GRAY);
        txtIdentityCard.setText("000000000");
        txtIdentityCard.setForeground(Color.GRAY);
        txtAge.setText("25");
        txtAge.setForeground(Color.GRAY);
        txtEmail.setText("user@domain.com");
        txtEmail.setForeground(Color.GRAY);
        txtPhone.setText("1234567890");
        txtPhone.setForeground(Color.GRAY);
        txtEmergencyContact.setText("Emergency contact number");
        txtEmergencyContact.setForeground(Color.GRAY);
        
        // Reset other fields
        txtAddress.setText("");
        txtPassword.setText("");
        txtConfirmPassword.setText("");
        cmbGender.setSelectedIndex(0);
        cmbUserType.setSelectedIndex(0);
        chkShowPassword.setSelected(false);
        
        // Reset password field visibility
        txtPassword.setEchoChar('•');
        txtConfirmPassword.setEchoChar('•');
        
        // Reset password strength indicator
        passwordStrengthBar.setValue(0);
        passwordStrengthBar.setString("Weak");
        passwordStrengthBar.setForeground(Color.RED);
        lblPasswordStrength.setText("Password strength: Weak");
        lblPasswordStrength.setForeground(Color.RED);
        
        // Enable/disable fields based on user type
        toggleFieldsBasedOnUserType();
    }
    
    private void backToLogin() {
        int choice = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to go back to login?\nAny unsaved changes will be lost.", 
            "Confirm", 
            JOptionPane.YES_NO_OPTION);
        
        if (choice == JOptionPane.YES_OPTION) {
            this.dispose();
            // Open login form - you'll need to create this
            // new LoginPage().setVisible(true);
        }
    }
    
    // Additional utility methods for enhanced functionality
    
    /**
     * Validates if email already exists in the system
     */
    private boolean isEmailUnique(String email) {
        try {
            // Check in both patient and agent services
            // This would require additional methods in your services
            // For now, we'll assume email is unique
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Generates random patient/agent ID
     */
    private String generateUniqueId() {
        return String.valueOf(System.currentTimeMillis() % 100000);
    }
    
    /**
     * Shows loading dialog during account creation
     */
    private void showLoadingDialog() {
        JDialog loadingDialog = new JDialog(this, "Creating Account", true);
        JLabel loadingLabel = new JLabel("Creating your account, please wait...", SwingConstants.CENTER);
        loadingLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loadingDialog.add(loadingLabel);
        loadingDialog.setSize(300, 100);
        loadingDialog.setLocationRelativeTo(this);
        
        // Show loading in separate thread
        SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                Thread.sleep(1000); // Simulate processing time
                return null;
            }
            
            @Override
            protected void done() {
                loadingDialog.dispose();
            }
        };
        
        worker.execute();
        loadingDialog.setVisible(true);
    }
    
    /**
     * Enhanced email validation with domain checking
     */
    private boolean isValidEmailDomain(String email) {
        String[] validDomains = {"gmail.com", "yahoo.com", "outlook.com", "hotmail.com", "company.com"};
        String domain = email.substring(email.indexOf("@") + 1).toLowerCase();
        
        for (String validDomain : validDomains) {
            if (domain.equals(validDomain)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Auto-format phone number as user types
     */
    private void formatPhoneNumber(JTextField phoneField) {
        String text = phoneField.getText().replaceAll("[^0-9]", "");
        if (text.length() >= 3 && text.length() <= 6) {
            text = text.substring(0, 3) + "-" + text.substring(3);
        } else if (text.length() > 6) {
            text = text.substring(0, 3) + "-" + text.substring(3, 6) + "-" + text.substring(6);
        }
        phoneField.setText(text);
    }
    
    /**
     * Validates identity card format (could be ID number, passport, etc.)
     */
    private boolean isValidIdentityCard(String idCard) {
        // Basic validation - you can enhance this based on your country's ID format
        return idCard.length() >= 9 && idCard.length() <= 16 && idCard.matches("[0-9]+");
    }
    
    /**
     * Shows terms and conditions dialog
     */
    private boolean showTermsAndConditions() {
        String terms = "HOSPITAL MANAGEMENT SYSTEM - TERMS AND CONDITIONS\n\n" +
                      "1. Patient data will be kept confidential\n" +
                      "2. Emergency contact information is required for patients\n" +
                      "3. Account information must be accurate and up-to-date\n" +
                      "4. Users are responsible for keeping login credentials secure\n" +
                      "5. Hospital reserves the right to verify provided information\n\n" +
                      "Do you agree to these terms and conditions?";
        
        int choice = JOptionPane.showConfirmDialog(this, terms, 
                    "Terms and Conditions", JOptionPane.YES_NO_OPTION);
        
        return choice == JOptionPane.YES_OPTION;
    }
    
    // Main method for testing - Fixed for NetBeans 8.2
    public static void main(String[] args) {
        try {
            // Use cross-platform look and feel for better compatibility
//            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeel());
        } catch (Exception e) {
            // If that fails, use the default
            try {
                for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                    if ("Nimbus".equals(info.getName())) {
                        UIManager.setLookAndFeel(info.getClassName());
                        break;
                    }
                }
            } catch (Exception ex) {
                // Use default look and feel
                System.out.println("Using default look and feel");
            }
        }
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SignUpPage().setVisible(true);
            }
        });
    }
}















   
/*
   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGap(0, 1085, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 744, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
*/
       
 
     
        // Create and show the login form on the Event Dispatch Thread
        
       



    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

