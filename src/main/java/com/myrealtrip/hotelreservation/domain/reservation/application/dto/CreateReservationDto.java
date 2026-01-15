package com.myrealtrip.hotelreservation.domain.reservation.application.dto;

import java.time.LocalDate;

public record CreateReservationDto(
        Long roomTypeId,
        String guestName,
        LocalDate checkIn,
        LocalDate checkOut,
        int roomCount,
        int guestCount
) {
}
