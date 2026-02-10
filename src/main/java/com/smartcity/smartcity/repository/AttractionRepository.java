package com.smartcity.smartcity.repository;

import com.smartcity.smartcity.model.Attraction;
import com.smartcity.smartcity.model.Zone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttractionRepository extends JpaRepository<Attraction, Long> {
    List<Attraction> findByZone(Zone zone);

    // Search attractions by name or description
    List<Attraction> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String name, String description);
}
