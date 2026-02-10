package com.smartcity.smartcity.service;

import com.smartcity.smartcity.dto.OnboardingStepDTO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Centralized content for the onboarding flow.
 *
 * Why this exists:
 * - We want the "City Buddy" flow to feel guided, not scattered
 * - Controllers stay thin; templates only render what they are given
 */
@Service
public class OnboardingContentService {

    public List<OnboardingStepDTO> getSteps() {
        return List.of(
                new OnboardingStepDTO(
                        "Step 1",
                        "Pick Your Zone",
                        "Start with where you might live. Different zones fit different lifestyles.",
                        "Choose a Zone",
                        "/new-to-city/where-to-live"
                ),
                new OnboardingStepDTO(
                        "Step 2",
                        "Commute Basics",
                        "Learn metro, autos, and buses so you are never stuck.",
                        "Learn the Commute",
                        "/new-to-city/commute-basics"
                ),
                new OnboardingStepDTO(
                        "Step 3",
                        "Budget Food",
                        "Find food under 200 and cafes that do not drain your stipend.",
                        "Find Budget Food",
                        "/new-to-city/eat-cheap"
                ),
                new OnboardingStepDTO(
                        "Step 4",
                        "Weekend Exploration",
                        "Discover low cost and low effort weekend plans.",
                        "Explore Weekends",
                        "/new-to-city/explore-weekends"
                )
        );
    }
}
