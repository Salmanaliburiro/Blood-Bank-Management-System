import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.HashMap;

public class DashboardFrame extends JFrame {

    private String currentUsername;
    private String currentUserRole;

    private JPanel cardsPanel;
    private CardLayout cardLayout;

    // Table Models
    private DefaultTableModel donorTableModel;
    private DefaultTableModel requestTableModel;
    private DefaultTableModel inventoryTableModel;
    private DefaultTableModel logTableModel;

    // Metric Dynamic Cards UI Counters
    private JLabel lblTotalDonorsMetric;
    private JLabel lblTotalStockMetric;

    // Trackers for Dynamic Calculation
    private int baseDonorCount = 1240;
    private int baseStockCount = 412;
    private HashMap<String, Integer> bloodInventoryMap = new HashMap<>();

    // Consistent Theme Colors Blueprint
    private final Color crimsonMaroon = new Color(142, 22, 22); // #8E1616
    private final Color sidebarBg = new Color(112, 14, 14);     // Darker crimson for layout contrast
    private final Color actionGreen = new Color(41, 168, 114);   // Success/Commit state green
    private final Color lightPinkBg = new Color(250, 245, 245);  // Soft background fill

    // 1. DEFAULT NO-ARGUMENT CONSTRUCTOR (Fixes the parameter mismatch error)
    public DashboardFrame() {
        this("Muhammad Suleman", "Admin"); // Default routing fallback parameters
    }

    // 2. PARAMETERIZED CONSTRUCTOR
    public DashboardFrame(String username, String role) {
        this.currentUsername = username;
        this.currentUserRole = role;

        // Initialize Internal Data Vectors
        initializeInventoryData();

        // Frame Core Configuration
        setTitle("Suleman, Manahil & Hamna Blood Bank System — Management Terminal");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // TOP HEADER ARCHITECTURE (Deep Crimson Theme)
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(crimsonMaroon);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(16, 25, 16, 25));

        JLabel lblBrand = new JLabel("SMH BLOOD BANK MANAGEMENT TERMINAL");
        lblBrand.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblBrand.setForeground(Color.WHITE);

        JLabel lblUserBadge = new JLabel("ACTIVE OPERATOR: " + currentUsername.toUpperCase() + " [" + currentUserRole + "]");
        lblUserBadge.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 12));
        lblUserBadge.setForeground(new Color(240, 178, 178));

        headerPanel.add(lblBrand, BorderLayout.WEST);
        headerPanel.add(lblUserBadge, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // NAVIGATION SIDEBAR PANEL (Matching Theme Spectrum)
        JPanel sidebarPane = new JPanel();
        sidebarPane.setLayout(new BoxLayout(sidebarPane, BoxLayout.Y_AXIS));
        sidebarPane.setBackground(sidebarBg);
        sidebarPane.setBorder(BorderFactory.createEmptyBorder(25, 15, 25, 15));
        sidebarPane.setPreferredSize(new Dimension(250, 0));

        JButton btnDash = new JButton("📊 Control Center Assembly");
        JButton btnDonors = new JButton("👥 Manage Donor Profiles");
        JButton btnStock = new JButton("📦 Critical Stock Vault");
        JButton btnRequests = new JButton("🚨 Emergency Dispatches");
        JButton btnLogout = new JButton("Terminate Session Context");

        JButton[] menuButtons = {btnDash, btnDonors, btnStock, btnRequests, btnLogout};
        for (JButton btn : menuButtons) {
            btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            btn.setFont(new Font("Segoe UI Semibold", Font.BOLD, 13));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setFocusPainted(false);

            // Apply sidebar item styling
            if (btn != btnLogout) {
                btn.setBackground(crimsonMaroon);
                btn.setForeground(Color.WHITE);
                btn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            }
        }

        sidebarPane.add(btnDash); sidebarPane.add(Box.createVerticalStrut(12));
        sidebarPane.add(btnDonors); sidebarPane.add(Box.createVerticalStrut(12));
        sidebarPane.add(btnStock); sidebarPane.add(Box.createVerticalStrut(12));
        sidebarPane.add(btnRequests); sidebarPane.add(Box.createVerticalGlue());

        // Special Logout Configuration
        btnLogout.setBackground(new Color(80, 10, 10));
        btnLogout.setForeground(new Color(255, 200, 200));
        btnLogout.setBorder(BorderFactory.createLineBorder(new Color(140, 30, 30), 1));
        sidebarPane.add(btnLogout);

        add(sidebarPane, BorderLayout.WEST);

        // DEPLOY CENTRALISED CARD DISPATCHER SYSTEM
        cardLayout = new CardLayout();
        cardsPanel = new JPanel(cardLayout);
        cardsPanel.setBackground(lightPinkBg);
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        cardsPanel.add(createDashboardView(), "Dashboard");
        cardsPanel.add(createDonorsView(), "Donors");
        cardsPanel.add(createInventoryView(), "Inventory");
        cardsPanel.add(createRequestsView(), "Requests");

        add(cardsPanel, BorderLayout.CENTER);

        // CORE ROUTING PIPELINES
        btnDash.addActionListener(e -> cardLayout.show(cardsPanel, "Dashboard"));
        btnDonors.addActionListener(e -> cardLayout.show(cardsPanel, "Donors"));
        btnStock.addActionListener(e -> cardLayout.show(cardsPanel, "Inventory"));
        btnRequests.addActionListener(e -> cardLayout.show(cardsPanel, "Requests"));

        btnLogout.addActionListener(e -> {
            int promptResult = JOptionPane.showConfirmDialog(this,
                    "Securely unbind from infrastructure hub and return to login screen?",
                    "Confirm Termination", JOptionPane.YES_NO_OPTION);
            if (promptResult == JOptionPane.YES_OPTION) {
                new LoginFrame().setVisible(true);
                this.dispose();
            }
        });
    }

    private void initializeInventoryData() {
        bloodInventoryMap.put("O+", 145);
        bloodInventoryMap.put("A+", 92);
        bloodInventoryMap.put("B+", 110);
        bloodInventoryMap.put("AB+", 45);
        bloodInventoryMap.put("O-", 12);
        bloodInventoryMap.put("A-", 8);
    }

    // --- PANEL DEPLOYMENTS ---
    private JPanel createDashboardView() {
        JPanel view = new JPanel(new BorderLayout());
        view.setOpaque(false);

        JPanel titlePane = new JPanel(new GridLayout(2, 1));
        titlePane.setOpaque(false);
        JLabel lblHeading = new JLabel("System Control Core Dashboard");
        lblHeading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblHeading.setForeground(new Color(45, 45, 45));

        JLabel lblDesc = new JLabel("Central data pipeline nodes and telemetry metrics running safely.");
        lblDesc.setFont(new Font("Segoe UI Light", Font.PLAIN, 13));
        lblDesc.setForeground(Color.GRAY);
        titlePane.add(lblHeading); titlePane.add(lblDesc);
        view.add(titlePane, BorderLayout.NORTH);

        // METRICS COUNTER PANELS
        JPanel statsGridPane = new JPanel(new GridLayout(1, 3, 20, 0));
        statsGridPane.setOpaque(false);
        statsGridPane.setBorder(BorderFactory.createEmptyBorder(25, 0, 25, 0));

        lblTotalDonorsMetric = new JLabel(String.valueOf(baseDonorCount));
        lblTotalStockMetric = new JLabel(baseStockCount + " Units");

        statsGridPane.add(createDynamicStatCard("REGISTERED SYSTEM DONORS", lblTotalDonorsMetric, new Color(42, 126, 214)));
        statsGridPane.add(createDynamicStatCard("AGGREGATED BLOOD INVENTORY", lblTotalStockMetric, actionGreen));
        statsGridPane.add(createDynamicStatCard("CRITICAL ALERT LEVEL PACKS", new JLabel("2 Low Units"), crimsonMaroon));

        // AUDIT LOG GRID
        String[] columns = {"Log ID", "System Event Trigger", "Classification", "Context State", "Time Frame"};
        Object[][] logContext = {
                {"#1024", "Profile System Write Action", "O+", "Verified Database Commit", "Just Now"},
                {"#1023", "Emergency Dispatch Initialized", "A-", "Routing Request En Route", "2 hours ago"},
                {"#1022", "Cryo Stock Allocation Drop", "B+", "Dispatched State Approved", "5 hours ago"}
        };
        logTableModel = new DefaultTableModel(logContext, columns);
        JTable logTable = new JTable(logTableModel);
        logTable.setRowHeight(28);
        logTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        logTable.getTableHeader().setBackground(crimsonMaroon);
        logTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(logTable);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 200, 200)), "Central Infrastructure Network Logs"));

        JPanel midContentPane = new JPanel(new BorderLayout());
        midContentPane.setOpaque(false);
        midContentPane.add(statsGridPane, BorderLayout.NORTH);
        midContentPane.add(scrollPane, BorderLayout.CENTER);
        view.add(midContentPane, BorderLayout.CENTER);

        return view;
    }

    private JPanel createDonorsView() {
        JPanel view = new JPanel(new BorderLayout(0, 15));
        view.setOpaque(false);

        JLabel lblTitle = new JLabel("Donor Infrastructure Directories");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(crimsonMaroon);

        // UTILITY SUB-BAR FOR RUNTIME FILTERING / SEARCHING
        JPanel utilityPane = new JPanel(new BorderLayout());
        utilityPane.setOpaque(false);
        JTextField txtSearch = new JTextField();
        txtSearch.setPreferredSize(new Dimension(0, 35));
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtSearch.putClientProperty("JTextField.placeholderText", "🔍 Live Search Catalog Records Immediately...");
        utilityPane.add(txtSearch, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 200, 200)), "Write Master Profile Record"));

        JTextField txtName = new JTextField(15);
        txtName.setPreferredSize(new Dimension(0, 30));
        txtName.putClientProperty("JTextField.placeholderText", "Identity String");

        JComboBox<String> cmbBloodGroup = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"});
        cmbBloodGroup.setPreferredSize(new Dimension(80, 30));

        JTextField txtAge = new JTextField(6);
        txtAge.setPreferredSize(new Dimension(0, 30));
        txtAge.putClientProperty("JTextField.placeholderText", "Age Node");

        JButton btnAddDonor = new JButton("Commit Write");
        btnAddDonor.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnAddDonor.setBackground(actionGreen);
        btnAddDonor.setForeground(Color.WHITE);
        btnAddDonor.setPreferredSize(new Dimension(120, 30));

        formPanel.add(new JLabel("Identity Name:")); formPanel.add(txtName);
        formPanel.add(new JLabel("Phenotype Group:")); formPanel.add(cmbBloodGroup);
        formPanel.add(new JLabel("Age Mapping:")); formPanel.add(txtAge);
        formPanel.add(btnAddDonor);

        String[] columns = {"Database Hash ID", "Full Structural Profile", "Blood Type Metric", "Age Limit Matrix", "Functional Status"};
        Object[][] initialDonors = {
                {"D-501", "Muhammad Suleman", "O+", "20", "Active Diagnostic Clearance"},
                {"D-502", "Manahil Dati", "A-", "21", "Active Diagnostic Clearance"},
                {"D-503", "Hamna Khan", "B+", "19", "System Check Break"}
        };
        donorTableModel = new DefaultTableModel(initialDonors, columns);
        JTable table = new JTable(donorTableModel);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(crimsonMaroon);
        table.getTableHeader().setForeground(Color.WHITE);

        // ROW SORTER ENGINE (FOR LIVE SEARCH)
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(donorTableModel);
        table.setRowSorter(sorter);
        txtSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filterData(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filterData(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filterData(); }
            private void filterData() {
                String input = txtSearch.getText();
                if (input.trim().length() == 0) { sorter.setRowFilter(null); }
                else { sorter.setRowFilter(RowFilter.regexFilter("(?i)" + input)); }
            }
        });

        // INPUT CONSTRAINTS IN ACTION HANDLER
        btnAddDonor.addActionListener(e -> {
            String name = txtName.getText().trim();
            String bg = (String) cmbBloodGroup.getSelectedItem();
            String ageStr = txtAge.getText().trim();

            if(name.isEmpty() || ageStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All metadata parameters must be populated.", "Buffer Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int age = Integer.parseInt(ageStr);
                if (age < 17 || age > 65) {
                    JOptionPane.showMessageDialog(this, "Donor age window out of bounds (17-65).", "Validation Rejection", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Age map parameters require integer units.", "Type Exception Fault", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Real-time Data Mutation Engine Running
            int nextID = 501 + donorTableModel.getRowCount();
            donorTableModel.addRow(new Object[]{"D-" + nextID, name, bg, ageStr, "Active / Verified Integration"});

            // Metrics Update Triggers
            baseDonorCount++;
            lblTotalDonorsMetric.setText(String.valueOf(baseDonorCount));

            // Auto Increment stock matrix automatically based on donor group allocation
            int existingVolume = bloodInventoryMap.getOrDefault(bg, 0);
            bloodInventoryMap.put(bg, existingVolume + 1);
            baseStockCount++;
            lblTotalStockMetric.setText(baseStockCount + " Units");
            rebuildInventoryGridData();

            // Push execution tracking event inside main dashboard history table
            logTableModel.insertRow(0, new Object[]{"#" + (1025 + logTableModel.getRowCount()), "Profile System Write Action", bg, "Success Memory Link", "Just Now"});

            txtName.setText(""); txtAge.setText("");
            JOptionPane.showMessageDialog(this, "Profile persistent storage write operation complete.");
        });

        JPanel layoutGroupingPane = new JPanel(new BorderLayout(0, 10));
        layoutGroupingPane.setOpaque(false);
        layoutGroupingPane.add(utilityPane, BorderLayout.NORTH);
        layoutGroupingPane.add(formPanel, BorderLayout.CENTER);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.getViewport().setBackground(Color.WHITE);
        tableScroll.setBorder(BorderFactory.createLineBorder(new Color(220, 200, 200)));

        JPanel mainContent = new JPanel(new BorderLayout(0, 12));
        mainContent.setOpaque(false);
        mainContent.add(layoutGroupingPane, BorderLayout.NORTH);
        mainContent.add(tableScroll, BorderLayout.CENTER);

        view.add(lblTitle, BorderLayout.NORTH);
        view.add(mainContent, BorderLayout.CENTER);
        return view;
    }

    private JPanel createInventoryView() {
        JPanel view = new JPanel(new BorderLayout(0, 20));
        view.setOpaque(false);

        JLabel lblTitle = new JLabel("Blood Vault Unit Grid Matrix");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(crimsonMaroon);
        view.add(lblTitle, BorderLayout.NORTH);

        String[] columns = {"Vault Core Segment Cluster", "Phenotype Classification Group", "Aggregated Volume Load", "Status Metrics Signature"};
        inventoryTableModel = new DefaultTableModel(null, columns);
        JTable table = new JTable(inventoryTableModel);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(crimsonMaroon);
        table.getTableHeader().setForeground(Color.WHITE);

        rebuildInventoryGridData();

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.getViewport().setBackground(Color.WHITE);
        tableScroll.setBorder(BorderFactory.createLineBorder(new Color(220, 200, 200)));

        view.add(tableScroll, BorderLayout.CENTER);
        return view;
    }

    private void rebuildInventoryGridData() {
        inventoryTableModel.setRowCount(0);
        String[] bGroups = {"O+", "A+", "B+", "AB+", "O-", "A-"};
        for (String bg : bGroups) {
            int volume = bloodInventoryMap.getOrDefault(bg, 0);
            String partition = bg.contains("-") ? "Cryo-Storage Cluster Sector" : "Main Core Deep Vault Area";
            String healthSignature = volume < 20 ? "⚠️ CRITICAL LEVEL DROPPED - INJECT SUPPLY" : "✅ Operational Structural Soundness Secure";
            inventoryTableModel.addRow(new Object[]{partition, bg, volume + " Storage Units", healthSignature});
        }
    }

    private JPanel createRequestsView() {
        JPanel view = new JPanel(new BorderLayout(0, 20));
        view.setOpaque(false);

        JLabel lblTitle = new JLabel("Emergency Deployment Infrastructure Requests");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(crimsonMaroon);
        view.add(lblTitle, BorderLayout.NORTH);

        JPanel reqFormPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        reqFormPanel.setBackground(Color.WHITE);
        reqFormPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 200, 200)), "Log Emergency Distribution Track"));

        JTextField txtHospital = new JTextField(14);
        txtHospital.setPreferredSize(new Dimension(0, 30));
        txtHospital.putClientProperty("JTextField.placeholderText", "Target Center");

        JComboBox<String> cmbReqBlood = new JComboBox<>(new String[]{"O+", "O-", "A+", "B+", "AB+"});
        cmbReqBlood.setPreferredSize(new Dimension(80, 30));

        JTextField txtPacks = new JTextField(5);
        txtPacks.setPreferredSize(new Dimension(0, 30));
        txtPacks.putClientProperty("JTextField.placeholderText", "Packs");

        JButton btnAddReq = new JButton("Dispatch Allocation");
        btnAddReq.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnAddReq.setBackground(crimsonMaroon);
        btnAddReq.setForeground(Color.WHITE);
        btnAddReq.setPreferredSize(new Dimension(150, 30));

        reqFormPanel.add(new JLabel("Destination Facility:")); reqFormPanel.add(txtHospital);
        reqFormPanel.add(new JLabel("Required Type:")); reqFormPanel.add(cmbReqBlood);
        reqFormPanel.add(new JLabel("Volume Count:")); reqFormPanel.add(txtPacks);
        reqFormPanel.add(btnAddReq);

        String[] columns = {"Dispatch Track ID", "Target Terminal Node", "Immunology Profile", "Required Mass Dispatched", "Session Execution"};
        Object[][] initialReqs = {
                {"REQ-901", "Civil Hospital Karachi Cluster", "O+", "5 Units", "Deployment Manifest Dispatched"},
                {"REQ-902", "Jinnah Post Graduate Trauma Node", "AB+", "2 Units", "Pipeline Operational Validation Block"}
        };
        requestTableModel = new DefaultTableModel(initialReqs, columns);
        JTable table = new JTable(requestTableModel);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(crimsonMaroon);
        table.getTableHeader().setForeground(Color.WHITE);

        // DATA VERIFICATION AND DECREMENT PROCESS LOOP
        btnAddReq.addActionListener(e -> {
            String hosp = txtHospital.getText().trim();
            String bg = (String) cmbReqBlood.getSelectedItem();
            String qtyStr = txtPacks.getText().trim();

            if(hosp.isEmpty() || qtyStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All logistic routing fields are mandatory.", "Processing Abort", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int reqPacks;
            try {
                reqPacks = Integer.parseInt(qtyStr);
                if(reqPacks <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Quantity metrics require positive scalar integers.", "Allocation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Inventory Real-time Balance Checking
            int stockAvailable = bloodInventoryMap.getOrDefault(bg, 0);
            if(stockAvailable < reqPacks) {
                JOptionPane.showMessageDialog(this,
                        "Inoperable Dispatch Level: Total requested volume [" + reqPacks + "] exceeds available stock [" + stockAvailable + "] inside vault.",
                        "Critical Inventory Shortage", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Deduct from live system variables
            bloodInventoryMap.put(bg, stockAvailable - reqPacks);
            baseStockCount -= reqPacks;
            lblTotalStockMetric.setText(baseStockCount + " Units");
            rebuildInventoryGridData();

            int nextID = 901 + requestTableModel.getRowCount();
            requestTableModel.addRow(new Object[]{"REQ-" + nextID, hosp, bg, reqPacks + " Units", "Active Transit Pipeline"});

            // Push monitoring event onto audit board
            logTableModel.insertRow(0, new Object[]{"#" + (1025 + logTableModel.getRowCount()), "Emergency Dispatch Initialized", bg, "Deduction Approved", "Just Now"});

            txtHospital.setText(""); txtPacks.setText("");
            JOptionPane.showMessageDialog(this, "Logistic dispatch profile parsed successfully to distribution network.");
        });

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.getViewport().setBackground(Color.WHITE);
        tableScroll.setBorder(BorderFactory.createLineBorder(new Color(220, 200, 200)));

        JPanel mainContent = new JPanel(new BorderLayout(0, 15));
        mainContent.setOpaque(false);
        mainContent.add(reqFormPanel, BorderLayout.NORTH);
        mainContent.add(tableScroll, BorderLayout.CENTER);
        view.add(mainContent, BorderLayout.CENTER);

        return view;
    }

    // MODERN SHADOW STYLE DYNAMIC METRIC GENERATOR UTILITY CARD
    private JPanel createDynamicStatCard(String labelTitle, JLabel lblValueComponent, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createLineBorder(new Color(230, 215, 215), 1, true));
        card.setBackground(Color.WHITE);

        JPanel indicatorBar = new JPanel();
        indicatorBar.setBackground(accentColor);
        indicatorBar.setPreferredSize(new Dimension(0, 4));

        JPanel paddingPane = new JPanel(new GridLayout(2, 1, 4, 4));
        paddingPane.setOpaque(false);
        paddingPane.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel lblTitle = new JLabel(labelTitle);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblTitle.setForeground(Color.GRAY);

        lblValueComponent.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblValueComponent.setForeground(new Color(50, 50, 50));

        paddingPane.add(lblTitle);
        paddingPane.add(lblValueComponent);

        card.add(paddingPane, BorderLayout.CENTER);
        card.add(indicatorBar, BorderLayout.SOUTH);
        return card;
    }
}