package com.smartcity.smartcity.controller;

import com.smartcity.smartcity.dto.PlaceCardDTO;
import com.smartcity.smartcity.dto.ZoneViewModel;
import com.smartcity.smartcity.model.*;
import com.smartcity.smartcity.repository.*;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.stream.Collectors;

/**
 * City Guide Controller - Product-First Design
 * 
 * Responsibilities:
 * - Orchestrate zone discovery and selection
 * - Aggregate place data into view models
 * - Filter and sort places for discovery experience
 * - Prepare data for template rendering
 * 
 * This controller bridges backend domain models with frontend presentation,
 * ensuring clean separation of concerns and reusability.
 */
@Controller
public class DelhiController {

    @Value("${google.maps.api.key}")
    private String googleMapsApiKey;

    private final ZoneRepository zoneRepository;
    private final HotelRepository hotelRepository;
    private final CafeRepository cafeRepository;
    private final AttractionRepository attractionRepository;

    public DelhiController(ZoneRepository zoneRepository,
                           HotelRepository hotelRepository,
                           CafeRepository cafeRepository,
                           AttractionRepository attractionRepository) {
        this.zoneRepository = zoneRepository;
        this.hotelRepository = hotelRepository;
        this.cafeRepository = cafeRepository;
        this.attractionRepository = attractionRepository;
    }

    /**
     * City Landing Page
     * 
     * Displays all zones with inviting copy and exploration cues.
     * Future: Can add featured zones, trending zones, etc.
     */
    @GetMapping("/delhi")
    public String delhiHome(Model model) {
        model.addAttribute("cityName", "Delhi");
        model.addAttribute("zones", zoneRepository.findAll());
        
        // SEO & Navigation hints
        model.addAttribute("pageTitle", "Delhi City Guide - Explore Zones, Hotels, Cafes & Attractions");
        model.addAttribute("pageDescription", "Discover the vibrant capital. Explore hotels, cafes, and attractions across New Delhi, Old Delhi, South Delhi, and more.");
        
        return "pages/explore/delhi";
    }

    /**
     * Zone Detail Page - Discovery Experience
     * 
     * Example: /delhi/new-delhi
     * 
     * This endpoint transforms a zone into a rich discovery experience:
     * - Why Visit storytelling
     * - Top picks highlight
     * - Grouped places by type
     * - Map-ready coordinates
     * 
     * Architecture:
     * - Uses ZoneViewModel to encapsulate all zone-specific data
     * - Pre-filters places server-side for performance
     * - Marks "top picks" for featured sections
     * - Separates map use-case from display use-case
     * 
     * Future Enhancements:
     * - Smart ranking by user preferences / trends
     * - Personalized recommendations
     * - Wishlist / saved places integration
     */
    @GetMapping("/delhi/{zoneSlug}")
    public String zoneDetail(@PathVariable String zoneSlug, Model model) {

        // Convert slug back to zone name ("new-delhi" -> "New Delhi")
        String zoneName = zoneSlug.replace("-", " ");

        Zone zone = zoneRepository.findByNameIgnoreCase(zoneName)
                .orElseGet(() -> zoneRepository.findAll()
                        .stream()
                        .filter(z -> slugify(z.getName()).equalsIgnoreCase(zoneSlug))
                        .findFirst()
                        .orElse(null));

        if (zone == null) {
            return "redirect:/delhi";
        }

        // Build rich view model for zone detail page
        ZoneViewModel viewModel = new ZoneViewModel(zone.getId(), zone.getName(), 
                                                     zone.getDescription(), zone.getImage());
        viewModel.setWhyVisit(zone.getWhyVisit());
        viewModel.setVibe(zone.getVibe());
        // Convert CSV highlights string to list (null-safe)
        viewModel.setHighlights(java.util.Arrays.asList(zone.getHighlightsArray()));

        // City Buddy lifestyle fields
        viewModel.setTagline(zone.getTagline());
        viewModel.setBestFor(zone.getBestFor());
        viewModel.setCommuteReality(zone.getCommuteReality());
        viewModel.setAffordabilityNotes(zone.getAffordabilityNotes());
        viewModel.setZoneType(zone.getZoneType() != null ? zone.getZoneType().name() : null);

        // Zone image gallery (3 images per zone, generated as SVGs)
        String zoneSlugName = zone.getName().toLowerCase().replace(" ", "-");
        viewModel.setGalleryImages(java.util.List.of(
                "/images/zones/" + zoneSlugName + "-1.jpeg",
                "/images/zones/" + zoneSlugName + "-2.jpeg",
                "/images/zones/" + zoneSlugName + "-3.jpeg"
        ));

        // Get all places for this zone, organized by type
        List<Hotel> allHotels = hotelRepository.findByZone(zone);
        List<Cafe> allCafes = cafeRepository.findByZone(zone);
        List<Attraction> allAttractions = attractionRepository.findByZone(zone);

        // Convert to DTOs for display
        viewModel.setAllHotels(convertHotelsToDTOs(allHotels));
        viewModel.setAllCafes(convertCafesToDTOs(allCafes));
        viewModel.setAllAttractions(convertAttractionsToDTOs(allAttractions));

        // Top Picks: Filter for featured places (for horizontal scroll UI)
        viewModel.setTopHotels(viewModel.getAllHotels().stream()
                .filter(PlaceCardDTO::isTopPick)
                .limit(5)
                .collect(Collectors.toList()));

        viewModel.setTopCafes(viewModel.getAllCafes().stream()
                .filter(PlaceCardDTO::isTopPick)
                .limit(5)
                .collect(Collectors.toList()));

        viewModel.setTopAttractions(viewModel.getAllAttractions().stream()
                .filter(PlaceCardDTO::isTopPick)
                .limit(5)
                .collect(Collectors.toList()));

        // Map markers: Only places with valid coordinates
        viewModel.setMapMarkersHotels(viewModel.getAllHotels().stream()
                .filter(p -> p.getLatitude() != null && p.getLongitude() != null)
                .collect(Collectors.toList()));

        viewModel.setMapMarkersCafes(viewModel.getAllCafes().stream()
                .filter(p -> p.getLatitude() != null && p.getLongitude() != null)
                .collect(Collectors.toList()));

        viewModel.setMapMarkersAttractions(viewModel.getAllAttractions().stream()
                .filter(p -> p.getLatitude() != null && p.getLongitude() != null)
                .collect(Collectors.toList()));

        // Empty state support
        int totalPlaces = allHotels.size() + allCafes.size() + allAttractions.size();
        viewModel.setHasPlaces(totalPlaces > 0);
        viewModel.setEmptyStateMessage("Coming soon! More places are being added to " + zone.getName());

        model.addAttribute("zone", viewModel);

        // Breadcrumb navigation
        model.addAttribute("breadcrumbs", new String[]{"Delhi", zone.getName()});

        // Google Maps API Key (loaded from environment)
        model.addAttribute("googleMapsApiKey", googleMapsApiKey);

        return "pages/explore/zone";
    }

    private String slugify(String name) {
        return name == null ? "" : name.trim().toLowerCase().replace(" ", "-");
    }

    /**
     * Convert Hotel entities to DTOs for display
     * 
     * Why separate method?
     * - Keeps conversion logic centralized and testable
     * - Easy to extend with additional fields
     * - Can be reused by API endpoints later
     */
    private List<PlaceCardDTO> convertHotelsToDTOs(List<Hotel> hotels) {
        return hotels.stream()
                .map(h -> new PlaceCardDTO(
                        h.getId(),
                        h.getName(),
                        h.getDescription(),
                        h.getRating(),
                        h.getType().toString(),
                        h.getZone().getName(),
                        h.getPriceRange(),
                        h.getLatitude(),
                        h.getLongitude(),
                        h.isTopPick()
                ))
                .sorted((a, b) -> {
                    // Sort by: featured first, then by rating
                    if (a.isTopPick() && !b.isTopPick()) return -1;
                    if (!a.isTopPick() && b.isTopPick()) return 1;
                    return Double.compare(b.getRating(), a.getRating());
                })
                .collect(Collectors.toList());
    }

    private List<PlaceCardDTO> convertCafesToDTOs(List<Cafe> cafes) {
        return cafes.stream()
                .map(c -> new PlaceCardDTO(
                        c.getId(),
                        c.getName(),
                        c.getDescription(),
                        c.getRating(),
                        c.getType().toString(),
                        c.getZone().getName(),
                        c.getPriceRange(),
                        c.getLatitude(),
                        c.getLongitude(),
                        c.isTopPick()
                ))
                .sorted((a, b) -> {
                    if (a.isTopPick() && !b.isTopPick()) return -1;
                    if (!a.isTopPick() && b.isTopPick()) return 1;
                    return Double.compare(b.getRating(), a.getRating());
                })
                .collect(Collectors.toList());
    }

    private List<PlaceCardDTO> convertAttractionsToDTOs(List<Attraction> attractions) {
        return attractions.stream()
                .map(a -> new PlaceCardDTO(
                        a.getId(),
                        a.getName(),
                        a.getDescription(),
                        a.getRating(),
                        a.getType().toString(),
                        a.getZone().getName(),
                        a.getPriceRange(),
                        a.getLatitude(),
                        a.getLongitude(),
                        a.isTopPick()
                ))
                .sorted((a, b) -> {
                    if (a.isTopPick() && !b.isTopPick()) return -1;
                    if (!a.isTopPick() && b.isTopPick()) return 1;
                    return Double.compare(b.getRating(), a.getRating());
                })
                .collect(Collectors.toList());
    }
}

