package com.smartcity.smartcity.model;

import jakarta.persistence.*;

/**
 * Base entity for all city guide places.
 * 
 * Supports:
 * - Multiple place types (Hotel, Cafe, Attraction, Spa)
 * - Geographic coordinates for map display
 * - Pricing information for discovery UI
 * - Featured/top pick status for smart recommendations
 * 
 * Architecture note: Using MappedSuperclass allows each place type
 * to have its own table while sharing common fields.
 */
@MappedSuperclass
public abstract class Place {

    @Column(nullable = false)
    protected String name;

    @Column(length = 500)
    protected String description;

    protected double rating;

    @Enumerated(EnumType.STRING)
    protected PlaceType type;

    @ManyToOne
    @JoinColumn(name = "zone_id")
    protected Zone zone;

    // 📍 Coordinates (Critical for Maps)
    @Column
    protected Double latitude;

    @Column
    protected Double longitude;

    // 💰 Pricing: Budget | Mid | Luxury
    // Used for filtering and UI badges
    @Column
    protected String priceRange;

    // ⭐ Featured: Marked as "top pick" for this zone
    // Enables smart UI: horizontal scroll of best places
    @Column
    protected boolean topPick = false;

    // Getters

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getRating() {
        return rating;
    }

    public PlaceType getType() {
        return type;
    }

    public Zone getZone() {
        return zone;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public String getPriceRange() {
        return priceRange;
    }

    public boolean isTopPick() {
        return topPick;
    }

    // Setters (needed for location data entry)

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public void setPriceRange(String priceRange) {
        this.priceRange = priceRange;
    }

    public void setTopPick(boolean topPick) {
        this.topPick = topPick;
    }
}
