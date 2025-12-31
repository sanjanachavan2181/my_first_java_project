import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class UserManager {
    private Map<String, User> users = new HashMap<>();

    public UserManager() {
        // Predefined users
        addUser("admin", "add@2181", "ADMIN");
        addUser("sanjana", "123456", "USER");
    }

    public void addUser(String username, String password, String role) {
        String hashed = hashPassword(password);
        users.put(username, new User(username, hashed, role));
    }

    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getHashedPassword().equals(hashPassword(password))) {
            return user;
        }
        return null;
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashed = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashed) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hashing failed");
        }
    }
}
