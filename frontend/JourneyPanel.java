package frontend;

import backend.Booking;
import java.awt.*;
import java.text.SimpleDateFormat;
import javax.swing.*;

public class JourneyPanel extends JPanel {
    private JLabel idLabel, cabLabel, fromLabel, toLabel, timeLabel, statusLabel;
    private JLabel fareLabel, etaLabel;
    private JPanel card;

    public JourneyPanel(CabBookingApp app) {
        setLayout(new GridBagLayout());
        setOpaque(false);

        // Frosted glass card
        card = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(new Color(50, 20, 80, 45)); // Drop shadow
                g2d.fillRoundRect(8, 15, getWidth()-16, getHeight()-30, 40, 40);
                g2d.setColor(new Color(255,255,255,200)); // Frosted glass
                g2d.fillRoundRect(0,0,getWidth(),getHeight(),36,36);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(420, 360));
        card.setLayout(null);

        int y = 22, lh = 36;
        idLabel = addInfoLabel(card, "Booking ID: ", 34, y, 330, lh);
        y += lh;
        cabLabel = addInfoLabel(card, "Cab: ", 34, y, 330, lh);
        y += lh;
        fromLabel = addInfoLabel(card, "From: ", 34, y, 330, lh);
        y += lh;
        toLabel = addInfoLabel(card, "To: ", 34, y, 330, lh);
        y += lh;
        timeLabel = addInfoLabel(card, "Time: ", 34, y, 330, lh);
        y += lh;
        statusLabel = addInfoLabel(card, "Status: ", 34, y, 330, lh);

        // Prominent fare and ETA
        fareLabel = new JLabel("Fare: ₹ --");
        fareLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        fareLabel.setForeground(new Color(66, 37, 165));
        fareLabel.setHorizontalAlignment(JLabel.LEFT);
        fareLabel.setBounds(34, y+24, 200, 44);
        card.add(fareLabel);

        etaLabel = new JLabel("ETA: -- mins");
        etaLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        etaLabel.setForeground(new Color(20, 120, 229));
        etaLabel.setHorizontalAlignment(JLabel.RIGHT);
        etaLabel.setBounds(230, y+28, 150, 38);
        card.add(etaLabel);

        // Buttons row
        JButton backBtn = roundedButton("Back to Map", new Color(220,220,230), new Color(64,0,153));
        backBtn.setBounds(52, y+80, 140, 38);

        JButton finishBtn = roundedButton("Finish", new Color(255,255,255), new Color(41, 142, 219));
        finishBtn.setBounds(222, y+80, 140, 38);

        card.add(backBtn);
        card.add(finishBtn);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx=0; gbc.gridy=0; gbc.anchor=GridBagConstraints.CENTER;
        add(card, gbc);

        backBtn.addActionListener(e -> app.show(app.MAP));
        finishBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(app.frame, "Booking Completed!");
            if(app.mapPanel!=null) app.mapPanel.resetTripDetails();
            app.show(app.MAP);
        });
    }

    private JLabel addInfoLabel(JPanel parent, String prefix, int x, int y, int w, int h) {
        JLabel label = new JLabel(prefix);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setForeground(new Color(65,65,80));
        label.setBounds(x, y, w, h);
        parent.add(label);
        return label;
    }

    private JButton roundedButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setForeground(fg);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(fg, 2, true),
            BorderFactory.createEmptyBorder(8, 18, 8, 18))
        );
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // Indigo gradient background
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        Color top = new Color(76, 41, 130);
        Color bottom = new Color(133, 98, 185);
        GradientPaint gp = new GradientPaint(0, 0, top, 0, getHeight(), bottom);
        g2d.setPaint(gp);
        g2d.fillRect(0,0,getWidth(),getHeight());
        g2d.dispose();
    }

    public void setBooking(Booking b) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm");
        idLabel.setText("Booking ID: " + b.getBookingId());
        cabLabel.setText("Cab: " + b.getCab().getDisplayName());
        fromLabel.setText("From: " + b.getSource());
        toLabel.setText("To: " + b.getDestination());
        timeLabel.setText("Time: " + sdf.format(b.getBookingTime()));
        statusLabel.setText("Status: Confirmed ✅");
        fareLabel.setText("Fare: ₹" + String.format("%.2f", b.getFare()));
        etaLabel.setText("ETA: " + b.getEtaMinutes() + " mins");
    }
}
