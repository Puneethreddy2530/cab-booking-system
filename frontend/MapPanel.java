package frontend;

import backend.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.swing.*;

public class MapPanel extends JPanel {
    
    private JButton srcButton;
    private JButton dstButton;
    private String selectedSrc = "Your Location";
    private String selectedDst = "Destination";
    
    private JList<Cab> cabList;
    private DefaultListModel<Cab> model = new DefaultListModel<>();
    private MapCanvas canvas;
    private Backend backend;
    
    private final String DEFAULT_SOURCE = "Your Location";
    private final String DEFAULT_DESTINATION = "Destination";

    // Hardcoded list of destinations for selection logic
    private final String[] ALL_DESTINATIONS = {
        "SRM University", DEFAULT_SOURCE, DEFAULT_DESTINATION, "Gudvancheri", "Vandalur", "Tambram", 
        "Tambram Sanatorium", "Chromepet", "Saidapet", "Pallavaram", "Tirusulam", 
        "Meenambakkam", "St. Thomas Mount", "Guindy", "Mambalam", "Kodambakkam", 
        "Velachery", "Chennai Egmore", "Chennai Park", "Chennai Central", "Perambur", 
        "Thiruvallur", "Arakkonam", "Gummidipundi", "Chennai Beach", "Besant Nagar", 
        "Kovalam", "Pondicherry"
    };

    // Indigo color theme
    private final Color INDIGO_DARK = new Color(75, 0, 130); // #4B0082
    private final Color INDIGO_MEDIUM = new Color(106, 90, 205); // #6A5ACD
    private final Color INDIGO_LIGHT = new Color(138, 43, 226); // #8A2BE2

    // Map data for dynamic calculations and drawing
    private static final Map<String, Double> LOCATION_DISTANCES = new HashMap<>();
    private static final Map<String, Point> LOCATION_COORDINATES = new HashMap<>();
    
    static {
        // [Distances Setup]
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
        
        // [Coordinates Setup]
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

    public MapPanel(CabBookingApp app, Backend backend) {
        this.backend = backend;
        setLayout(new BorderLayout());
        setBackground(INDIGO_DARK);
        
        JPanel top = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        top.setBackground(INDIGO_MEDIUM);
        
        JButton logout = new JButton("Logout");
        logout.setBackground(Color.WHITE); // Improved contrast: white background
        logout.setForeground(INDIGO_DARK); // Indigo text for visibility
        logout.setFont(new Font("Arial", Font.BOLD, 12));
        top.add(logout);
        add(top, BorderLayout.NORTH);

        JPanel left = new JPanel(new BorderLayout());
        left.setBackground(INDIGO_DARK);
        
        // Custom heading panel with rounded corners
        RoundedPanel headingPanel = new RoundedPanel();
        headingPanel.setLayout(new BorderLayout());
        headingPanel.setBackground(INDIGO_MEDIUM);
        JLabel headingLabel = new JLabel("Enter Trip Details", JLabel.CENTER);
        headingLabel.setForeground(Color.WHITE);
        headingLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headingPanel.add(headingLabel, BorderLayout.CENTER);
        
        JPanel form = new JPanel(new GridLayout(3, 2, 6, 6));
        form.setBackground(INDIGO_MEDIUM);
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Replace combo boxes with buttons
        srcButton = new JButton(DEFAULT_SOURCE);
        srcButton.setBackground(Color.WHITE); // Improved contrast
        srcButton.setForeground(INDIGO_DARK);
        srcButton.setFont(new Font("Arial", Font.BOLD, 12));
        dstButton = new JButton(DEFAULT_DESTINATION);
        dstButton.setBackground(Color.WHITE); // Improved contrast
        dstButton.setForeground(INDIGO_DARK);
        dstButton.setFont(new Font("Arial", Font.BOLD, 12));
        
        JButton show = new JButton("Show Path");
        show.setBackground(Color.WHITE); // Improved contrast
        show.setForeground(INDIGO_DARK);
        show.setFont(new Font("Arial", Font.BOLD, 12));
        
        form.add(new JLabel("Source:"));
        form.add(srcButton);
        form.add(new JLabel("Destination:"));
        form.add(dstButton);
        form.add(show);
        
        JPanel formContainer = new JPanel(new BorderLayout());
        formContainer.setBackground(INDIGO_DARK);
        formContainer.add(headingPanel, BorderLayout.NORTH);
        formContainer.add(form, BorderLayout.CENTER);
        left.add(formContainer, BorderLayout.NORTH);

        // Cab list with custom renderer for emojis and sorting, made bigger
        cabList = new JList<>(model);
        cabList.setCellRenderer(new CabListCellRenderer());
        cabList.setBackground(INDIGO_LIGHT);
        cabList.setForeground(Color.WHITE);
        JScrollPane cabScrollPane = new JScrollPane(cabList);
        cabScrollPane.setPreferredSize(new Dimension(250, 400)); // Made bigger
        left.add(cabScrollPane, BorderLayout.CENTER);
        
        JButton book = new JButton("Book Selected Cab");
        book.setBackground(Color.WHITE); // Improved contrast
        book.setForeground(INDIGO_DARK);
        book.setFont(new Font("Arial", Font.BOLD, 12));
        left.add(book, BorderLayout.SOUTH);
        add(left, BorderLayout.WEST);

        canvas = new MapCanvas();
        canvas.setBackground(INDIGO_DARK);
        add(canvas, BorderLayout.CENTER);

        // Sort and add cabs with emojis
        List<Cab> sortedCabs = new ArrayList<>(backend.getCabs());
        sortedCabs.sort(Comparator.comparing(Cab::getCategory).thenComparing(Cab::getId));
        sortedCabs.forEach(model::addElement);
        
        resetTripDetails();

        // Action listeners for buttons
        srcButton.addActionListener(e -> openSelectionDialog("Select Source", selectedSrc, loc -> selectedSrc = loc, srcButton));
        dstButton.addActionListener(e -> openSelectionDialog("Select Destination", selectedDst, loc -> selectedDst = loc, dstButton));
        
        show.addActionListener(e -> {
            if (selectedSrc.equals(DEFAULT_SOURCE) || selectedDst.equals(DEFAULT_DESTINATION)) {
                JOptionPane.showMessageDialog(app.frame, "Please select valid source and destination!");
                return;
            }
            canvas.showPath(selectedSrc, selectedDst);
        });

        book.addActionListener(e -> {
            Cab c = cabList.getSelectedValue();
            if (c == null) {
                JOptionPane.showMessageDialog(app.frame, "Select a cab first!");
                return;
            }
            if (selectedSrc.equals(DEFAULT_SOURCE) || selectedDst.equals(DEFAULT_DESTINATION)) {
                JOptionPane.showMessageDialog(app.frame, "Please select valid source and destination!");
                return;
            }

            double fare = estimateFare(c, selectedSrc, selectedDst);
            int eta = estimateETA(selectedSrc, selectedDst);
            
            Booking b = new Booking(app.currentUser.getUsername(), c.getId(),
                    selectedSrc, selectedDst, new Date(), fare, eta, c);
            
            backend.addBooking(b);
            app.journeyPanel.setBooking(b);
            app.show(app.JOURNEY);
        });

        logout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(app.frame, "Are you sure you want to exit the application?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }
    
    private void openSelectionDialog(String title, String current, java.util.function.Consumer<String> setter, JButton button) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), title, true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(300, 400);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(INDIGO_MEDIUM);
        
        JList<String> list = new JList<>(ALL_DESTINATIONS);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setSelectedValue(current, true);
        list.setBackground(INDIGO_LIGHT);
        list.setForeground(Color.WHITE);
        
        JButton selectButton = new JButton("Select");
        selectButton.setBackground(Color.WHITE); // Improved contrast
        selectButton.setForeground(INDIGO_DARK);
        selectButton.setFont(new Font("Arial", Font.BOLD, 12));
        selectButton.addActionListener(e -> {
            String selected = list.getSelectedValue();
            if (selected != null) {
                setter.accept(selected);
                button.setText(selected);
            }
            dialog.dispose();
        });
        
        dialog.add(new JScrollPane(list), BorderLayout.CENTER);
        dialog.add(selectButton, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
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
        int eta = baseTime + new Random().nextInt(5);
        
        if (eta < 5) return 5;
        return eta;
    }
    
    public void refreshCabs() {
        if (model.isEmpty()) {
            List<Cab> sortedCabs = new ArrayList<>(backend.getCabs());
            sortedCabs.sort(Comparator.comparing(Cab::getCategory).thenComparing(Cab::getId));
            sortedCabs.forEach(model::addElement);
        }
    }
    
    public void resetTripDetails() {
        SwingUtilities.invokeLater(() -> {
            selectedSrc = DEFAULT_SOURCE;
            selectedDst = DEFAULT_DESTINATION;
            srcButton.setText(DEFAULT_SOURCE);
            dstButton.setText(DEFAULT_DESTINATION);
            canvas.showPath("", "");
            cabList.clearSelection();
        });
    }
    
    // Custom panel with rounded corners
    private static class RoundedPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            g2.dispose();
        }
    }
    
    // Custom cell renderer for cab list with emojis, made bigger
    private class CabListCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            Cab cab = (Cab) value;
            String emoji = switch (cab.getCategory()) {
                case "Luxury" -> "🚗";
                case "Premium" -> "🚙";
                default -> "🚐";
            };
            setText(emoji + " " + cab.getId() + " - " + cab.getCategory());
            setFont(new Font("Arial", Font.BOLD, 16)); // Made bigger font
            setBackground(isSelected ? INDIGO_DARK : INDIGO_LIGHT);
            setForeground(Color.WHITE);
            return this;
        }
    }
}