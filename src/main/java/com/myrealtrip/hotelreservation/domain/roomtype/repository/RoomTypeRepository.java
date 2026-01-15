package com.myrealtrip.hotelreservation.domain.roomtype.repository;

import com.myrealtrip.hotelreservation.domain.exception.NotFoundException;
import com.myrealtrip.hotelreservation.domain.hotel.entity.Hotel;
import com.myrealtrip.hotelreservation.domain.roomtype.entity.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomTypeRepository extends JpaRepository<RoomType, Long> {
    List<RoomType> findAllByHotelId(Long hotelId);

    default RoomType findByIdOrException(Long id) {
        return findById(id).orElseThrow(() -> new NotFoundException("ROO_TYPE_NOT_FOUND. id: %s".formatted(id)));
    }
}
