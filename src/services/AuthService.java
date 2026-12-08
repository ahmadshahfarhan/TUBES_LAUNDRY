package services;

import models.User;

public class AuthService {
    private final User akunDefault = new User("admin", "admin123");

    public boolean login(String username, String password) {
        if (akunDefault == null || akunDefault.getUsername() == null || akunDefault.getPassword() == null) {
            return false;
        }
        return akunDefault.getUsername().equals(username) && akunDefault.getPassword().equals(password);
    }
}