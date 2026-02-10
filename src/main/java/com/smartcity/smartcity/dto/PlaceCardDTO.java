package com.smartcity.smartcity.dto;

/**
 * Data Transfer Object for displaying place cards in the UI.
 * 
 * Product-first design:
 * - Only includes fields needed for card display
 * - Separates view logic from entity logic
 * - Ready for future: API clients, mobile app, caching
 * - Enables smart filtering without touching repository
 */
public class PlaceCardDTO {

    private Long id;
    private String name;
    private String description;
    private double rating;
    private String type; // HOTEL, CAFE, ATTRACTION
    private String zone;
    private String priceRange; // "Budget", "Mid", "Luxury"
    private Double latitude;
    private Double longitude;
    private boolean isTopPick; // Flag for featured places
    private String imageUrl; // Future: support for place images

    // Constructor for easy conversion
    public PlaceCardDTO(Long id, String name, String description, double rating,
                       String type, String zone, String priceRange,
                       Double latitude, Double longitude, boolean isTopPick) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.rating = rating;
        this.type = type;
        this.zone = zone;
        this.priceRange = priceRange;
        this.latitude = latitude;
        this.longitude = longitude;
        this.isTopPick = isTopPick;
        this.imageUrl = "/images/places/default-" + type.toLowerCase() + ".jpg";
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public String getPriceRange() { return priceRange; }
    public void setPriceRange(String priceRange) { this.priceRange = priceRange; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public boolean isTopPick() { return isTopPick; }
    public void setTopPick(boolean topPick) { isTopPick = topPick; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    /**
     * Get CSS class for price range badge
     * Useful for consistent styling across UI
     */
    public String getPriceRangeCssClass() {
        if (priceRange == null) return "price-mid";
        switch (priceRange.toLowerCase()) {
            case "budget": return "price-budget";
            case "luxury": return "price-luxury";
            default: return "price-mid";
        }
    }

    /**
     * Get badge color for type
     * Used for visual differentiation on cards
     */
    public String getTypeBadgeColor() {
        if (type == null) return "#3498db";
        switch (type) {
            case "HOTEL": return "#3498db"; // Blue
            case "CAFE": return "#e74c3c"; // Red
            case "ATTRACTION": return "#f39c12"; // Gold
            case "SPA": return "#9b59b6"; // Purple
            default: return "#95a5a6"; // Gray
        }
    }
}
