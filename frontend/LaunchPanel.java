package frontend;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.Border;

public class LaunchPanel extends JPanel {
    private Image cabImage;
    private CabBookingApp app;
    private JButton getStartedBtn;

    public LaunchPanel(CabBookingApp app) {
        this.app = app;
        setLayout(new GridBagLayout());
        setOpaque(true);

        // Load cab image once
        try {
            cabImage = ImageIO.read(getClass().getResource("/quickcabz_nyc.png"));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Failed to load cab image: " + e);
            cabImage = null;
        }

        // Panel for overlay text and button
        JPanel overlay = new JPanel();
        overlay.setOpaque(false);
        overlay.setLayout(new BoxLayout(overlay, BoxLayout.Y_AXIS));
        overlay.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Modern title with emojis
        JLabel title = new JLabel("🚕 Cool Cab Services 🚕");
        title.setFont(new Font("Segoe UI", Font.BOLD, 42));
        title.setForeground(new Color(255, 255, 255, 250));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Subtitle with emojis
        JLabel subtitle = new JLabel("🌟 Online Cab Booking System 🌟");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        subtitle.setForeground(new Color(230, 230, 255, 220));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Modern "Get Started" button with emojis and styling
        getStartedBtn = new JButton("🚀 Get Started 🚀");
        getStartedBtn.setFont(new Font("Segoe UI", Font.BOLD, 22));
        getStartedBtn.setForeground(Color.WHITE);
        getStartedBtn.setBackground(new Color(138, 43, 226)); // Indigo
        getStartedBtn.setFocusPainted(false);
        getStartedBtn.setBorder(new RoundedBorder(25, Color.WHITE)); // Rounded border
        getStartedBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        getStartedBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        getStartedBtn.setMaximumSize(new Dimension(250, 60));
        getStartedBtn.setPreferredSize(new Dimension(250, 60));
        getStartedBtn.setOpaque(true);

        // Hover effect for modern feel
        getStartedBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                getStartedBtn.setBackground(new Color(106, 90, 205)); // Lighter indigo
                getStartedBtn.setForeground(Color.YELLOW);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                getStartedBtn.setBackground(new Color(138, 43, 226));
                getStartedBtn.setForeground(Color.WHITE);
            }
        });

        getStartedBtn.addActionListener(e -> app.show(app.LOGIN));

        // Add floating emojis around the button for fun
        JPanel emojiPanel = new JPanel();
        emojiPanel.setOpaque(false);
        emojiPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        emojiPanel.add(new JLabel("🗺️"));
        emojiPanel.add(new JLabel("⏱️"));
        emojiPanel.add(new JLabel("💼"));
        emojiPanel.add(new JLabel("🚗"));
        emojiPanel.add(new JLabel("⭐"));

        overlay.add(title);
        overlay.add(Box.createRigidArea(new Dimension(0, 15)));
        overlay.add(subtitle);
        overlay.add(Box.createRigidArea(new Dimension(0, 40)));
        overlay.add(emojiPanel);
        overlay.add(Box.createRigidArea(new Dimension(0, 20)));
        overlay.add(getStartedBtn);

        add(overlay);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (cabImage != null) {
            // Draw the cab image scaled to fill panel with modern scaling
            int w = getWidth();
            int h = getHeight();

            // Calculate scale to preserve aspect ratio
            double scale = Math.min((double) w / cabImage.getWidth(this), (double) h / cabImage.getHeight(this));
            int iw = (int)(cabImage.getWidth(this) * scale);
            int ih = (int)(cabImage.getHeight(this) * scale);

            int x = (w - iw) / 2;
            int y = (h - ih) / 2;

            g2d.drawImage(cabImage, x, y, iw, ih, this);

            // Modern overlay with gradient for text readability and depth
            Color top = new Color(0, 0, 30, 150);
            Color bottom = new Color(138, 43, 226, 100);
            g2d.setPaint(new GradientPaint(0, 0, top, 0, h, bottom));
            g2d.fillRect(0, 0, w, h);
        } else {
            // Fallback to stunning indigo gradient background with modern effects
            Color top = new Color(76, 41, 130);
            Color bottom = new Color(133, 98, 185);
            g2d.setPaint(new GradientPaint(0, 0, top, 0, getHeight(), bottom));
            g2d.fillRect(0, 0, getWidth(), getHeight());

            // Add subtle pattern for modernity
            g2d.setColor(new Color(255, 255, 255, 50));
            for (int i = 0; i < getWidth(); i += 50) {
                g2d.drawLine(i, 0, i, getHeight());
            }
            for (int i = 0; i < getHeight(); i += 50) {
                g2d.drawLine(0, i, getWidth(), i);
            }
        }
        g2d.dispose();
    }

    // Custom rounded border for modern button
    private static class RoundedBorder implements Border {
        private int radius;
        private Color color;

        public RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(color);
            g2d.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2d.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius / 2, radius / 2, radius / 2, radius / 2);
        }

        @Override
        public boolean isBorderOpaque() {
            return false;
        }
    }
}
