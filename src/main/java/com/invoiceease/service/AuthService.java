package com.invoiceease.service;

import com.invoiceease.dao.AppDao;
import com.invoiceease.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthService {

    private final AppDao dao;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AppDao dao, PasswordEncoder passwordEncoder) {
        this.dao = dao;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(String name, String email, String password) {
        if (name == null
                || name.isBlank()
                || email == null
                || !email.contains("@")
                || password == null
                || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Enter a valid name, email and password (minimum 8 characters)."
            );
        }

        if (!dao.list(
                "select u from User u where lower(u.email)=lower(?1)",
                User.class,
                email.trim()
        ).isEmpty()) {
            throw new IllegalArgumentException("Email is already registered.");
        }

        User user = new User();
        user.setName(name.trim());
        user.setEmail(email.trim().toLowerCase());
        user.setPasswordHash(passwordEncoder.encode(password));

        return dao.save(user);
    }

    public User login(String email, String password) {
        var users = dao.list(
                "select u from User u where lower(u.email)=lower(?1)",
                User.class,
                email.trim()
        );

        if (users.isEmpty()
                || !passwordEncoder.matches(password, users.get(0).getPasswordHash())) {
            throw new IllegalArgumentException("Incorrect email or password.");
        }

        return users.get(0);
    }
}