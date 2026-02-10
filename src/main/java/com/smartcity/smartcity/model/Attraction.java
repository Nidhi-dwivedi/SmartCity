package com.smartcity.smartcity.model;

import jakarta.persistence.*;

/**
 * Attraction entity for monuments & experiences.
 */
@Entity
@Table(name = "attractions")
public class Attraction extends Place {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Attraction() {
        this.type = PlaceType.ATTRACTION;
    }

    public Long getId() {
        return id;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setZone(Zone zone) {
        this.zone = zone;
    }

    // Setters for coordinates (for map support)

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    // Setters for pricing and product features

    public void setPriceRange(String priceRange) {
        this.priceRange = priceRange;
    }

    public void setTopPick(boolean topPick) {
        this.topPick = topPick;
    }
}
