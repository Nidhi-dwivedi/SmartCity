package com.smartcity.smartcity.model;

import jakarta.persistence.*;

/**
 * Cafe entity for food & hangout places.
 */
@Entity
@Table(name = "cafes")
public class Cafe extends Place {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Cafe() {
        this.type = PlaceType.CAFE;
    }

    public Long getId() {
        return id;
    }

    // setters for inherited fields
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
