package com.smartcity.smartcity.controller;

import com.smartcity.smartcity.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HotelController {

    @Autowired
    private HotelRepository hotelRepository;

    @GetMapping("/hotels")
    public String viewHotels(Model model) {
        model.addAttribute("hotels", hotelRepository.findAll());
        return "pages/explore/hotels";
    }
}
