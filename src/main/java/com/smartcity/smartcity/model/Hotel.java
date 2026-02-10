package com.smartcity.smartcity.model;

import jakarta.persistence.*;

/**
 * Hotel now participates in the city guide domain.
 * Existing admin & CRUD logic remains untouched.
 */
@Entity
@Table(name = "hotels")
public class Hotel extends Place {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address;

    public Hotel() {
        this.type = PlaceType.HOTEL;
    }

    // Existing getters & setters stay

    public Long getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Setters for inherited fields (needed for admin forms)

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
