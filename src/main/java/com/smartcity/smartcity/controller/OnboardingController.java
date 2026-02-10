package com.smartcity.smartcity.controller;

import com.smartcity.smartcity.repository.ZoneRepository;
import com.smartcity.smartcity.service.OnboardingContentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Onboarding & New to City Controller - "City Buddy" Experience
 * 
 * Purpose:
 * Guide newcomers through Delhi step-by-step.
 * This is your KILLER DIFFERENTIATOR.
 * 
 * Target Audience:
 * - People moving for jobs
 * - College students
 * - Anyone feeling lost in Delhi
 * 
 * Experience:
 * Step 1: Where should I live? (Zone selector with buddy guidance)
 * Step 2: How do I move around? (Commute basics)
 * Step 3: Where can I eat cheap? (Budget finds)
 * Step 4: What's worth exploring? (Weekend activities)
 * 
 * Tone:
 * - Warm, welcoming, no judgment
 * - "Don't worry, we've all been there"
 * - Step-by-step, not overwhelming
 */
@Controller
public class OnboardingController {

    private final ZoneRepository zoneRepository;
    private final OnboardingContentService onboardingContentService;

    public OnboardingController(ZoneRepository zoneRepository,
                                OnboardingContentService onboardingContentService) {
        this.zoneRepository = zoneRepository;
        this.onboardingContentService = onboardingContentService;
    }

    /**
     * Main onboarding flow - "Welcome to Delhi, buddy!"
     */
    @GetMapping("/new-to-city")
    public String newToCity(Model model) {
        model.addAttribute("zones", zoneRepository.findAll());
        // Main onboarding steps (used on the landing screen)
        model.addAttribute("onboardingSteps", onboardingContentService.getSteps());
        model.addAttribute("pageTitle", "New to Delhi? We've Got Your Back");
        model.addAttribute("pageDescription", "A friendly guide to settling into Delhi. Where to live, how to move, where to eat, what to explore.");
        return "pages/onboarding/onboarding-home";
    }

    /**
     * Step 1: Where should I live?
     * Guided zone selection with buddy recommendations.
     */
    @GetMapping("/new-to-city/where-to-live")
    public String whereToLive(Model model) {
        model.addAttribute("zones", zoneRepository.findAll());
        model.addAttribute("pageTitle", "Where Should I Live? A Buddy's Honest Guide");
        model.addAttribute("pageDescription", "Different zones for different people. Let's find where you belong.");
        return "pages/onboarding/onboarding-zones";
    }

    /**
     * Step 2: Commute basics explained
     */
    @GetMapping("/new-to-city/commute-basics")
    public String commuteBasics(Model model) {
        model.addAttribute("pageTitle", "Moving Around Delhi - Basics for First-Timers");
        model.addAttribute("pageDescription", "Metro, autos, buses—demystified. No confusing jargon, just real talk.");
        return "pages/onboarding/onboarding-commute";
    }

    /**
     * Step 3: Budget food guide
     */
    @GetMapping("/new-to-city/eat-cheap")
    public String eatCheap(Model model) {
        model.addAttribute("pageTitle", "Eat Well, Spend Less - Fresher's Hack");
        model.addAttribute("pageDescription", "How to eat amazing food without breaking your stipend.");
        return "pages/onboarding/onboarding-food";
    }

    /**
     * Step 4: Explore on weekends
     */
    @GetMapping("/new-to-city/explore-weekends")
    public String exploreWeekends(Model model) {
        model.addAttribute("zones", zoneRepository.findAll());
        model.addAttribute("pageTitle", "What to Do on Weekends? Start Here");
        model.addAttribute("pageDescription", "Fun, free, or cheap. Explore Delhi at your own pace.");
        return "pages/onboarding/onboarding-explore";
    }
}
