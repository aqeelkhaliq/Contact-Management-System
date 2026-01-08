package P1;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent; 
import java.util.Collection;
import java.util.List;

public class MainApplication extends JFrame {
    
    private final ContactManager manager;
    private final CardLayout cardLayout;
    private final JPanel mainContainer;
    // Original Dark Color Scheme
    private final Color DARK_BG = new Color(25, 25, 35);
    private final Color ACCENT_BLUE = new Color(70, 130, 180);    // Steel Blue
    private final Color ACCENT_GREEN = new Color(46, 204, 113);   // Emerald
    private final Color ACCENT_ORANGE = new Color(230, 126, 34);  // Carrot
    private final Color ACCENT_PURPLE = new Color(155, 89, 182);  // Amethyst
    private final Color ACCENT_RED = new Color(231, 76, 60);      // Alizarin
    private final Color TEXT_COLOR = new Color(240, 240, 245);
    private final Color CARD_BG = new Color(45, 45, 55);
    
    // Components
    private JTable contactTable;
    private DefaultTableModel tableModel;
    private JTextField nameField, phoneField, emailField, addressField;
    private JTextArea historyArea;
    private JTextField searchField;
    private JLabel tableTitleLabel;

    public MainApplication(ContactManager manager) {
        this.manager = manager;
        initialize50Contacts(); // Initialize with 50 contacts
        
        setTitle("Contact Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);
        mainContainer.setBackground(DARK_BG);
        
        // Add panels
        mainContainer.add(createWelcomePanel(), "WELCOME");
        mainContainer.add(createCategoriesPanel(), "CATEGORIES");
        mainContainer.add(createContactPanel(), "CONTACTS");
        mainContainer.add(createRelationshipsPanel(), "RELATIONSHIPS");
        mainContainer.add(createHistoryPanel(), "HISTORY");
        
        add(mainContainer);
        cardLayout.show(mainContainer, "WELCOME");
        setVisible(true);
    }
    
    private void initialize50Contacts() {
        // Create 50 contacts - newest will appear at top
        String[] cities = {"Lahore", "Karachi", "Islamabad", "Rawalpindi", "Faisalabad", "Multan", "Peshawar", "Quetta", "Gujranwala", "Sialkot"};
        String[] firstNames = {"Ali", "Sara", "Ahmed", "Fatima", "Zain", "Ayesha", "Bilal", "Maria", "Usman", "Hina", 
                               "Kamran", "Sadia", "Nasir", "Farah", "Tariq", "Saima", "Waqar", "Nadia", "Javed", "Rabia"};
        String[] lastNames = {"Khan", "Ahmed", "Raza", "Malik", "Shah", "Raja", "Saeed", "Farooq", "Ali", "Riaz", 
                              "Tanveer", "Qureshi", "Mahmood", "Sheikh", "Afridi", "Javed", "Baig", "Rana", "Akram", "Younis"};
        
        // Add 50 contacts - they will appear in REVERSE order (newest first)
        for (int i = 1; i <= 50; i++) {
            String firstName = firstNames[(i-1) % firstNames.length];
            String lastName = lastNames[(i-1) % lastNames.length];
            String name = firstName + " " + lastName;
            
            // Generate unique phone number: 03 + 8 random digits
            String phone = String.format("03%08d", 100000000 + i);
            
            String email = firstName.toLowerCase() + i + "@example.com";
            String city = cities[i % cities.length];
            
            manager.addNewContact(new Contact(name, phone, email, city));
        }
        
        // Add some relationships
        manager.addRelationship("0310000001", "0310000002", "Family");
        manager.addRelationship("0310000004", "0310000005", "Colleague");
        manager.addRelationship("0310000003", "0310000006", "Friend");
    }
    
    // ================== WELCOME PAGE ==================
    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(DARK_BG);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(DARK_BG);
        contentPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(DARK_BG);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel title = new JLabel("CONTACT MANAGEMENT SYSTEM");
        title.setFont(new Font("Segoe UI", Font.BOLD, 48));
        title.setForeground(ACCENT_BLUE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitle = new JLabel("Professional Contact Management Solution");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        subtitle.setForeground(new Color(200, 200, 220));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        titlePanel.add(Box.createVerticalStrut(50));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(15));
        titlePanel.add(subtitle);
        titlePanel.add(Box.createVerticalStrut(50));
        
        JPanel featuresPanel = new JPanel();
        featuresPanel.setLayout(new BoxLayout(featuresPanel, BoxLayout.Y_AXIS));
        featuresPanel.setBackground(CARD_BG);
        featuresPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE, 2),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        featuresPanel.setMaximumSize(new Dimension(800, 400));
        featuresPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel featuresTitle = new JLabel("🚀 System Features");
        featuresTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        featuresTitle.setForeground(ACCENT_GREEN);
        featuresTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        String[] features = {
            "• Stack-based Contact Display ",
            "• 50+ Sample Contacts Preloaded",
            "• Graph-based Relationship Mapping",
            "• Complete Action History Tracking",
            "• Real-time Notification System",
            "• Smart Search & Filter Capabilities"
        };
        
        featuresPanel.add(featuresTitle);
        featuresPanel.add(Box.createVerticalStrut(25));
        
        for (String feature : features) {
            JLabel featureLabel = new JLabel(feature);
            featureLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            featureLabel.setForeground(TEXT_COLOR);
            featureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            featureLabel.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
            featuresPanel.add(featureLabel);
        }
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(DARK_BG);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton startBtn = new JButton("START APPLICATION");
        startBtn.setFont(new Font("Segoe UI", Font.BOLD, 24));
        startBtn.setBackground(ACCENT_BLUE);
        startBtn.setForeground(Color.WHITE);
        startBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE.darker(), 2),
            BorderFactory.createEmptyBorder(15, 40, 15, 40)
        ));
        startBtn.setFocusPainted(false);
        startBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        startBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                startBtn.setBackground(ACCENT_BLUE.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                startBtn.setBackground(ACCENT_BLUE);
            }
        });
        
        startBtn.addActionListener(e -> cardLayout.show(MainApplication.this.mainContainer, "CATEGORIES"));
        buttonPanel.add(startBtn);
        
        contentPanel.add(titlePanel);
        contentPanel.add(Box.createVerticalStrut(40));
        contentPanel.add(featuresPanel);
        contentPanel.add(Box.createVerticalStrut(40));
        contentPanel.add(buttonPanel);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        panel.add(contentPanel, gbc);
        
        return panel;
    }
    
    // ================== CATEGORIES PAGE ==================
    private JPanel createCategoriesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(DARK_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel header = new JLabel(" SYSTEM CATEGORIES");
        header.setFont(new Font("Segoe UI", Font.BOLD, 32));
        header.setForeground(TEXT_COLOR);
        header.setHorizontalAlignment(SwingConstants.CENTER);
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 40, 0));
        
        JPanel categoriesGrid = new JPanel(new GridLayout(2, 3, 20, 20));
        categoriesGrid.setBackground(DARK_BG);
        categoriesGrid.setMaximumSize(new Dimension(1000, 500));
        
        JButton btn1 = createCategoryButton("📇", "CONTACT MANAGEMENT", 
                                           "Add, Edit, Delete & View Contacts (Stack LIFO)", 
                                           ACCENT_GREEN);
        btn1.addActionListener(e -> {
            refreshContactTable();
            cardLayout.show(MainApplication.this.mainContainer, "CONTACTS");
        });
        
        JButton btn2 = createCategoryButton("🌐", "RELATIONSHIPS", 
                                           "Graph-based Contact Networking", 
                                           ACCENT_BLUE);
        btn2.addActionListener(e -> cardLayout.show(MainApplication.this.mainContainer, "RELATIONSHIPS"));
        
        JButton btn3 = createCategoryButton("📜", "ACTION HISTORY", 
                                           "Stack-based Undo System", 
                                           ACCENT_ORANGE);
        btn3.addActionListener(e -> {
            refreshHistory();
            cardLayout.show(MainApplication.this.mainContainer, "HISTORY");
        });
        
        JButton btn4 = createCategoryButton("🔔", "NOTIFICATIONS", 
                                           "Queue-based Message System", 
                                           ACCENT_PURPLE);
        btn4.addActionListener(e -> showNotificationsDialog());
        
        JButton btn5 = createCategoryButton("⚙️", "SYSTEM INFO", 
                                           "DSA Concepts & Statistics", 
                                           ACCENT_RED);
        btn5.addActionListener(e -> showSystemInfo());
        
        JButton btn6 = createCategoryButton("🏠", "BACK TO HOME", 
                                           "Return to Welcome Screen", 
                                           new Color(100, 100, 120));
        btn6.addActionListener(e -> cardLayout.show(MainApplication.this.mainContainer, "WELCOME"));
        
        categoriesGrid.add(btn1);
        categoriesGrid.add(btn2);
        categoriesGrid.add(btn3);
        categoriesGrid.add(btn4);
        categoriesGrid.add(btn5);
        categoriesGrid.add(btn6);
        
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(DARK_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(20, 0, 20, 0);
        centerPanel.add(categoriesGrid, gbc);
        
        panel.add(header, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JButton createCategoryButton(String icon, String title, String desc, Color color) {
        JButton button = new JButton();
        button.setLayout(new BorderLayout(10, 10));
        button.setBackground(CARD_BG);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        button.setPreferredSize(new Dimension(280, 150));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        iconLabel.setForeground(color);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(TEXT_COLOR);
        
        topPanel.add(iconLabel, BorderLayout.WEST);
        topPanel.add(titleLabel, BorderLayout.CENTER);
        
        JTextArea descArea = new JTextArea(desc);
        descArea.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descArea.setForeground(new Color(180, 180, 200));
        descArea.setBackground(CARD_BG);
        descArea.setEditable(false);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        
        button.add(topPanel, BorderLayout.NORTH);
        button.add(descArea, BorderLayout.CENTER);
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(55, 55, 65));
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(CARD_BG);
                button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
        
        return button;
    }
    
    // ================== CONTACT MANAGEMENT PAGE ==================
    private JPanel createContactPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(DARK_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Header
        JPanel header = createHeaderPanel("📋 Contact Management System ", "← Back to Categories");
        
        // Main Content - Split into left and right
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(400);
        splitPane.setBackground(DARK_BG);
        
        // Left Panel - Input Form
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(CARD_BG);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Search Panel
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setBackground(CARD_BG);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        searchField = createStyledTextField();
        searchField.setToolTipText("Search contacts by name");
        
        JButton searchBtn = createStyledButton("🔍 Search", ACCENT_BLUE);
        searchBtn.addActionListener(e -> handleNameSearch());
        
        JButton showAllBtn = createStyledButton("Show All", new Color(52, 152, 219));
        showAllBtn.addActionListener(e -> {
            searchField.setText("");
            refreshContactTable();
        });
        
        JPanel searchButtons = new JPanel(new GridLayout(1, 2, 10, 0));
        searchButtons.setBackground(CARD_BG);
        searchButtons.add(searchBtn);
        searchButtons.add(showAllBtn);
        
        searchPanel.add(new JLabel("Search:"), BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButtons, BorderLayout.EAST);
        
        JLabel formTitle = new JLabel("Contact Information");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        formTitle.setForeground(ACCENT_GREEN);
        formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Input Fields
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBackground(CARD_BG);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        nameField = createStyledTextField();
        phoneField = createStyledTextField();
        emailField = createStyledTextField();
        addressField = createStyledTextField();
        
        formPanel.add(createLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(createLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(createLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(createLabel("Address:"));
        formPanel.add(addressField);
        
        // Action Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setBackground(CARD_BG);
        
        JButton addBtn = createStyledButton("➕ Add", ACCENT_GREEN);
        JButton updateBtn = createStyledButton("✏️ Update", new Color(241, 196, 15));
        JButton deleteBtn = createStyledButton("🗑️ Delete", ACCENT_RED);
        JButton clearBtn = createStyledButton("🗑️ Clear", new Color(149, 165, 166));
        
        addBtn.addActionListener(e -> handleAdd());
        updateBtn.addActionListener(e -> handleUpdate());
        deleteBtn.addActionListener(e -> handleDelete());
        clearBtn.addActionListener(e -> {
            nameField.setText("");
            phoneField.setText("");
            emailField.setText("");
            addressField.setText("");
            contactTable.clearSelection();
        });
        
        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);
        
        leftPanel.add(searchPanel);
        leftPanel.add(formTitle);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(formPanel);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(buttonPanel);
        
        // Right Panel - Contact Table
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(CARD_BG);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create table title label
        int contactCount = manager.retrieveAllContacts().size();
        tableTitleLabel = new JLabel("Contact List - Stack LIFO Order (" + contactCount + " contacts)");
        tableTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        tableTitleLabel.setForeground(TEXT_COLOR);
        tableTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        String[] columns = {"Name", "Phone Number", "Email", "Address"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        contactTable = new JTable(tableModel);
        styleTable(contactTable);
        JScrollPane scrollPane = new JScrollPane(contactTable);
        
        // Row selection listener
        contactTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && contactTable.getSelectedRow() != -1) {
                int row = contactTable.getSelectedRow();
                nameField.setText((String) tableModel.getValueAt(row, 0));
                
                // Get phone and remove formatting
                String displayedPhone = (String) tableModel.getValueAt(row, 1);
                String rawPhone = getRawPhoneNumber(displayedPhone);
                phoneField.setText(rawPhone);
                
                emailField.setText((String) tableModel.getValueAt(row, 2));
                addressField.setText((String) tableModel.getValueAt(row, 3));
            }
        });
        
        rightPanel.add(tableTitleLabel, BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);
        
        splitPane.setLeftComponent(leftPanel);
        splitPane.setRightComponent(rightPanel);
        
        panel.add(header, BorderLayout.NORTH);
        panel.add(splitPane, BorderLayout.CENTER);
        
        // Initial load
        refreshContactTable();
        
        return panel;
    }
    
    private String getRawPhoneNumber(String formattedPhone) {
        if (formattedPhone == null || formattedPhone.isEmpty()) {
            return "";
        }
        // Remove all non-digit characters
        return formattedPhone.replaceAll("[^\\d]", "");
    }
    
    private void refreshContactTable() {
        tableModel.setRowCount(0);
        Collection<Contact> contacts = manager.retrieveAllContacts();
        int contactCount = contacts.size();
        
        // Display contacts - newest (added last) will appear at TOP
        for (Contact c : contacts) {
            tableModel.addRow(new Object[]{
                c.getName(), 
                DataValidator.formatPhone(c.getPhoneNumber()),
                c.getEmail(), 
                c.getAddress()
            });
        }
        
        // Auto-resize columns
        for (int column = 0; column < contactTable.getColumnCount(); column++) {
            TableColumn tableColumn = contactTable.getColumnModel().getColumn(column);
            int preferredWidth = 100;
            
            for (int row = 0; row < contactTable.getRowCount(); row++) {
                TableCellRenderer cellRenderer = contactTable.getCellRenderer(row, column);
                Component c = contactTable.prepareRenderer(cellRenderer, row, column);
                int width = c.getPreferredSize().width + contactTable.getIntercellSpacing().width;
                preferredWidth = Math.max(preferredWidth, width);
            }
            
            tableColumn.setPreferredWidth(Math.min(preferredWidth + 20, 300));
        }
        
        // Update the table title
        if (tableTitleLabel != null) {
            tableTitleLabel.setText("Contact List - Stack LIFO Order (" + contactCount + " contacts)");
        }
    }
    
    // ================== RELATIONSHIPS PAGE ==================
    private JPanel createRelationshipsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(DARK_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JPanel header = createHeaderPanel("🌐 Contact Relationships (Graph)", "← Back to Categories");
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(DARK_BG);
        
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        inputPanel.setBackground(CARD_BG);
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextField phone1Field = createStyledTextField();
        JTextField phone2Field = createStyledTextField();
        JTextField typeField = createStyledTextField();
        JTextArea outputArea = new JTextArea(10, 30);
        styleTextArea(outputArea);
        
        inputPanel.add(createLabel("Contact 1 Phone:"));
        inputPanel.add(phone1Field);
        inputPanel.add(createLabel("Contact 2 Phone:"));
        inputPanel.add(phone2Field);
        inputPanel.add(createLabel("Relationship Type:"));
        inputPanel.add(typeField);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(DARK_BG);
        
        JButton addRelBtn = createStyledButton(" Add Relationship", ACCENT_GREEN);
        JButton viewRelBtn = createStyledButton("️ View Relationships", ACCENT_BLUE);
        JButton clearBtn = createStyledButton("Clear Output", ACCENT_RED);
        
        addRelBtn.addActionListener(e -> {
            String phone1 = phone1Field.getText().trim();
            String phone2 = phone2Field.getText().trim();
            String type = typeField.getText().trim();
            
            if (phone1.isEmpty() || phone2.isEmpty() || type.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Please fill all fields", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (manager.findContact(phone1) == null || manager.findContact(phone2) == null) {
                JOptionPane.showMessageDialog(panel, "One or both contacts not found", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            manager.addRelationship(phone1, phone2, type);
            outputArea.append("✓ Added: " + phone1 + " ↔ " + phone2 + " (" + type + ")\n");
            phone1Field.setText("");
            phone2Field.setText("");
            typeField.setText("");
        });
        
        viewRelBtn.addActionListener(e -> {
            String phone = JOptionPane.showInputDialog("Enter phone number to view relationships:");
            if (phone == null || phone.trim().isEmpty()) return;
            
            List<Contact> related = manager.getRelatedContacts(phone);
            outputArea.setText("Relationships for: " + phone + "\n");
            outputArea.append("══════════════════════════\n\n");
            
            if (related.isEmpty()) {
                outputArea.append("No relationships found.\n");
            } else {
                for (Contact c : related) {
                    String type = manager.getRelationshipType(phone, c.getPhoneNumber());
                    outputArea.append("• " + c.getName() + " (" + c.getPhoneNumber() + ")\n");
                    outputArea.append("  Type: " + type + "\n\n");
                }
            }
        });
        
        clearBtn.addActionListener(e -> outputArea.setText(""));
        
        buttonPanel.add(addRelBtn);
        buttonPanel.add(viewRelBtn);
        buttonPanel.add(clearBtn);
        
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBackground(CARD_BG);
        outputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel outputLabel = new JLabel("Relationship Output");
        outputLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        outputLabel.setForeground(TEXT_COLOR);
        
        outputPanel.add(outputLabel, BorderLayout.NORTH);
        outputPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        
        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(outputPanel, BorderLayout.SOUTH);
        
        panel.add(header, BorderLayout.NORTH);
        panel.add(mainPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    // ================== HISTORY PAGE ==================
    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(DARK_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JPanel header = createHeaderPanel(" Action History (Stack)", "← Back to Categories");
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(DARK_BG);
        
        JPanel historyPanel = new JPanel(new BorderLayout());
        historyPanel.setBackground(CARD_BG);
        historyPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel historyLabel = new JLabel("Action History - Most Recent First");
        historyLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        historyLabel.setForeground(TEXT_COLOR);
        
        historyArea = new JTextArea(20, 50);
        styleTextArea(historyArea);
        
        historyPanel.add(historyLabel, BorderLayout.NORTH);
        historyPanel.add(new JScrollPane(historyArea), BorderLayout.CENTER);
        
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        controlPanel.setBackground(DARK_BG);
        
        JButton refreshBtn = createStyledButton(" Refresh History", ACCENT_BLUE);
        JButton undoBtn = createStyledButton("Undo Last Action", ACCENT_ORANGE);
        JButton clearBtn = createStyledButton("️ Clear History", ACCENT_RED);
        
        refreshBtn.addActionListener(e -> refreshHistory());
        undoBtn.addActionListener(e -> {
            String undone = manager.getHistoryManager().undoLastAction();
            if (undone.equals("No actions to undo.")) {
                JOptionPane.showMessageDialog(this, "No actions to undo", 
                                            "Info", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Undid: " + undone, 
                                            "Undo Successful", JOptionPane.INFORMATION_MESSAGE);
                refreshHistory();
                refreshContactTable();
            }
        });
        clearBtn.addActionListener(e -> historyArea.setText(""));
        
        controlPanel.add(refreshBtn);
        controlPanel.add(undoBtn);
        controlPanel.add(clearBtn);
        
        mainPanel.add(historyPanel, BorderLayout.CENTER);
        mainPanel.add(controlPanel, BorderLayout.SOUTH);
        
        panel.add(header, BorderLayout.NORTH);
        panel.add(mainPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    // ================== HELPER METHODS ==================
    
    private JPanel createHeaderPanel(String title, String backButtonText) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(DARK_BG);
        header.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        
        JButton backBtn = createStyledButton(backButtonText, new Color(100, 100, 120));
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        backBtn.addActionListener(e -> cardLayout.show(MainApplication.this.mainContainer, "CATEGORIES"));
        
        header.add(titleLabel, BorderLayout.WEST);
        header.add(backBtn, BorderLayout.EAST);
        
        return header;
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setFocusPainted(false);
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
                button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
        
        return button;
    }
    
    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setBackground(new Color(60, 60, 70));
        field.setForeground(TEXT_COLOR);
        field.setCaretColor(TEXT_COLOR);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 90), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return field;
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(TEXT_COLOR);
        return label;
    }
    
    private void styleTable(JTable table) {
        table.setBackground(new Color(50, 50, 60));
        table.setForeground(TEXT_COLOR);
        table.setSelectionBackground(ACCENT_BLUE);
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(70, 70, 80));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(35);
        
        table.getTableHeader().setBackground(new Color(40, 40, 50));
        table.getTableHeader().setForeground(TEXT_COLOR);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
    }
    
    private void styleTextArea(JTextArea area) {
        area.setBackground(new Color(50, 50, 60));
        area.setForeground(TEXT_COLOR);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        area.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        area.setEditable(false);
    }
    
    // ================== EVENT HANDLERS ==================
    
    private void handleAdd() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();
        
        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Phone are required!", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Contact contact = new Contact(name, phone, email, address);
        
        boolean success = manager.addNewContact(contact);
        
        if (success) {
            JOptionPane.showMessageDialog(this, "Contact added successfully! (Will appear at TOP)", 
                                        "Success", JOptionPane.INFORMATION_MESSAGE);
            nameField.setText("");
            phoneField.setText("");
            emailField.setText("");
            addressField.setText("");
            refreshContactTable();
        } else {
            JOptionPane.showMessageDialog(this, "Contact with this phone number already exists!", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void handleUpdate() {
        int row = contactTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a contact to update!", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String displayedPhone = (String) tableModel.getValueAt(row, 1);
        String oldPhone = getRawPhoneNumber(displayedPhone);
        
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();
        
        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Phone are required!", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Contact updated = new Contact(name, phone, email, address);
        
        boolean success = manager.modifyContact(oldPhone, updated);
        
        if (success) {
            JOptionPane.showMessageDialog(this, "Contact updated successfully! (Will move to TOP)", 
                                        "Success", JOptionPane.INFORMATION_MESSAGE);
            nameField.setText("");
            phoneField.setText("");
            emailField.setText("");
            addressField.setText("");
            contactTable.clearSelection();
            refreshContactTable();
        } else {
            JOptionPane.showMessageDialog(this, "Update failed! Contact may not exist or phone number already in use.", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void handleDelete() {
        int row = contactTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a contact to delete!", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String displayedPhone = (String) tableModel.getValueAt(row, 1);
        String phone = getRawPhoneNumber(displayedPhone);
        String name = (String) tableModel.getValueAt(row, 0);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Delete contact:\n" + name + "\n(" + DataValidator.formatPhone(phone) + ")?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = manager.removeContact(phone);
            
            if (success) {
                JOptionPane.showMessageDialog(this, "Contact deleted successfully!", 
                                            "Success", JOptionPane.INFORMATION_MESSAGE);
                nameField.setText("");
                phoneField.setText("");
                emailField.setText("");
                addressField.setText("");
                refreshContactTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete contact!", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void handleNameSearch() {
        String searchTerm = searchField.getText().trim();
        
        if (searchTerm.isEmpty()) {
            refreshContactTable();
            return;
        }
        
        List<Contact> results = manager.searchContactsByName(searchTerm);
        tableModel.setRowCount(0);
        
        if (results.isEmpty()) {
            tableModel.addRow(new Object[]{
                "No contacts found for: '" + searchTerm + "'", 
                "", 
                "", 
                ""
            });
            if (tableTitleLabel != null) {
                tableTitleLabel.setText("Contact List - No results for: '" + searchTerm + "'");
            }
            
            JOptionPane.showMessageDialog(this, 
                "No contacts found containing: '" + searchTerm + "'",
                "Search Results", 
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            for (Contact c : results) {
                tableModel.addRow(new Object[]{
                    c.getName(), 
                    DataValidator.formatPhone(c.getPhoneNumber()),
                    c.getEmail(), 
                    c.getAddress()
                });
            }
            
            if (tableTitleLabel != null) {
                tableTitleLabel.setText("Contact List - Found " + results.size() + " for: '" + searchTerm + "'");
            }
        }
    }
    
    private void showNotificationsDialog() {
        JDialog dialog = new JDialog(this, " Notification Queue", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(DARK_BG);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(DARK_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextArea area = new JTextArea(15, 40);
        styleTextArea(area);
        area.setText("Notification Queue Status\n");
        area.append("═══════════════════════\n\n");
        area.append("Pending Notifications: " + manager.getNotificationService().getQueueSize() + "\n\n");
        area.append("Click 'Process Next' to dequeue notifications.");
        
        JButton processBtn = createStyledButton("➡️ Process Next Notification", ACCENT_PURPLE);
        processBtn.addActionListener(e -> {
            String result = manager.getNotificationService().processNextNotification();
            if (result.equals("No pending notifications.")) {
                area.append("\n\nQueue is now empty.");
            } else {
                area.append("\n\nProcessed: " + result);
            }
            area.append("\nRemaining: " + manager.getNotificationService().getQueueSize());
        });
        
        panel.add(new JScrollPane(area), BorderLayout.CENTER);
        panel.add(processBtn, BorderLayout.SOUTH);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void showSystemInfo() {
        int contactCount = manager.retrieveAllContacts().size();
        int historySize = manager.getHistoryManager().getHistoryStack().size();
        int notificationSize = manager.getNotificationService().getQueueSize();
        
        JOptionPane.showMessageDialog(this,
            " SYSTEM INFORMATION\n" +
            "═══════════════════\n\n" +
            "Data Structures Used:\n" +
            "• Stack/LinkedList - LIFO Contact Display\n" +
            "• HashMap - O(1) Contact Storage\n" +
            "• Queue - FIFO Notifications\n" +
            "• Graph - Contact Relationships\n" +
            "• Trie - Name Prefix Search\n\n" +
            "Statistics:\n" +
            "• Total Contacts: " + contactCount + "\n" +
            "• History Actions: " + historySize + "\n" +
            "• Pending Notifications: " + notificationSize + "\n" +
            "• Display Order: LIFO (Latest at Top)",
            "System Information",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void refreshHistory() {
        if (historyArea != null) {
            historyArea.setText("Action History (Most Recent First)\n");
            historyArea.append("═════════════════════════════\n\n");
            
            java.util.Stack<String> history = manager.getHistoryManager().getHistoryStack();
            
            if (history.isEmpty()) {
                historyArea.append("No actions recorded yet.\n");
            } else {
                for (int i = history.size() - 1; i >= 0; i--) {
                    historyArea.append((history.size() - i) + ". " + history.get(i) + "\n");
                }
            }
        }
    }
    
    // ================== MAIN METHOD ==================
    public static void main(String[] args) {
        // Create dependencies
        IContactStorage storage = new InMemoryStorage();
        IHistoryManager history = new ActionHistory();
        INotificationService notifications = new NotificationQueue();
        IRelationshipManager relationships = new ContactGraph();
        ContactTrie trie = new ContactTrie();
        
        // Create manager
        ContactManager manager = new ContactManager(
            storage, history, notifications, relationships, trie
        );
        
        // Start application
        SwingUtilities.invokeLater(() -> new MainApplication(manager));
    }
}