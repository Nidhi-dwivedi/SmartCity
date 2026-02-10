package com.smartcity.smartcity.controller;

import com.smartcity.smartcity.service.CommuteGuideContentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Commute & Travel Controller - "City Buddy" Experience
 * 
 * Purpose:
 * Help newcomers understand how to move around Delhi-NCR safely and efficiently.
 * This is a MAJOR differentiator for first-time residents.
 * 
 * Sections:
 * - Metro guide (tokens, cards, safety, peak hours)
 * - Auto/Cab tips (when to use, safety)
 * - Buses (honest pros & cons)
 * - Walking & cycling (where it's actually safe)
 * 
 * Tone:
 * - Honest, no sugar-coating
 * - "First-timer tips"
 * - "Locals do this..."
 * - Practical, real-world advice
 */
@Controller
public class CommuteController {

    private final CommuteGuideContentService commuteGuideContentService;

    public CommuteController(CommuteGuideContentService commuteGuideContentService) {
        this.commuteGuideContentService = commuteGuideContentService;
    }

    @GetMapping("/commute")
    public String commuteHome(Model model) {
        model.addAttribute("pageTitle", "Commute & Travel - Moving Around Delhi Like a Local");
        model.addAttribute("pageDescription", "Your guide to navigating Delhi. Metro, autos, buses, walking—real tips for newcomers.");
        // Zone wise feasibility highlights for the commute hub
        model.addAttribute("zoneCommuteNotes", commuteGuideContentService.getZoneCommuteNotes());
        return "pages/commute/commute-home";
    }

    @GetMapping("/commute/metro")
    public String metroGuide(Model model) {
        model.addAttribute("pageTitle", "Delhi Metro Guide - Your Lifeline");
        model.addAttribute("pageDescription", "Everything you need to know about Delhi Metro. Tokens, cards, safety, peak hours, and insider tips.");
        model.addAttribute("metroBasics", commuteGuideContentService.getMetroBasics());
        return "pages/commute/commute-metro";
    }

    @GetMapping("/commute/autos-cabs")
    public String autosCabs(Model model) {
        model.addAttribute("pageTitle", "Autos & Cabs - When & How to Use");
        model.addAttribute("pageDescription", "Auto-rickshaws and cabs explained. When to use, safety tips, negotiating fares, and average costs.");
        model.addAttribute("autoTips", commuteGuideContentService.getAutoTips());
        return "pages/commute/commute-autos";
    }

    @GetMapping("/commute/buses")
    public String buses(Model model) {
        model.addAttribute("pageTitle", "DTC Buses - The Real Story");
        model.addAttribute("pageDescription", "Buses are cheap but chaotic. Things you need to know before hopping on.");
        model.addAttribute("busTips", commuteGuideContentService.getBusTips());
        return "pages/commute/commute-buses";
    }

    @GetMapping("/commute/walking-cycling")
    public String walkingCycling(Model model) {
        model.addAttribute("pageTitle", "Walking & Cycling - Where It's Actually Safe");
        model.addAttribute("pageDescription", "Which areas are pedestrian/cycle-friendly. Safety tips and best routes.");
        model.addAttribute("walkingTips", commuteGuideContentService.getWalkingTips());
        return "pages/commute/commute-walking";
    }
}
