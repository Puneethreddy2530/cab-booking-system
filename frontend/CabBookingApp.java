package frontend;

import backend.*;
import java.awt.*;
import javax.swing.*;

public class CabBookingApp {
    
    // PUBLIC ACCESS
    public JFrame frame;
    public CardLayout layout;
    public JPanel mainPanel;
    public Backend backend = new Backend();
    public User currentUser;

    // IMPORTANT CHANGE: These are initialized to null and added later
    public MapPanel mapPanel;
    public JourneyPanel journeyPanel;

    // Constants for CardLayout navigation
    public final String LAUNCH = "launch";
    public final String LOGIN = "login";
    public final String REGISTER = "register";
    public final String MAP = "map"; 
    public final String JOURNEY = "journey";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CabBookingApp().start());
    }

    public void start() {
        frame = new JFrame("Cab Booking System");
        layout = new CardLayout();
        mainPanel = new JPanel(layout);

        // ONLY initialize fast, simple panels here.
        mainPanel.add(new LaunchPanel(this), LAUNCH);
        mainPanel.add(new LoginPanel(this, backend), LOGIN);
        mainPanel.add(new RegisterPanel(this, backend), REGISTER); 

        // DO NOT initialize mapPanel or journeyPanel here.

        frame.add(mainPanel);
        frame.setSize(900, 600);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        layout.show(mainPanel, LAUNCH);
        
        // Timer runs once, transitions to login, and stops
        Timer splashTimer = new Timer(1000, e -> {
            layout.show(mainPanel, LOGIN);
            ((Timer)e.getSource()).stop(); 
        });
        splashTimer.setRepeats(false); 
        splashTimer.start();
    }

    // NEW METHOD: Initializes and adds the map/journey panels only when first accessed.
    // This MUST be called before accessing mapPanel or journeyPanel directly.
    public void initializeMapComponents() {
        if (mapPanel == null) {
            // Initialization of the slow panels happens here, off the main startup path.
            mapPanel = new MapPanel(this, backend); 
            mainPanel.add(mapPanel, MAP);
        }
        if (journeyPanel == null) {
            journeyPanel = new JourneyPanel(this);
            mainPanel.add(journeyPanel, JOURNEY);
        }
    }


    public void show(String name) { 
        // Ensure map components exist before attempting to show them
        if (name.equals(MAP) || name.equals(JOURNEY)) {
            initializeMapComponents();
        }
        layout.show(mainPanel, name); 
    }
    
    public JFrame getFrame() { return frame; }
    public void setUser(User u) { currentUser = u; }
    public User getUser() { return currentUser; }
    
    // FIX: Ensure panel is initialized before returning
    public JourneyPanel getJourneyPanel() { 
        initializeMapComponents();
        return journeyPanel; 
    }
}