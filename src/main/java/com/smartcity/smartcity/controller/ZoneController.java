package com.smartcity.smartcity.controller;

import com.smartcity.smartcity.repository.ZoneRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ZoneController {

    private final ZoneRepository zoneRepository;

    public ZoneController(ZoneRepository zoneRepository) {
        this.zoneRepository = zoneRepository;
    }

    @GetMapping("/zones")
    public String viewZones(Model model) {
        var zones = zoneRepository.findAll();
        boolean hasDelhiCore = zones.stream().anyMatch(z -> z.getZoneType() != null && "DELHI_CORE".equals(z.getZoneType().name()));
        boolean hasNcr = zones.stream().anyMatch(z -> z.getZoneType() != null && "NCR_COMMUTER".equals(z.getZoneType().name()));
        boolean hasUncategorized = zones.stream().anyMatch(z -> z.getZoneType() == null);

        model.addAttribute("zones", zones);
        model.addAttribute("hasDelhiCore", hasDelhiCore);
        model.addAttribute("hasNcr", hasNcr);
        model.addAttribute("hasUncategorized", hasUncategorized);
        return "pages/zones/index";
    }
}
