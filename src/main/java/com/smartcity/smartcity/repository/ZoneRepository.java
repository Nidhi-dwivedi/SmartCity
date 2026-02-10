package com.smartcity.smartcity.repository;

import com.smartcity.smartcity.model.Zone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ZoneRepository extends JpaRepository<Zone, Long> {

    // For future use (zone detail pages)
    Zone findByName(String name);

    Optional<Zone> findByNameIgnoreCase(String name);

    // Search zones by multiple lifestyle fields
    List<Zone> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrTaglineContainingIgnoreCaseOrBestForContainingIgnoreCase(
            String name,
            String description,
            String tagline,
            String bestFor
    );
}
