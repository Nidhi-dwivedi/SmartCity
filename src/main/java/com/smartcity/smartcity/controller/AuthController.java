package com.smartcity.smartcity.controller;

import com.smartcity.smartcity.model.User;
import com.smartcity.smartcity.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Authentication Controller
 * 
 * Handles user registration and login flows:
 * - GET /register - Show registration form
 * - POST /register - Process registration
 * - GET /login - Show login form
 * 
 * Provides proper error handling and validation.
 */
@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Show registration form
     */
    @GetMapping("/register")
    public String registerPage() {
        return "pages/auth/register";
    }

    /**
     * Process user registration
     * - Validates username not duplicate
     * - Encrypts password
     * - Creates user account
     * - Redirects to login page
     */
    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        // Check if username already exists
        if (userRepository.findByUsername(username).isPresent()) {
            model.addAttribute("error", "Username already exists. Please choose another.");
            return "pages/auth/register";
        }

        // Create and save new user
        User user = new User(
                username,
                passwordEncoder.encode(password),
                "USER"
        );

        userRepository.save(user);
        
        // Redirect to login with success message
        return "redirect:/login?registered";
    }

    /**
     * Show login form
     * Handles both /login (normal) and /login?registered (after signup)
     */
    @GetMapping("/login")
    public String loginPage(Model model,
            @RequestParam(value = "registered", required = false) String registered,
            @RequestParam(value = "error", required = false) String error) {
        
        if (registered != null) {
            model.addAttribute("success", "Account created! Please log in.");
        }
        if (error != null) {
            model.addAttribute("error", "Invalid credentials. Please try again.");
        }
        
        return "pages/auth/login";
    }
}

