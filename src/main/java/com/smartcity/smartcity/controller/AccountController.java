package com.smartcity.smartcity.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Account Controller
 *
 * Why this exists:
 * - Avoid 404s for the User dropdown
 * - Placeholder for saved places and onboarding progress
 */
@Controller
public class AccountController {

    @GetMapping("/account")
    public String account(Model model) {
        model.addAttribute("pageTitle", "Your Account");
        model.addAttribute("pageDescription", "Saved places and onboarding progress will show up here.");
        return "pages/account/account";
    }
}
