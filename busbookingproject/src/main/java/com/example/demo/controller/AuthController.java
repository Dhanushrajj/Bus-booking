package com.example.demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    private static final String ADMIN_EMAIL = "admin@gmail.com";
    private static final String ADMIN_PASSWORD = "admin123";

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        String email = request.getEmail().trim();
        String password = request.getPassword().trim();

        // ✅ ADMIN LOGIN
        if (ADMIN_EMAIL.equals(email) && ADMIN_PASSWORD.equals(password)) {
            return new LoginResponse("SUCCESS", "ADMIN", email);
        }

        // ✅ USER LOGIN (DB)
        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null) {
            return new LoginResponse("INVALID", null, null);
        }

        if (!user.getPassword().equals(password)) {
            return new LoginResponse("INVALID", null, null);
        }

        return new LoginResponse("SUCCESS", "USER", user.getEmail());
    }
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        user.setRole("USER");
        userRepository.save(user);
        return "REGISTER_SUCCESS";
    }

}
