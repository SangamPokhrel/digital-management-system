package service;

import model.Admin;
import model.Staff;
import model.User;

public class AuthService {

    public User authenticate(String username, String password) {

        // Dummy users (replace with DB later)
        if (username.equals("admin") && password.equals("123")) {
            return new Admin(1, "admin", "Admin");
        }

        if (username.equals("staff") && password.equals("123")) {
            return new Staff(2, "staff", "Staff");
        }

        return null;
    }
}