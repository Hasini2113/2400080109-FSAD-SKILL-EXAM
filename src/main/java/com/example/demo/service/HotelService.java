package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Hotel;
import com.example.demo.repository.HotelRepository;

@Service
public class HotelService {

    @Autowired
    private HotelRepository repo;

    // POST operation
    public Hotel addHotel(Hotel hotel) {
        return repo.save(hotel);
    }

    // PUT operation
    public Hotel updateHotel(Hotel hotel) {
        return repo.save(hotel);
    }
}