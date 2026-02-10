package com.smartcity.smartcity.dto;

import java.util.List;

/**
 * View Model for Zone Detail Page
 * 
 * Encapsulates all data needed for zone.html rendering.
 * 
 * Design Philosophy:
 * - Single responsibility: prepare data for one view
 * - Separates presentation logic from business logic
 * - Makes it easy to add features (filters, sorting) later
 * - Testable and reusable across platforms (API, web, mobile)
 * - Comments explain WHY, not WHAT (code is self-documenting)
 * 
 * Future: Map API integration will consume latitude/longitude data
 * Future: Wishlist service will check saved/bookmarked status
 * Future: Recommendation engine will populate topPicks
 */
public class ZoneViewModel {

    private Long zoneId;
    private String zoneName;
    private String zoneDescription;
    private String zoneImage;
    
    // Storytelling: Why would someone visit this zone?
    // Improves UX by making zones feel like real experiences
    private String whyVisit;
    private List<String> highlights; // Key attributes ("Street Food", "History", "Nightlife")
    private String vibe; // Short vibe description ("Heritage & Street Food")

    // City Buddy lifestyle fields
    private String tagline;
    private String bestFor;
    private String commuteReality;
    private String affordabilityNotes;
    private java.util.List<String> galleryImages;
    private String zoneType;
    
    // Place groupings - organized by type for discovery
    // Each list is pre-filtered and sorted by relevance
    private List<PlaceCardDTO> topHotels; // Top picks only
    private List<PlaceCardDTO> topCafes;
    private List<PlaceCardDTO> topAttractions;
    
    private List<PlaceCardDTO> allHotels; // Complete lists for advanced users
    private List<PlaceCardDTO> allCafes;
    private List<PlaceCardDTO> allAttractions;
    
    // For future: Map markers will use these
    // Architecture note: We pre-filter valid coordinates server-side
    // This prevents null checks in JavaScript and improves performance
    private List<PlaceCardDTO> mapMarkersHotels;
    private List<PlaceCardDTO> mapMarkersCafes;
    private List<PlaceCardDTO> mapMarkersAttractions;
    
    // Empty state support: Does this zone have content?
    private boolean hasPlaces;
    private String emptyStateMessage;

    // Constructor
    public ZoneViewModel(Long zoneId, String zoneName, String zoneDescription, String zoneImage) {
        this.zoneId = zoneId;
        this.zoneName = zoneName;
        this.zoneDescription = zoneDescription;
        this.zoneImage = zoneImage;
    }

    // ===== GETTERS & SETTERS =====
    
    public Long getZoneId() { return zoneId; }
    public void setZoneId(Long zoneId) { this.zoneId = zoneId; }

    public String getZoneName() { return zoneName; }
    public void setZoneName(String zoneName) { this.zoneName = zoneName; }

    public String getZoneDescription() { return zoneDescription; }
    public void setZoneDescription(String zoneDescription) { this.zoneDescription = zoneDescription; }

    public String getZoneImage() { return zoneImage; }
    public void setZoneImage(String zoneImage) { this.zoneImage = zoneImage; }

    public String getWhyVisit() { return whyVisit; }
    public void setWhyVisit(String whyVisit) { this.whyVisit = whyVisit; }

    public List<String> getHighlights() { return highlights; }
    public void setHighlights(List<String> highlights) { this.highlights = highlights; }

    public String getVibe() { return vibe; }
    public void setVibe(String vibe) { this.vibe = vibe; }

    public String getTagline() { return tagline; }
    public void setTagline(String tagline) { this.tagline = tagline; }

    public String getBestFor() { return bestFor; }
    public void setBestFor(String bestFor) { this.bestFor = bestFor; }

    public String getCommuteReality() { return commuteReality; }
    public void setCommuteReality(String commuteReality) { this.commuteReality = commuteReality; }

    public String getAffordabilityNotes() { return affordabilityNotes; }
    public void setAffordabilityNotes(String affordabilityNotes) { this.affordabilityNotes = affordabilityNotes; }

    public java.util.List<String> getGalleryImages() { return galleryImages; }
    public void setGalleryImages(java.util.List<String> galleryImages) { this.galleryImages = galleryImages; }

    public String getZoneType() { return zoneType; }
    public void setZoneType(String zoneType) { this.zoneType = zoneType; }

    public List<PlaceCardDTO> getTopHotels() { return topHotels; }
    public void setTopHotels(List<PlaceCardDTO> topHotels) { this.topHotels = topHotels; }

    public List<PlaceCardDTO> getTopCafes() { return topCafes; }
    public void setTopCafes(List<PlaceCardDTO> topCafes) { this.topCafes = topCafes; }

    public List<PlaceCardDTO> getTopAttractions() { return topAttractions; }
    public void setTopAttractions(List<PlaceCardDTO> topAttractions) { this.topAttractions = topAttractions; }

    public List<PlaceCardDTO> getAllHotels() { return allHotels; }
    public void setAllHotels(List<PlaceCardDTO> allHotels) { this.allHotels = allHotels; }

    public List<PlaceCardDTO> getAllCafes() { return allCafes; }
    public void setAllCafes(List<PlaceCardDTO> allCafes) { this.allCafes = allCafes; }

    public List<PlaceCardDTO> getAllAttractions() { return allAttractions; }
    public void setAllAttractions(List<PlaceCardDTO> allAttractions) { this.allAttractions = allAttractions; }

    public List<PlaceCardDTO> getMapMarkersHotels() { return mapMarkersHotels; }
    public void setMapMarkersHotels(List<PlaceCardDTO> mapMarkersHotels) { this.mapMarkersHotels = mapMarkersHotels; }

    public List<PlaceCardDTO> getMapMarkersCafes() { return mapMarkersCafes; }
    public void setMapMarkersCafes(List<PlaceCardDTO> mapMarkersCafes) { this.mapMarkersCafes = mapMarkersCafes; }

    public List<PlaceCardDTO> getMapMarkersAttractions() { return mapMarkersAttractions; }
    public void setMapMarkersAttractions(List<PlaceCardDTO> mapMarkersAttractions) { this.mapMarkersAttractions = mapMarkersAttractions; }

    public boolean isHasPlaces() { return hasPlaces; }
    public void setHasPlaces(boolean hasPlaces) { this.hasPlaces = hasPlaces; }

    public String getEmptyStateMessage() { return emptyStateMessage; }
    public void setEmptyStateMessage(String emptyStateMessage) { this.emptyStateMessage = emptyStateMessage; }

    /**
     * Utility method for Thymeleaf
     * Check if we have content to display
     */
    public int getTotalPlaceCount() {
        int total = 0;
        if (allHotels != null) total += allHotels.size();
        if (allCafes != null) total += allCafes.size();
        if (allAttractions != null) total += allAttractions.size();
        return total;
    }
}
