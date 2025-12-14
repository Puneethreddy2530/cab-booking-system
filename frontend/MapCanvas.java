package frontend;

import backend.Cab;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;

public class MapCanvas extends JPanel {
    private String src, dst;
    private boolean path = false;
    private boolean booked = false; // Flag to start animation after booking
    private Random rnd = new Random();
    private Timer animationTimer;
    private double animationProgress = 0.0; // 0.0 to 1.0 for easing
    private List<Point2D.Double> particleTrail = new ArrayList<>(); // For trail effect

    // Map to store simulated distance (in km) from a fixed starting point
    private static final Map<String, Double> LOCATION_DISTANCES = new HashMap<>();
    
    // Map to store simulated screen coordinates for drawing (X, Y)
    private static final Map<String, Point> LOCATION_COORDINATES = new HashMap<>();
    
    static {
        // Simulated Distances (for ETA/Fare)
        LOCATION_DISTANCES.put("SRM University", 0.0);
        LOCATION_DISTANCES.put("Your Location", 0.0);
        LOCATION_DISTANCES.put("Gudvancheri", 5.0);
        LOCATION_DISTANCES.put("Vandalur", 15.0);
        LOCATION_DISTANCES.put("Tambram", 25.0);
        LOCATION_DISTANCES.put("Chennai Central", 60.0);
        LOCATION_DISTANCES.put("Pondicherry", 150.0);
        LOCATION_DISTANCES.put("Tambram Sanatorium", 28.0);
        LOCATION_DISTANCES.put("Chromepet", 35.0);
        LOCATION_DISTANCES.put("Saidapet", 45.0);
        LOCATION_DISTANCES.put("Pallavaram", 48.0);
        LOCATION_DISTANCES.put("Tirusulam", 50.0);
        LOCATION_DISTANCES.put("Meenambakkam", 52.0);
        LOCATION_DISTANCES.put("St. Thomas Mount", 55.0);
        LOCATION_DISTANCES.put("Guindy", 58.0);
        LOCATION_DISTANCES.put("Mambalam", 62.0);
        LOCATION_DISTANCES.put("Kodambakkam", 65.0);
        LOCATION_DISTANCES.put("Velachery", 55.0);
        LOCATION_DISTANCES.put("Chennai Egmore", 65.0);
        LOCATION_DISTANCES.put("Chennai Park", 68.0);
        LOCATION_DISTANCES.put("Perambur", 70.0);
        LOCATION_DISTANCES.put("Thiruvallur", 90.0);
        LOCATION_DISTANCES.put("Arakkonam", 110.0);
        LOCATION_DISTANCES.put("Gummidipundi", 120.0);
        LOCATION_DISTANCES.put("Chennai Beach", 65.0);
        LOCATION_DISTANCES.put("Besant Nagar", 75.0);
        LOCATION_DISTANCES.put("Kovalam", 80.0);
        
        // Simulated Coordinates (spread across 400x400 map)
        LOCATION_COORDINATES.put("SRM University", new Point(50, 350));
        LOCATION_COORDINATES.put("Your Location", new Point(50, 350));
        LOCATION_COORDINATES.put("Gudvancheri", new Point(70, 320));
        LOCATION_COORDINATES.put("Vandalur", new Point(90, 280));
        LOCATION_COORDINATES.put("Tambram", new Point(120, 250));
        LOCATION_COORDINATES.put("Chennai Central", new Point(350, 50));
        LOCATION_COORDINATES.put("Pondicherry", new Point(380, 380));
        LOCATION_COORDINATES.put("Tambram Sanatorium", new Point(130, 240));
        LOCATION_COORDINATES.put("Chromepet", new Point(150, 220));
        LOCATION_COORDINATES.put("Saidapet", new Point(180, 180));
        LOCATION_COORDINATES.put("Pallavaram", new Point(200, 160));
        LOCATION_COORDINATES.put("Tirusulam", new Point(220, 140));
        LOCATION_COORDINATES.put("Meenambakkam", new Point(240, 120));
        LOCATION_COORDINATES.put("St. Thomas Mount", new Point(260, 100));
        LOCATION_COORDINATES.put("Guindy", new Point(280, 80));
        LOCATION_COORDINATES.put("Mambalam", new Point(300, 60));
        LOCATION_COORDINATES.put("Kodambakkam", new Point(320, 40));
        LOCATION_COORDINATES.put("Velachery", new Point(250, 200));
        LOCATION_COORDINATES.put("Chennai Egmore", new Point(340, 70));
        LOCATION_COORDINATES.put("Chennai Park", new Point(350, 60));
        LOCATION_COORDINATES.put("Perambur", new Point(360, 40));
        LOCATION_COORDINATES.put("Thiruvallur", new Point(20, 100));
        LOCATION_COORDINATES.put("Arakkonam", new Point(10, 50));
        LOCATION_COORDINATES.put("Gummidipundi", new Point(30, 20));
        LOCATION_COORDINATES.put("Chennai Beach", new Point(370, 70));
        LOCATION_COORDINATES.put("Besant Nagar", new Point(300, 180));
        LOCATION_COORDINATES.put("Kovalam", new Point(100, 380));
    }

    public MapCanvas() {
        setPreferredSize(new Dimension(400, 400));
        setBackground(new Color(240, 248, 255)); // Light blue for map-like feel
        
        // Animation timer for smooth cab movement (60 FPS)
        animationTimer = new Timer(16, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (booked && animationProgress < 1.0) {
                    animationProgress += 0.01; // Slow, smooth increment
                    if (animationProgress > 1.0) animationProgress = 1.0;
                    // Add particle trail
                    Point2D.Double currentPos = getCurrentCabPosition();
                    particleTrail.add(new Point2D.Double(currentPos.x, currentPos.y));
                    if (particleTrail.size() > 20) particleTrail.remove(0); // Limit trail
                    repaint();
                }
            }
        });
        animationTimer.start();
    }

    public void showPath(String s, String d) {
        src = s;
        dst = d;
        path = true;
        booked = false; // Reset booking
        animationProgress = 0.0;
        particleTrail.clear();
        repaint();
    }

    // Public method to trigger booking animation (call from MapPanel after booking)
    public void setBooked(boolean isBooked) {
        this.booked = isBooked;
        if (isBooked) {
            animationProgress = 0.0; // Start animation
        }
    }

    // ETA/Fare logic (unchanged)
    public double estimateFare(Cab c, String source, String destination) {
        double srcDist = LOCATION_DISTANCES.getOrDefault(source, 50.0);
        double dstDist = LOCATION_DISTANCES.getOrDefault(destination, 50.0);
        double travelDistance = Math.abs(dstDist - srcDist);
        if (travelDistance < 1.0) travelDistance = 1.0;
        double basePrice = (travelDistance * 15.0) + 50.0;
        
        double multiplier = switch (c.getCategory()) {
            case "Luxury" -> 2.0;
            case "Premium" -> 1.5;
            default -> 1.0;
        };
        return basePrice * multiplier;
    }

    public int estimateETA(String source, String destination) {
        double srcDist = LOCATION_DISTANCES.getOrDefault(source, 50.0);
        double dstDist = LOCATION_DISTANCES.getOrDefault(destination, 50.0);
        double travelDistance = Math.abs(dstDist - srcDist);
        if (travelDistance < 1.0) travelDistance = 1.0;
        int baseTime = (int) (travelDistance * 1.5);
        int eta = baseTime + rnd.nextInt(5);
        if (eta < 5) return 5;
        return eta;
    }

    // Get current cab position for animation
    private Point2D.Double getCurrentCabPosition() {
        if (!path || src == null || dst == null) return new Point2D.Double(50, 350);
        Point srcPoint = LOCATION_COORDINATES.getOrDefault(src, new Point(50, 350));
        Point dstPoint = LOCATION_COORDINATES.getOrDefault(dst, new Point(350, 50));
        double easedProgress = 1 - Math.pow(1 - animationProgress, 3); // Cubic easing for smooth start/end
        double x = srcPoint.x + (dstPoint.x - srcPoint.x) * easedProgress;
        double y = srcPoint.y + (dstPoint.y - srcPoint.y) * easedProgress;
        return new Point2D.Double(x, y);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        // Draw realistic grid background
        drawGrid(g2);

        if (path && src != null && dst != null && !src.isEmpty() && !dst.isEmpty()) {
            Point srcPoint = LOCATION_COORDINATES.getOrDefault(src, new Point(50, 350));
            Point dstPoint = LOCATION_COORDINATES.getOrDefault(dst, new Point(350, 50));

            // Draw glowing route line with gradient
            drawGlowingRoute(g2, srcPoint, dstPoint);

            // Draw destination marker with glow
            drawMarker(g2, dstPoint, Color.RED, "DST: " + dst);

            // Draw source marker with glow
            drawMarker(g2, srcPoint, Color.BLUE, "SRC: " + src);

            // Draw animated cab with bounce and trail
            Point2D.Double cabPos = getCurrentCabPosition();
            drawAnimatedCab(g2, cabPos);

            // Draw particle trail
            drawParticleTrail(g2);

            // Display static ETA prominently
            int eta = estimateETA(src, dst);
            drawETA(g2, eta);

        } else {
            // Default attention-grabbing message with gradient
            GradientPaint gp = new GradientPaint(0, 0, Color.CYAN, 0, getHeight(), Color.BLUE);
            g2.setPaint(gp);
            g2.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics fm = g2.getFontMetrics();
            String msg = "Select Source & Destination to Ignite the Journey!";
            int x = (getWidth() - fm.stringWidth(msg)) / 2;
            int y = getHeight() / 2;
            g2.drawString(msg, x, y);
        }
    }

    private void drawGrid(Graphics2D g2) {
        g2.setColor(new Color(200, 200, 200, 100)); // Subtle grid lines
        int gridSize = 20;
        for (int x = 0; x < getWidth(); x += gridSize) {
            g2.drawLine(x, 0, x, getHeight());
        }
        for (int y = 0; y < getHeight(); y += gridSize) {
            g2.drawLine(0, y, getWidth(), y);
        }
    }

    private void drawGlowingRoute(Graphics2D g2, Point src, Point dst) {
        // Outer glow
        g2.setColor(new Color(0, 255, 0, 100));
        g2.setStroke(new BasicStroke(8, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine(src.x, src.y, dst.x, dst.y);
        // Inner line
        g2.setColor(Color.GREEN);
        g2.setStroke(new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine(src.x, src.y, dst.x, dst.y);
    }

    private void drawMarker(Graphics2D g2, Point point, Color color, String label) {
        // Glow effect
        g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 150));
        g2.fillOval(point.x - 10, point.y - 10, 20, 20);
        g2.setColor(color);
        g2.fillOval(point.x - 5, point.y - 5, 10, 10);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 12));
        g2.drawString(label, point.x + 10, point.y);
    }

    private void drawAnimatedCab(Graphics2D g2, Point2D.Double pos) {
        // Cab body with 3D effect
        g2.setColor(Color.YELLOW);
        g2.fillRoundRect((int)pos.x - 15, (int)pos.y - 8, 30, 16, 5, 5);
        g2.setColor(Color.BLACK);
        g2.drawRoundRect((int)pos.x - 15, (int)pos.y - 8, 30, 16, 5, 5);
        // Wheels with rotation illusion
        g2.setColor(Color.GRAY);
        g2.fillOval((int)pos.x - 12, (int)pos.y + 4, 6, 6);
        g2.fillOval((int)pos.x + 6, (int)pos.y + 4, 6, 6);
        // Bounce effect
        double bounce = Math.sin(animationProgress * Math.PI * 4) * 2;
        g2.setColor(Color.ORANGE);
        g2.fillOval((int)pos.x - 3, (int)(pos.y - 12 + bounce), 6, 6);
    }

    private void drawParticleTrail(Graphics2D g2) {
        g2.setColor(new Color(255, 255, 0, 150));
        for (int i = 0; i < particleTrail.size(); i++) {
            Point2D.Double p = particleTrail.get(i);
            int alpha = (int) (255 * (i / (double) particleTrail.size()));
            g2.setColor(new Color(255, 255, 0, alpha));
            g2.fillOval((int)p.x - 2, (int)p.y - 2, 4, 4);
        }
    }

    private void drawETA(Graphics2D g2, int eta) {
        g2.setColor(new Color(0, 0, 0, 200));
        g2.fillRoundRect(10, 10, 120, 40, 10, 10);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("ETA: " + eta + " min", 20, 35);
    }
}
