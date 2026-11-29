package com.grandvista.hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grandvista.hotel.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

}