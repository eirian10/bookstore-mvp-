package com.bookstore.user;

import org.salespointframework.useraccount.Password.UnencryptedPassword;
import org.salespointframework.useraccount.Role;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserAccountManagement userAccounts;

    public AuthService(UserAccountManagement userAccounts) {
        this.userAccounts = userAccounts;
    }

    public void createAccountIfAbsent(String username, String rawPassword, String roleName) {
        if (userAccounts.findByUsername(username).isEmpty()) {
            userAccounts.create(username, UnencryptedPassword.of(rawPassword), Role.of(roleName));
        }
    }
}