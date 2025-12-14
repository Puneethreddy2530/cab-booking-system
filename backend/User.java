package backend;

import java.io.Serializable; // *** NEW IMPORT ***
import java.util.Date;

// *** IMPLEMENTS SERIALIZABLE ***
public class User implements Serializable { 
    // Added a serialVersionUID for better serialization practice
    private static final long serialVersionUID = 1L; 
    
    private final String fullName, username, email, location, password, phone;
    private final Date dob;

    public User(String fullName, String username, String email, String location,
                String password, String phone, Date dob) {
        this.fullName = fullName;
        this.username = username;
        this.email = email;
        this.location = location;
        this.password = password;
        this.phone = phone;
        this.dob = dob;
    }

    public String getFullName() { return fullName; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getLocation() { return location; }
    public String getPassword() { return password; }
    public String getPhone() { return phone; }
    public Date getDob() { return dob; }
}