package com.smartcity.smartcity.service;

import com.smartcity.smartcity.dto.TipItemDTO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Content for Budget Finds page.
 *
 * Why this exists:
 * - Budget tips and areas are mostly content, not data entities
 * - Keeping them in a service makes templates cleaner and reusable
 */
@Service
public class BudgetFindsContentService {

    public List<TipItemDTO> getMoneyTips() {
        return List.of(
                new TipItemDTO("First Timer Tip", "Buffet lunches at budget hotels can be a full meal for a low price."),
                new TipItemDTO("Locals Do This", "Split group subscriptions for discounts instead of paying alone."),
                new TipItemDTO("Fresher Hack", "Look for dhabas near college hubs. You get a full plate for less."),
                new TipItemDTO("Night Savings", "Street food is cheaper late evening and portions are bigger."),
                new TipItemDTO("Quick Win", "Juice bars in markets are cheaper than cafe drinks.")
        );
    }

    public List<TipItemDTO> getBudgetAreasToLive() {
        return List.of(
                new TipItemDTO("Greater Noida", "Lower rent, more space, longer commute. Good for students."),
                new TipItemDTO("Noida Sector 62 to 75", "Balanced rent and commute. Strong office crowd."),
                new TipItemDTO("Uttam Nagar", "Very affordable but crowded. Good metro access."),
                new TipItemDTO("Laxmi Nagar", "Affordable and central. Busy and noisy, but convenient."),
                new TipItemDTO("North Campus Belt", "Student friendly and walkable, but rents fluctuate by season.")
        );
    }
}
