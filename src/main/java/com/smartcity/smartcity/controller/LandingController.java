package com.smartcity.smartcity.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Public Landing Controller
 * 
 * Handles public pages for visitors not yet logged in:
 * - Public home page (/)
 * - Redirects authenticated users to /home
 */
@Controller
public class LandingController {

    /**
     * Public home page - shown to visitors
     * If user is already logged in, they are redirected via SecurityConfig
     */
    @GetMapping("/")
    public String publicHome() {
        return "pages/home/public-home";
    }
}
