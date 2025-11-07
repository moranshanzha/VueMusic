package com.vuemusic.backend.controller;

import com.vuemusic.backend.entity.User;
import com.vuemusic.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
        if (userService.existsByUsername(user.getUsername())) {
            return ResponseEntity.badRequest().body("Error: Username is already taken!");
        }

        if (userService.existsByEmail(user.getEmail())) {
            return ResponseEntity.badRequest().body("Error: Email is already in use!");
        }

        User result = userService.registerUser(user);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody Map<String, String> loginRequest) {
        // 这里将替换为实际的JWT认证逻辑
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");

        // 模拟认证成功
        return ResponseEntity.ok(Map.of(
                "id", 1L,
                "username", username,
                "email", "test@example.com",
                "token", "dummy-jwt-token",
                "refreshToken", "dummy-refresh-token"
        ));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logoutUser() {
        // 这里将替换为实际的登出逻辑
        return ResponseEntity.ok("Logout successful");
    }
}
