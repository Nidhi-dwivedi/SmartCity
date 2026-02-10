package com.smartcity.smartcity.controller;

import com.smartcity.smartcity.model.*;
import com.smartcity.smartcity.repository.*;
import com.smartcity.smartcity.service.BudgetFindsContentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Budget Finds Controller - "City Buddy" Experience
 * 
 * Purpose:
 * Help freshers, students, and budget-conscious travelers find affordable eats and hangouts.
 * 
 * Target Audience:
 * - New employees on stipends
 * - College students
 * - First-time visitors with tight budgets
 * 
 * Tone:
 * - Friendly, honest, slightly Gen Z
 * - "Fun without killing your pocket"
 * - Real recommendations, not corporate speak
 */
@Controller
public class BudgetFindsController {

    private final CafeRepository cafeRepository;
    private final HotelRepository hotelRepository;
    private final AttractionRepository attractionRepository;
    private final BudgetFindsContentService budgetFindsContentService;

    public BudgetFindsController(CafeRepository cafeRepository,
                                 HotelRepository hotelRepository,
                                 AttractionRepository attractionRepository,
                                 BudgetFindsContentService budgetFindsContentService) {
        this.cafeRepository = cafeRepository;
        this.hotelRepository = hotelRepository;
        this.attractionRepository = attractionRepository;
        this.budgetFindsContentService = budgetFindsContentService;
    }

    /**
     * Main budget finds page - "Fun without killing your stipend"
     */
    @GetMapping("/budget-finds")
    public String budgetFinds(Model model) {
        // Get budget-friendly cafes (under ₹300)
        List<Cafe> budgetCafes = cafeRepository.findAll().stream()
                .filter(c -> "Budget".equals(c.getPriceRange()))
                .sorted((a, b) -> Double.compare(b.getRating(), a.getRating()))
                .limit(6)
                .collect(Collectors.toList());

        // Get free/cheap attractions
        List<Attraction> freeAttractions = attractionRepository.findAll().stream()
                .filter(a -> "Budget".equals(a.getPriceRange()))
                .sorted((a, b) -> Double.compare(b.getRating(), a.getRating()))
                .limit(6)
                .collect(Collectors.toList());

        // Get budget hotels for crashes
        List<Hotel> budgetHotels = hotelRepository.findAll().stream()
                .filter(h -> "Budget".equals(h.getPriceRange()))
                .sorted((a, b) -> Double.compare(b.getRating(), a.getRating()))
                .limit(4)
                .collect(Collectors.toList());

        model.addAttribute("budgetCafes", budgetCafes);
        model.addAttribute("freeAttractions", freeAttractions);
        model.addAttribute("budgetHotels", budgetHotels);
        // Buddy-style content blocks for tips and budget areas
        model.addAttribute("moneyTips", budgetFindsContentService.getMoneyTips());
        model.addAttribute("budgetAreas", budgetFindsContentService.getBudgetAreasToLive());
        model.addAttribute("pageTitle", "Budget Finds - Fun Without Killing Your Stipend");
        model.addAttribute("pageDescription", "For freshers, students, and travelers on a budget. Real recommendations, honest prices.");

        return "pages/budget/budget-finds";
    }

    /**
     * Cheap eats subcategory - "₹200 meals that actually taste good"
     */
    @GetMapping("/budget-finds/eats")
    public String cheapEats(Model model) {
        List<Cafe> affordableCafes = cafeRepository.findAll().stream()
                .filter(c -> "Budget".equals(c.getPriceRange()))
                .sorted((a, b) -> Double.compare(b.getRating(), a.getRating()))
                .collect(Collectors.toList());

        model.addAttribute("cafes", affordableCafes);
        model.addAttribute("pageTitle", "Eats Under ₹200 - Your Stipend's Best Friend");
        model.addAttribute("pageDescription", "Honest recommendations. Tasty food. Won't drain your account.");

        return "pages/budget/budget-eats";
    }

    /**
     * Free / hangout spots - "Zero rupees, maximum fun"
     */
    @GetMapping("/budget-finds/hangouts")
    public String hangouts(Model model) {
        List<Attraction> freeHangouts = attractionRepository.findAll().stream()
                .filter(a -> "Budget".equals(a.getPriceRange()))
                .sorted((a, b) -> Double.compare(b.getRating(), a.getRating()))
                .collect(Collectors.toList());

        model.addAttribute("hangouts", freeHangouts);
        model.addAttribute("pageTitle", "Free Hangout Spots - Zero Cost, Maximum Vibes");
        model.addAttribute("pageDescription", "Parks, gardens, riverside walks. Fun that costs nothing.");

        return "pages/budget/budget-hangouts";
    }
}
