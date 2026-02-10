package com.smartcity.smartcity.repository;

import com.smartcity.smartcity.model.Hotel;
import com.smartcity.smartcity.model.Zone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

    // Used for zone pages
    List<Hotel> findByZone(Zone zone);

    // Search hotels by name or description
    List<Hotel> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String name, String description);
}
