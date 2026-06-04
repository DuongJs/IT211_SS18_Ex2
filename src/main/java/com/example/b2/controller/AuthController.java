package com.example.b2.controller;

import com.example.b2.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        // For demonstration logic only: user "admin" is ADMIN, "staff" is STAFF, others are USER
        List<String> roles;
        if ("admin".equalsIgnoreCase(username)) {
            roles = List.of("ROLE_ADMIN");
        } else if ("staff".equalsIgnoreCase(username)) {
            roles = List.of("ROLE_STAFF");
        } else {
            roles = List.of("ROLE_USER");
        }

        return jwtUtils.generateToken(username, roles);
    }
}

