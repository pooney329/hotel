package com.myrealtrip.hotelreservation.domain.reservation.application.dto;

import com.myrealtrip.hotelreservation.domain.reservation.entity.Reservation;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReservationDetailDto(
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
) {
    // Entity를 Response로 변환하는 정적 팩토리 메서드
    public static ReservationDetailDto from(Reservation reservation) {
        return new ReservationDetailDto(
                reservation.getId(),
                reservation.getRoomType().getHotel().getName(),
                reservation.getRoomType().getName(),
                reservation.getGuestName(),
                reservation.getCheckIn(),
                reservation.getCheckOut(),
                reservation.getRoomCount(),
                reservation.getTotalPrice(),
                reservation.getStatus().name(),
                reservation.getCreatedAt()
        );
    }
}
