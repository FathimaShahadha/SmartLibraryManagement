package smartlibrarymanagementsystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class K2557703_UserRepository {

    // This will store users using their user ID as the key
    private Map<String, K2557703_User> users;

    // Constructor to initialize the repository
    public K2557703_UserRepository() {
        users = new HashMap<>(); // Initialize the HashMap
    }

    // Add a new user to the repository
    public void addUser(K2557703_User user) {
        users.put(user.getUserId(), user); // Store the user using their user ID
    }

    // Remove a user by ID
    public void removeUser(String userId) {
        users.remove(userId); // Remove the user using their ID
    }

    // Find a user by their ID
    public K2557703_User findById(String userId) {
        return users.get(userId); // Return the user associated with this ID
    }
    
    // Get all users in the repository
    public List<K2557703_User> getAllUsers() {
        return new ArrayList<>(users.values()); // Return all users as a list
    }
}
