package frontend;

import backend.*;
import java.awt.*;
import javax.swing.*;

public class LoginPanel extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginPanel(CabBookingApp app, Backend backend) {
        setLayout(new GridBagLayout());
        setOpaque(false); // Custom background

        // "Glass" card panel for the form
        JPanel card = new JPanel(new GridBagLayout()) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                // Drop shadow
                g2d.setColor(new Color(50, 20, 80, 45));
                g2d.fillRoundRect(5, 10, getWidth()-10, getHeight()-20, 38, 38);
                // Frosted glass card
                g2d.setColor(new Color(255, 255, 255, 190));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 36, 36);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(400, 335));
        card.setBorder(BorderFactory.createEmptyBorder(30, 36, 32, 36));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(16, 16, 13, 16);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel title = new JLabel("🚖 Cab Booking Login", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 25));
        title.setForeground(new Color(93, 51, 180)); // Indigo shade
        card.add(title, gbc);

        // Username
        gbc.gridy++;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        card.add(label("Username"), gbc);
        gbc.gridx = 1;
        usernameField = fancyTextField(20);
        card.add(usernameField, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy++;
        card.add(label("Password"), gbc);
        gbc.gridx = 1;
        passwordField = fancyPasswordField(20);
        card.add(passwordField, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy++;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton loginBtn = whiteButton("Login");
        JButton signupBtn = whiteButton("Sign Up");
        card.add(loginBtn, gbc);
        gbc.gridx = 1;
        card.add(signupBtn, gbc);

        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        JLabel note = new JLabel("Don't have an account? Sign up now!", SwingConstants.CENTER);
        note.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        note.setForeground(new Color(120, 125, 140));
        card.add(note, gbc);

        // Place card in center
        add(card, new GridBagConstraints());

        // EVENTS
        loginBtn.addActionListener(e -> doLogin(app, backend));
        signupBtn.addActionListener(e -> app.layout.show(app.mainPanel, app.REGISTER));
    }

    // Indigo gradient background
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        Color top = new Color(76, 41, 130);    // dark indigo
        Color bottom = new Color(133, 98, 185); // lighter indigo
        GradientPaint gp = new GradientPaint(0, 0, top, 0, getHeight(), bottom);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, getWidth(), getHeight());
        g2d.dispose();
    }

    private JLabel label(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lbl.setForeground(new Color(85, 90, 110));
        return lbl;
    }

    private JTextField fancyTextField(int columns) {
        JTextField field = new JTextField(columns);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(183, 161, 210), 1),
            BorderFactory.createEmptyBorder(7, 10, 7, 10)));
        field.setBackground(new Color(243, 241, 250));
        return field;
    }

    private JPasswordField fancyPasswordField(int columns) {
        JPasswordField field = new JPasswordField(columns);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(183, 161, 210), 1),
            BorderFactory.createEmptyBorder(7, 10, 7, 10)));
        field.setBackground(new Color(243, 241, 250));
        return field;
    }

    // Professional white button with black text and rounded corners
    private JButton whiteButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btn.setForeground(Color.BLACK);
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(183, 161, 210), 2),
            BorderFactory.createEmptyBorder(6, 18, 6, 18)
        ));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(130, 40));
        return btn;
    }

    private void doLogin(CabBookingApp app, Backend backend) {
        String uname = usernameField.getText().trim();
        String pwd = new String(passwordField.getPassword());

        if (uname.isEmpty() || pwd.isEmpty()) {
            JOptionPane.showMessageDialog(app.frame, "Please enter both username and password.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        User u = backend.login(uname, pwd);

        SwingUtilities.invokeLater(() -> {
            if (u != null) {
                app.currentUser = u;
                app.initializeMapComponents();
                JOptionPane.showMessageDialog(app.frame, "Welcome, " + u.getFullName() + "!", "Login Success", JOptionPane.INFORMATION_MESSAGE);
                app.mapPanel.resetTripDetails();
                app.layout.show(app.mainPanel, app.MAP);
            } else {
                JOptionPane.showMessageDialog(app.frame, "Invalid credentials. Please try again!", "Login Failed", JOptionPane.ERROR_MESSAGE);
                passwordField.setText("");
            }
        });
    }
}
