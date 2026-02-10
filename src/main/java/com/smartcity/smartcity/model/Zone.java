package com.smartcity.smartcity.model;

import jakarta.persistence.*;

/**
 * Zone represents a geographical division of Delhi.
 * 
 * Product-first Design:
 * - Description: What is this zone?
 * - Vibe: One-liner feeling ("Heritage & Street Food", "Upscale & Modern")
 * - WhyVisit: Storytelling copy - why a traveler should explore this zone
 * - Highlights: Comma-separated tags for quick discovery
 * 
 * Scalability:
 * - Easy to add more fields without breaking existing code
 * - Join tables can be added for complex relationships
 * - String fields allow flexible content management
 */
@Entity
@Table(name = "zones")
public class Zone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Example: "New Delhi", "South Delhi"
    @Column(nullable = false, unique = true)
    private String name;

    // Short description for UI cards
    @Column(length = 500)
    private String description;

    // One-liner vibe: "Heritage & Street Food"
    @Column(length = 200)
    private String vibe;

    // Storytelling: Why visit this zone?
    // Makes zones feel like experiences, not just locations
    @Column(length = 1000)
    private String whyVisit;

    // Short, memorable one-liner for newcomers
    @Column(length = 200)
    private String tagline;

    // Who this zone is best for (students, professionals, families, etc.)
    @Column(length = 300)
    private String bestFor;

    // Honest commute expectations for daily life
    @Column(length = 500)
    private String commuteReality;

    // Affordability notes for housing and living
    @Column(length = 500)
    private String affordabilityNotes;

    // CSV highlights: "Culture, Nightlife, Shopping"
    // Used for discovery badges in UI
    @Column(length = 500)
    private String highlights;

    // Image filename stored in /static/images/zones/
    private String image;

    // Delhi core vs NCR commuter belt
    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private ZoneType zoneType;

    public Zone() {}

    public Zone(String name, String description, String image) {
        this.name = name;
        this.description = description;
        this.image = image;
    }

    // Getters & setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getVibe() {
        return vibe;
    }

    public void setVibe(String vibe) {
        this.vibe = vibe;
    }

    public String getWhyVisit() {
        return whyVisit;
    }

    public void setWhyVisit(String whyVisit) {
        this.whyVisit = whyVisit;
    }

    public String getTagline() {
        return tagline;
    }

    public void setTagline(String tagline) {
        this.tagline = tagline;
    }

    public String getBestFor() {
        return bestFor;
    }

    public void setBestFor(String bestFor) {
        this.bestFor = bestFor;
    }

    public String getCommuteReality() {
        return commuteReality;
    }

    public void setCommuteReality(String commuteReality) {
        this.commuteReality = commuteReality;
    }

    public String getAffordabilityNotes() {
        return affordabilityNotes;
    }

    public void setAffordabilityNotes(String affordabilityNotes) {
        this.affordabilityNotes = affordabilityNotes;
    }

    public String getHighlights() {
        return highlights;
    }

    public void setHighlights(String highlights) {
        this.highlights = highlights;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public ZoneType getZoneType() {
        return zoneType;
    }

    public void setZoneType(ZoneType zoneType) {
        this.zoneType = zoneType;
    }

    /**
     * Utility: Convert highlights string to array
     * Used in Thymeleaf for creating badge buttons
     */
    public String[] getHighlightsArray() {
        if (highlights == null || highlights.isEmpty()) {
            return new String[]{};
        }
        return highlights.split(",\\s*");
    }
}
