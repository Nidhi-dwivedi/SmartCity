package com.smartcity.smartcity.service;

import com.smartcity.smartcity.dto.CommuteSectionDTO;
import com.smartcity.smartcity.dto.TipItemDTO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Content for commute education pages.
 *
 * Why this exists:
 * - Commute advice changes by mode and should be centralized
 * - Keeps controller logic tiny and templates consistent
 */
@Service
public class CommuteGuideContentService {

    public List<CommuteSectionDTO> getMetroBasics() {
        return List.of(
                new CommuteSectionDTO(
                        "How the Metro Works",
                        List.of(
                                "Use a token for one time rides.",
                                "Use a smart card for daily travel and small discounts.",
                                "Last trains are usually around 11 pm. Plan late nights."
                        ),
                        "If your route has 1 or 2 interchanges, the metro is almost always the fastest option."
                ),
                new CommuteSectionDTO(
                        "Token vs Card",
                        List.of(
                                "Token is best for visitors or rare trips.",
                                "Card is best for students and office commuters.",
                                "Recharge at station machines or counters."
                        ),
                        "Cards save time in queues during rush hours."
                )
        );
    }

    public List<CommuteSectionDTO> getAutoTips() {
        return List.of(
                new CommuteSectionDTO(
                        "When to Use Autos",
                        List.of(
                                "Short distances under 5 km.",
                                "Metro does not connect your destination.",
                                "You are traveling in daytime with light baggage."
                        ),
                        "If pricing feels unfair, walk away. Another auto will show up."
                ),
                new CommuteSectionDTO(
                        "Safety Basics",
                        List.of(
                                "Board from busy areas and metro exits.",
                                "Share location if you are unsure.",
                                "Avoid late night rides alone."
                        ),
                        "Use app based rides if you are traveling very late."
                )
        );
    }

    public List<CommuteSectionDTO> getBusTips() {
        return List.of(
                new CommuteSectionDTO(
                        "When Buses Work Well",
                        List.of(
                                "Local routes with short distances.",
                                "When your budget is tight.",
                                "When metro is too far from home."
                        ),
                        "Buses are cheap but can be crowded in peak hours."
                )
        );
    }

    public List<CommuteSectionDTO> getWalkingTips() {
        return List.of(
                new CommuteSectionDTO(
                        "Walkable Areas",
                        List.of(
                                "Central Delhi markets and campus zones.",
                                "Business districts with sidewalks.",
                                "Late mornings and early evenings."
                        ),
                        "Carry water and avoid walking long distances in peak summer."
                )
        );
    }

    public List<TipItemDTO> getZoneCommuteNotes() {
        return List.of(
                new TipItemDTO("Old Delhi", "Dense streets and crowds. Metro is your best friend."),
                new TipItemDTO("South Delhi", "Good metro access, but last mile may need autos."),
                new TipItemDTO("Noida", "Planned roads and metro corridors. Commute to Delhi is feasible."),
                new TipItemDTO("Greater Noida", "Affordable but long commute. Factor in travel time."),
                new TipItemDTO("West Delhi", "Busy but well connected. Peak hours are heavy.")
        );
    }
}
