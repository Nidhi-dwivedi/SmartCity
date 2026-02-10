package com.smartcity.smartcity.repository;

import com.smartcity.smartcity.model.Cafe;
import com.smartcity.smartcity.model.Zone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CafeRepository extends JpaRepository<Cafe, Long> {
    List<Cafe> findByZone(Zone zone);

    // Search cafes by name or description
    List<Cafe> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String name, String description);
}
