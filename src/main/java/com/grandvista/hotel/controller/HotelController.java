
package com.grandvista.hotel.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.grandvista.hotel.entity.Hotel;
import com.grandvista.hotel.repository.HotelRepository;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    private final HotelRepository repository;

    public HotelController(HotelRepository repository) {
        this.repository = repository;
    }

    // CREATE - Add hotel
    @PostMapping
    public Hotel addHotel(@RequestBody Hotel hotel) {
        return repository.save(hotel);
    }

    // READ - Display all hotels
    @GetMapping
    public List<Hotel> getHotels() {
        return repository.findAll();
    }

    // READ - Display hotel by ID
    @GetMapping("/{id}")
    public Hotel getHotel(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE - Update hotel
    @PutMapping("/{id}")
    public Hotel updateHotel(@PathVariable Long id,
                             @RequestBody Hotel hotel) {

        Hotel oldHotel = repository.findById(id).orElse(null);

        if (oldHotel != null) {
            oldHotel.setName(hotel.getName());
            oldHotel.setLocation(hotel.getLocation());
            oldHotel.setDescription(hotel.getDescription());

            return repository.save(oldHotel);
        }

        return null;
    }

    // DELETE - Delete hotel
    @DeleteMapping("/{id}")
    public String deleteHotel(@PathVariable Long id) {
        repository.deleteById(id);
        return "Hotel deleted successfully";
    }
}
