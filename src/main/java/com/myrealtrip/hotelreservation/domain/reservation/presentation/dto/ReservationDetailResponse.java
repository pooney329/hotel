package com.myrealtrip.hotelreservation.domain.reservation.presentation.dto;

import com.myrealtrip.hotelreservation.domain.reservation.application.dto.ReservationDetailDto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReservationDetailResponse(
        Long reservationId,
        String hotelName,
        String roomTypeName,
        String guestName,
        LocalDate checkIn,
        LocalDate checkOut,
        int roomCount,
        long totalPrice,
        String status,
        LocalDateTime createdAt
)
{
    public static ReservationDetailResponse from(ReservationDetailDto reservationDetailDto) {
        return new ReservationDetailResponse(
                reservationDetailDto.reservationId(),
                reservationDetailDto.hotelName(),
                reservationDetailDto.roomTypeName(),
                reservationDetailDto.guestName(),
                reservationDetailDto.checkIn(),
                reservationDetailDto.checkOut(),
                reservationDetailDto.roomCount(),
                reservationDetailDto.totalPrice(),
                reservationDetailDto.status(),
                reservationDetailDto.createdAt()
        );
    }

}
