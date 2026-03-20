package controller;

import service.AuthService;
import model.User;

public class LoginController {
    private AuthService authService = new AuthService();

    public boolean login(String username, String password) {
        User user = authService.authenticate(username, password);
        return user != null;
    }
}