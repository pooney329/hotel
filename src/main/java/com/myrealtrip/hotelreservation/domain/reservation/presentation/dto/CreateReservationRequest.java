package com.myrealtrip.hotelreservation.domain.reservation.presentation.dto;

import com.myrealtrip.hotelreservation.domain.reservation.application.dto.CreateReservationDto;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateReservationRequest(
        @NotNull(message = "객실 ID는 필수입니다.")
        Long roomTypeId,
        @NotBlank(message = "투숙객 이름은 필수입니다.")
        String guestName,
        @NotNull(message = "체크인 날짜는 필수입니다.")
        @FutureOrPresent(message = "체크인 날짜는 오늘이거나 오늘 이후여야 합니다.")
        LocalDate checkIn,
        @NotNull(message = "체크아웃 날짜는 필수입니다.")
        @Future(message = "체크아웃 날짜는 내일 이후여야 합니다.")
        LocalDate checkOut,
        @Min(value = 1, message = "객실 수는 1개 이상이어야 합니다.")
        int roomCount,
        @Min(value = 1, message = "투숙객 수는 1명 이상이어야 합니다.")
        int guestCount) {
    public CreateReservationDto toDto() {
        return new CreateReservationDto(roomTypeId, guestName, checkIn, checkOut, roomCount, guestCount);
    }
}
