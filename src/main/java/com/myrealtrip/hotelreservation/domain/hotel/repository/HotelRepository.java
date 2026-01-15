package com.myrealtrip.hotelreservation.domain.hotel.repository;

import com.myrealtrip.hotelreservation.domain.exception.NotFoundException;
import com.myrealtrip.hotelreservation.domain.hotel.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    default Hotel findByIdOrException(Long id) {
        return findById(id).orElseThrow(() -> new NotFoundException("HOTEL_NOT_FOUND. id: %s".formatted(id)));
    }
}
