package com.smartcity.smartcity.dto;

import java.util.List;

/**
 * Content block for commute pages.
 *
 * Why this exists:
 * - Keeps commute guidance structured and easy to iterate in Thymeleaf
 * - Allows short bullet guidance without hardcoding in templates
 */
public record CommuteSectionDTO(String title, List<String> bullets, String note) {}
