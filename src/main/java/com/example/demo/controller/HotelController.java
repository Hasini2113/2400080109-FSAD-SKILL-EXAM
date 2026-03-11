package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Hotel;
import com.example.demo.service.HotelService;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    @Autowired
    private HotelService service;

    // POST request
    @PostMapping("/add")
    public Hotel addHotel(@RequestBody Hotel hotel) {
        return service.addHotel(hotel);
    }

    // PUT request
    @PutMapping("/update")
    public Hotel updateHotel(@RequestBody Hotel hotel) {
        return service.updateHotel(hotel);
    }
}