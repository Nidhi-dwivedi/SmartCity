package com.smartcity.smartcity.controller;

import com.smartcity.smartcity.service.SearchService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Search Controller
 *
 * Why this exists:
 * - Avoid 404s for the Search nav item
 * - Placeholder for future full-text search across zones and places
 */
@Controller
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/search")
    public String search(@RequestParam(value = "q", required = false) String query,
                         @RequestParam(value = "type", required = false, defaultValue = "all") String type,
                         @RequestParam(value = "price", required = false, defaultValue = "all") String price,
                         @RequestParam(value = "top", required = false, defaultValue = "false") boolean topPickOnly,
                         Model model) {
        model.addAttribute("pageTitle", "Search Delhi-NCR");
        model.addAttribute("pageDescription", "Search zones, places, and local tips.");
        model.addAttribute("query", query);
        model.addAttribute("type", type);
        model.addAttribute("price", price);
        model.addAttribute("top", topPickOnly);

        boolean all = "all".equalsIgnoreCase(type);
        model.addAttribute("zones", (all || "zones".equalsIgnoreCase(type)) ? searchService.searchZones(query) : java.util.List.of());
        model.addAttribute("hotels", (all || "hotels".equalsIgnoreCase(type)) ? searchService.searchHotels(query, price, topPickOnly) : java.util.List.of());
        model.addAttribute("cafes", (all || "cafes".equalsIgnoreCase(type)) ? searchService.searchCafes(query, price, topPickOnly) : java.util.List.of());
        model.addAttribute("attractions", (all || "attractions".equalsIgnoreCase(type)) ? searchService.searchAttractions(query, price, topPickOnly) : java.util.List.of());
        return "pages/search/search";
    }
}
