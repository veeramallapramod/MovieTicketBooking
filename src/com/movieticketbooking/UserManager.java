package com.movieticketbooking;

import java.util.HashMap;
import java.util.Map;

public class UserManager {

    private Map<String, User> users = new HashMap<>();
    private User loggedInUser = null;

    public UserManager() {
        // Default admin and sample users
        users.put("admin",  new User("admin",  "admin123", User.Role.ADMIN));
        users.put("pramod", new User("pramod", "pass123",  User.Role.CUSTOMER));
        users.put("rohith", new User("rohith", "pass456",  User.Role.CUSTOMER));
    }

    public boolean register(String username, String password) {
        if (users.containsKey(username.toLowerCase())) return false;
        users.put(username.toLowerCase(),
                new User(username, password, User.Role.CUSTOMER));
        return true;
    }

    public boolean login(String username, String password) {
        User u = users.get(username.toLowerCase());
        if (u != null && u.getPassword().equals(password)) {
            loggedInUser = u;
            return true;
        }
        return false;
    }

    public void logout() { loggedInUser = null; }

    public User getLoggedInUser() { return loggedInUser; }

    public boolean isLoggedIn() { return loggedInUser != null; }

    public boolean isAdmin() {
        return isLoggedIn() && loggedInUser.isAdmin();
    }

    public Map<String, User> getAllUsers() { return users; }
}