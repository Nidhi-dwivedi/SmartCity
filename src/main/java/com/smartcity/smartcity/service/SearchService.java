package com.smartcity.smartcity.service;

import com.smartcity.smartcity.model.Attraction;
import com.smartcity.smartcity.model.Cafe;
import com.smartcity.smartcity.model.Hotel;
import com.smartcity.smartcity.model.Zone;
import com.smartcity.smartcity.repository.AttractionRepository;
import com.smartcity.smartcity.repository.CafeRepository;
import com.smartcity.smartcity.repository.HotelRepository;
import com.smartcity.smartcity.repository.ZoneRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * SearchService
 *
 * Why this exists:
 * - Centralize search logic for zones + places
 * - Keep controller thin and focused on web flow
 */
@Service
public class SearchService {

    private final ZoneRepository zoneRepository;
    private final HotelRepository hotelRepository;
    private final CafeRepository cafeRepository;
    private final AttractionRepository attractionRepository;

    public SearchService(ZoneRepository zoneRepository,
                         HotelRepository hotelRepository,
                         CafeRepository cafeRepository,
                         AttractionRepository attractionRepository) {
        this.zoneRepository = zoneRepository;
        this.hotelRepository = hotelRepository;
        this.cafeRepository = cafeRepository;
        this.attractionRepository = attractionRepository;
    }

    public List<Zone> searchZones(String query) {
        if (isBlank(query)) {
            return Collections.emptyList();
        }
        return zoneRepository
                .findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrTaglineContainingIgnoreCaseOrBestForContainingIgnoreCase(
                        query, query, query, query
                )
                .stream()
                .sorted(Comparator.comparing(Zone::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Hotel> searchHotels(String query, String priceFilter, boolean topPickOnly) {
        if (isBlank(query)) {
            return Collections.emptyList();
        }
        return hotelRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(query, query)
                .stream()
                .filter(h -> matchesPrice(h.getPriceRange(), priceFilter))
                .filter(h -> !topPickOnly || h.isTopPick())
                .sorted(placeRanker())
                .collect(Collectors.toList());
    }

    public List<Cafe> searchCafes(String query, String priceFilter, boolean topPickOnly) {
        if (isBlank(query)) {
            return Collections.emptyList();
        }
        return cafeRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(query, query)
                .stream()
                .filter(c -> matchesPrice(c.getPriceRange(), priceFilter))
                .filter(c -> !topPickOnly || c.isTopPick())
                .sorted(placeRanker())
                .collect(Collectors.toList());
    }

    public List<Attraction> searchAttractions(String query, String priceFilter, boolean topPickOnly) {
        if (isBlank(query)) {
            return Collections.emptyList();
        }
        return attractionRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(query, query)
                .stream()
                .filter(a -> matchesPrice(a.getPriceRange(), priceFilter))
                .filter(a -> !topPickOnly || a.isTopPick())
                .sorted(placeRanker())
                .collect(Collectors.toList());
    }

    private boolean isBlank(String query) {
        return query == null || query.trim().isEmpty();
    }

    private boolean matchesPrice(String priceRange, String priceFilter) {
        if (priceFilter == null || priceFilter.isBlank() || "all".equalsIgnoreCase(priceFilter)) {
            return true;
        }
        if (priceRange == null) {
            return false;
        }
        return priceRange.trim().equalsIgnoreCase(priceFilter);
    }

    private <T extends com.smartcity.smartcity.model.Place> Comparator<T> placeRanker() {
        return (a, b) -> {
            if (a.isTopPick() && !b.isTopPick()) return -1;
            if (!a.isTopPick() && b.isTopPick()) return 1;
            int ratingCompare = Double.compare(b.getRating(), a.getRating());
            if (ratingCompare != 0) return ratingCompare;
            return a.getName().toLowerCase(Locale.ROOT).compareTo(b.getName().toLowerCase(Locale.ROOT));
        };
    }
}
