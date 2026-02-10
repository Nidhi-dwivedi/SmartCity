package com.smartcity.smartcity.controller;

import com.smartcity.smartcity.model.Zone;
import com.smartcity.smartcity.repository.ZoneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * Home Controller (Post-Login Hub)
 * 
 * Handles authenticated user's home page:
 * - /home - Central navigation hub after login
 * 
 * This page acts as a dashboard/welcome area,
 * showing zones and guiding users toward exploration.
 */
@Controller
public class HomeController {

    @Autowired
    private ZoneRepository zoneRepository;

    /**
     * Home page - shown to authenticated users after login
     * Acts as central hub with zone overview
     */
    @GetMapping("/home")
    public String home(Model model) {
        List<Zone> zones = zoneRepository.findAll();
        model.addAttribute("zones", zones);
        model.addAttribute("pageTitle", "Delhi City Guide");
        model.addAttribute("pageDescription", "Welcome to your personal Delhi explorer. Choose a zone to get started.");
        return "pages/home/home";
    }
}
