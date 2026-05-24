import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginFrame() {
        setTitle("Suleman, Manahil & Hamna Blood Bank System - Authentication Gate");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 480);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        // 1. LEFT SIDE: BRANDING PANEL WITH ISLAMIC QUOTE
        JPanel brandingPanel = new JPanel();
        brandingPanel.setLayout(new BoxLayout(brandingPanel, BoxLayout.Y_AXIS));
        brandingPanel.setBackground(new Color(142, 22, 22));
        brandingPanel.setPreferredSize(new Dimension(380, 480));
        brandingPanel.setBorder(BorderFactory.createEmptyBorder(40, 25, 40, 25));

        JLabel lblAppTitle = new JLabel("<html><div style='text-align: center; color: #FFFFFF; font-family: \"Segoe UI\";'>"
                + "<h2 style='margin:0; font-size: 16px; font-weight: 800; letter-spacing: 0.5px;'>SULEMAN, MANAHIL &amp; HAMNA</h2>"
                + "<p style='margin:4px 0 0 0; font-size: 12px; color: #F0B2B2; font-weight: 600;'>Blood Bank Management System</p>"
                + "<hr style='border: 0; border-top: 1px solid #B33636; margin-top: 15px; width: 120px;'>"
                + "</div></html>");
        lblAppTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblQuote = new JLabel("<html><div style='text-align: center; font-family: \"Segoe UI\"; color: #FFFFFF;'>"
                + "<p style='font-size: 14px; font-style: italic; font-weight: 500; line-height: 1.6;'>"
                + "\"And whoever saves a life, it is as if he had saved mankind entirely.\"</p>"
                + "<p style='font-size: 11px; margin-top: 15px; color: #E0E0E0; font-weight: bold;'>"
                + "— Al-Qur'an (Surah Al-Ma'idah 5:32)</p>"
                + "</div></html>");
        lblQuote.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblFooter = new JLabel("<html><div style='color: #F0B2B2; font-family: \"Segoe UI\"; font-size: 10px; text-align: center;'>"
                + "SMH Infrastructure Terminal v2.1"
                + "</div></html>");
        lblFooter.setAlignmentX(Component.CENTER_ALIGNMENT);

        brandingPanel.add(lblAppTitle);
        brandingPanel.add(Box.createVerticalGlue());
        brandingPanel.add(lblQuote);
        brandingPanel.add(Box.createVerticalGlue());
        brandingPanel.add(lblFooter);

        // 2. RIGHT SIDE: AUTHENTICATION FORM PANEL
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.gridx = 0;

        JLabel lblLoginTitle = new JLabel("Account Authentication");
        lblLoginTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblLoginTitle.setForeground(new Color(45, 45, 45));
        gbc.gridy = 0;
        formPanel.add(lblLoginTitle, gbc);

        JLabel lblSub = new JLabel("Provide administrative access tokens to manage stock matrices.");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(Color.GRAY);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 25, 0);
        formPanel.add(lblSub, gbc);

        gbc.insets = new Insets(6, 0, 6, 0);

        JLabel lblUserTag = new JLabel("Operational Identity / Username");
        lblUserTag.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblUserTag.setForeground(new Color(70, 70, 70));
        gbc.gridy = 2;
        formPanel.add(lblUserTag, gbc);

        txtUsername = new JTextField();
        txtUsername.setPreferredSize(new Dimension(320, 38));
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsername.putClientProperty("JTextField.placeholderText", "suleman");
        gbc.gridy = 3;
        formPanel.add(txtUsername, gbc);

        JLabel lblPassTag = new JLabel("Secure Access Key / Password");
        lblPassTag.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblPassTag.setForeground(new Color(70, 70, 70));
        gbc.gridy = 4;
        gbc.insets = new Insets(12, 0, 6, 0);
        formPanel.add(lblPassTag, gbc);

        txtPassword = new JPasswordField();
        txtPassword.setPreferredSize(new Dimension(320, 38));
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.putClientProperty("JTextField.placeholderText", "•••");
        gbc.gridy = 5;
        gbc.insets = new Insets(6, 0, 6, 0);
        formPanel.add(txtPassword, gbc);

        btnLogin = new JButton("Establish Connection");
        btnLogin.setPreferredSize(new Dimension(320, 42));
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setBackground(new Color(41, 168, 114));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        gbc.gridy = 6;
        gbc.insets = new Insets(25, 0, 0, 0);
        formPanel.add(btnLogin, gbc);

        btnLogin.addActionListener((ActionEvent e) -> {
            handleLoginTransition();
        });

        add(brandingPanel, BorderLayout.WEST);
        add(formPanel, BorderLayout.CENTER);
    }

    private void handleLoginTransition() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "All administrative access credentials must be fully populated.",
                    "Buffer Empty", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (username.equals("suleman") && password.equals("ABCS")) {
            JOptionPane.showMessageDialog(this, "Security cleared. Main SMH Dashboard mapping initialized.");

            // CONNECTED DIRECTLY TO YOUR DASHBOARDFRAME
            new DashboardFrame().setVisible(true);
            this.dispose();

        } else {
            JOptionPane.showMessageDialog(this,
                    "Authentication mismatch. Access key tokens verified invalid.",
                    "Security Rejection", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new LoginFrame().setVisible(true);
        });
    }
}