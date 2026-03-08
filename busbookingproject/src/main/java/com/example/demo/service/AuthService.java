package com.example.demo.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;

    private static final String ADMIN_EMAIL = "admin@gmail.com";
    private static final String ADMIN_PASSWORD = "admin123";

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ================= REGISTER =================
    public String register(User user) {

        String email = user.getEmail().trim();
        String password = user.getPassword().trim();

        user.setEmail(email);
        user.setPassword(password);

        if (userRepository.findByEmail(email).isPresent()) {
            return "EMAIL_ALREADY_EXISTS";
        }

        userRepository.save(user);
        return "REGISTER_SUCCESS";
    }

    // ================= LOGIN =================
    public LoginResponse login(LoginRequest request) {

        String email = request.getEmail().trim();
        String password = request.getPassword().trim();

        // ✅ ADMIN LOGIN
        if (ADMIN_EMAIL.equals(email) && ADMIN_PASSWORD.equals(password)) {
            return new LoginResponse("ADMIN", email, "LOGIN_SUCCESS");
        }

        // ✅ USER LOGIN
        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            return new LoginResponse(null, null, "USER_NOT_FOUND");
        }

        User user = optionalUser.get();

        if (!user.getPassword().equals(password)) {
            return new LoginResponse(null, null, "WRONG_PASSWORD");
        }

        return new LoginResponse("USER", user.getEmail(), "LOGIN_SUCCESS");
    }
}
