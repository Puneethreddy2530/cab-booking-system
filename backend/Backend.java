package backend;

import java.io.*;
import java.util.*;

public class Backend {
    // Filename for persistence (will be created in the project root)
    private static final String USER_DATA_FILE = "users.ser"; 

    private List<User> users = new ArrayList<>(); 
    private final List<Cab> cabs = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();

    public Backend() { 
        loadUsers(); // Try to load existing users on startup
        initSampleCabs(); 
    }

    private void initSampleCabs() {
        cabs.add(new Cab("C101", "Swift Dzire - ECONOMY", "Economy"));
        cabs.add(new Cab("C102", "Honda City - PREMIUM", "Premium"));
        cabs.add(new Cab("C103", "BMW 5 Series - LUXURY", "Luxury"));
        
        // Add sample user only if NO users were loaded from file
        if (users.isEmpty()) {
            // This user can be used for the first successful login
            users.add(new User("Test User", "test", "test@example.com", "Delhi", "pass", "9999999999", new Date()));
        }
    }

    // New: Method to save the user list to a file
    private void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USER_DATA_FILE))) {
            oos.writeObject(users);
            System.out.println("User data saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving user data: " + e.getMessage());
        }
    }

    // New: Method to load the user list from a file
    private void loadUsers() {
        File file = new File(USER_DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                @SuppressWarnings("unchecked") 
                List<User> loadedUsers = (List<User>) ois.readObject();
                users = loadedUsers; // Replace in-memory list with loaded list
                System.out.println("Successfully loaded " + users.size() + " users from file.");
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading user data. Data may be corrupted: " + e.getMessage());
            }
        } else {
            System.out.println("No existing user data found. Starting fresh.");
        }
    }

    // Modified: Save users immediately after a new user registers
    public void registerUser(User u) { 
        users.add(u); 
        saveUsers(); // Save the updated list to disk
    }

    // The rest of the methods (login, getCabs, etc.) remain the same
    public List<Cab> getCabs() { return Collections.unmodifiableList(cabs); }

    public boolean userExists(String username) {
        return users.stream().anyMatch(u -> u.getUsername().equalsIgnoreCase(username));
    }

    public User login(String username, String pwd) {
        return users.stream().filter(u -> u.getUsername().equalsIgnoreCase(username) && u.getPassword().equals(pwd))
                .findFirst().orElse(null);
    }

    public void addBooking(Booking b) { bookings.add(b); }

    public List<Booking> getBookingsForUser(String username) {
        List<Booking> out = new ArrayList<>();
        for (Booking b : bookings)
            if (b.getUsername().equalsIgnoreCase(username)) out.add(b);
        return out;
    }
}