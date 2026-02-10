package com.smartcity.smartcity.controller;

import com.smartcity.smartcity.model.Hotel;
import com.smartcity.smartcity.repository.HotelRepository;
import com.smartcity.smartcity.repository.ZoneRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/hotels")
public class AdminHotelController {

    private final HotelRepository hotelRepository;
    private final ZoneRepository zoneRepository;

    public AdminHotelController(HotelRepository hotelRepository,
                                ZoneRepository zoneRepository) {
        this.hotelRepository = hotelRepository;
        this.zoneRepository = zoneRepository;
    }

    // 1️⃣ LIST HOTELS
    @GetMapping
    public String listHotels(Model model) {
        model.addAttribute("hotels", hotelRepository.findAll());
        return "admin/hotel-list";
    }

    // 2️⃣ SHOW ADD FORM
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("hotel", new Hotel());
        model.addAttribute("zones", zoneRepository.findAll());
        return "admin/hotel-form";
    }

    // 3️⃣ SAVE / UPDATE HOTEL
    @PostMapping("/save")
    public String saveHotel(@ModelAttribute Hotel hotel) {
        hotelRepository.save(hotel);
        return "redirect:/admin/hotels";
    }

    // 4️⃣ EDIT HOTEL
    @GetMapping("/edit/{id}")
    public String editHotel(@PathVariable Long id, Model model) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid hotel id"));

        model.addAttribute("hotel", hotel);
        model.addAttribute("zones", zoneRepository.findAll());
        return "admin/hotel-form";
    }

    // 5️⃣ DELETE HOTEL
    @GetMapping("/delete/{id}")
    public String deleteHotel(@PathVariable Long id) {
        hotelRepository.deleteById(id);
        return "redirect:/admin/hotels";
    }
}
