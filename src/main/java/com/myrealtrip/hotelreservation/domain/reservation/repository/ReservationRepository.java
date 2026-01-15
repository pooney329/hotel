package com.myrealtrip.hotelreservation.domain.reservation.repository;

import com.myrealtrip.hotelreservation.domain.exception.NotFoundException;
import com.myrealtrip.hotelreservation.domain.reservation.entity.Reservation;
import com.myrealtrip.hotelreservation.domain.roomtype.entity.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    default Reservation findByIdOrException(Long id) {
        return findById(id).orElseThrow(() -> new NotFoundException("RESERVATION_NOT_FOUND. id: %s".formatted(id)));
    }
}
