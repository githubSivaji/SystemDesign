package service;

import entity.User;

import java.util.*;

public class UserService {

    private Map<String, User> users = new HashMap<>();

    // Create User
    public User createUser(String userId, String username, String email) {

        if (users.containsKey(userId)) {
            throw new IllegalArgumentException("User ID already exists");
        }

        if (getUserByEmail(email) != null) {
            throw new IllegalArgumentException("Email already registered");
        }

        User user = new User(userId, username, email);
        users.put(userId, user);

        return user;
    }

    // Find User by ID
    public User getUserById(String userId) {

        User user = users.get(userId);

        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }

        return user;
    }

    // Find User by Email
    public User getUserByEmail(String email) {

        for (User user : users.values()) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }

        return null;
    }

    // Get All Users
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
}