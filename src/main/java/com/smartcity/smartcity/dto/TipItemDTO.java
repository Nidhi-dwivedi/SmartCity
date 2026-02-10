package com.smartcity.smartcity.dto;

/**
 * Small, reusable content block for buddy-style tips.
 *
 * Why this exists:
 * - Keeps templates clean (no hardcoded blocks everywhere)
 * - Makes it easy to reuse tips across multiple pages
 */
public record TipItemDTO(String title, String body) {}
