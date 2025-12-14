package frontend;

import backend.*;
import java.awt.*;
import java.util.Date;
import javax.swing.*;

public class RegisterPanel extends JPanel {
    public RegisterPanel(CabBookingApp app, Backend backend) {
        setLayout(new GridBagLayout());
        setOpaque(false);

        JPanel card = new JPanel(new GridBagLayout()) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(50, 20, 80, 45)); // Drop shadow
                g2d.fillRoundRect(6, 12, getWidth()-12, getHeight()-24, 38, 38);
                g2d.setColor(new Color(255,255,255,195)); // Frosted glass
                g2d.fillRoundRect(0,0,getWidth(),getHeight(),36,36);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(420, 390));
        card.setBorder(BorderFactory.createEmptyBorder(36, 32, 36, 32));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 11, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel header = new JLabel("Create Account", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.setForeground(new Color(93, 51, 180)); // Indigo shade
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(header, gbc);

        JTextField fullName = fancyTextField(20);
        JTextField username = fancyTextField(20);
        JPasswordField password = fancyPasswordField(20);
        JTextField email = fancyTextField(20);
        JTextField phone = fancyTextField(20);
        JTextField location = fancyTextField(20);
        JSpinner dob = new JSpinner(new SpinnerDateModel());
        dob.setEditor(new JSpinner.DateEditor(dob, "dd-MM-yyyy"));
        ((JSpinner.DefaultEditor)dob.getEditor()).getTextField().setFont(new Font("Segoe UI", Font.PLAIN, 16));
        ((JSpinner.DefaultEditor)dob.getEditor()).getTextField().setBackground(new Color(243, 241, 250));
        ((JSpinner.DefaultEditor)dob.getEditor()).getTextField().setBorder(BorderFactory.createLineBorder(new Color(183, 161, 210), 1));

        String[] labels = {"Full Name", "Username", "Password", "Email", "Phone", "Location", "DOB"};
        Component[] fields = { fullName, username, password, email, phone, location, dob };

        gbc.gridwidth = 1;
        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i + 1;
            card.add(formLabel(labels[i]), gbc);
            gbc.gridx = 1;
            card.add(fields[i], gbc);
        }

        // Buttons row
        gbc.gridy = labels.length + 1;
        gbc.gridx = 0;
        JButton backBtn = whiteButton("Back");
        card.add(backBtn, gbc);
        gbc.gridx = 1;
        JButton registerBtn = whiteButton("Register");
        card.add(registerBtn, gbc);

        add(card, new GridBagConstraints());

        backBtn.addActionListener(e -> app.show(app.LOGIN));

        registerBtn.addActionListener(e -> {
            if (username.getText().trim().isEmpty() || new String(password.getPassword()).isEmpty()) {
                JOptionPane.showMessageDialog(app.getFrame(), "Username & Password required!");
                return;
            }
            if (backend.userExists(username.getText())) {
                JOptionPane.showMessageDialog(app.getFrame(), "Username already taken!");
                return;
            }
            backend.registerUser(new User(fullName.getText(), username.getText(),
                email.getText(), location.getText(),
                new String(password.getPassword()), phone.getText(),
                (Date) dob.getValue()));
            JOptionPane.showMessageDialog(app.getFrame(), "Registration successful!");
            app.show(app.LOGIN);
        });
    }

    // Indigo gradient background
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        Color top = new Color(76, 41, 130);     // dark indigo
        Color bottom = new Color(133, 98, 185); // lighter indigo
        GradientPaint gp = new GradientPaint(0, 0, top, 0, getHeight(), bottom);
        g2d.setPaint(gp);
        g2d.fillRect(0,0,getWidth(),getHeight());
        g2d.dispose();
    }

    private JLabel formLabel(String text) {
        JLabel lbl = new JLabel(text + ":");
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lbl.setForeground(new Color(62, 62, 92));
        return lbl;
    }

    private JTextField fancyTextField(int columns) {
        JTextField field = new JTextField(columns);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(183,161,210), 1),
            BorderFactory.createEmptyBorder(7, 10, 7, 10)));
        field.setBackground(new Color(243,241,250));
        return field;
    }

    private JPasswordField fancyPasswordField(int columns) {
        JPasswordField field = new JPasswordField(columns);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(183,161,210), 1),
            BorderFactory.createEmptyBorder(7, 10, 7, 10)));
        field.setBackground(new Color(243,241,250));
        return field;
    }

    // Flat white button with black text, rounded corners
    private JButton whiteButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btn.setForeground(Color.BLACK);
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(183,161,210), 2),
            BorderFactory.createEmptyBorder(8, 24, 8, 24)
        ));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(130,38));
        return btn;
    }
}
