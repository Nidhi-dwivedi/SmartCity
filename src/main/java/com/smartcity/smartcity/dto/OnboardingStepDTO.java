package com.smartcity.smartcity.dto;

/**
 * Step card for the "New to the City" onboarding flow.
 *
 * Why this exists:
 * - Keeps the onboarding sequence centralized
 * - Allows easy reordering without editing templates
 */
public record OnboardingStepDTO(
        String stepLabel,
        String title,
        String description,
        String ctaLabel,
        String ctaLink
) {}
