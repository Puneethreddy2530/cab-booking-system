package backend;

import java.io.*;
import java.util.*;

public class PrintUsers {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        String path = (args.length > 0) ? args[0] : "users.ser";
        File f = new File(path);
        if (!f.exists()) {
            System.out.println("No users.ser found at: " + f.getAbsolutePath());
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            List<User> users = (List<User>) ois.readObject();
            System.out.println("Found " + users.size() + " users:");
            for (User u : users) {
                String legacy = (u.getPassword() != null) ? "(LEGACY plaintext)" : "";
                String hashedPresent = (u.getPassword() == null) ? "[hashed]" : "";
                System.out.println("username: " + u.getUsername() + "  |  name: " + u.getFullName() + "  |  " + hashedPresent + legacy);
            }
        } catch (Exception e) {
            System.err.println("Error reading users: " + e);
            e.printStackTrace();
        }
    }
}
