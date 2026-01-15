package com.myrealtrip.hotelreservation.domain.reservation.presentation;

import com.myrealtrip.hotelreservation.common.dto.base.Response;
import com.myrealtrip.hotelreservation.domain.reservation.application.ReservationService;
import com.myrealtrip.hotelreservation.domain.reservation.application.query.ReservationQueryService;
import com.myrealtrip.hotelreservation.domain.reservation.presentation.dto.CreateReservationRequest;
import com.myrealtrip.hotelreservation.domain.reservation.presentation.dto.ReservationDetailResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;
    private final ReservationQueryService reservationQueryService;

    /**
     * 예약 생성
     */
    @PostMapping
    public Response<Long> createReservation(@Valid @RequestBody CreateReservationRequest request) {
        Long reservationId = reservationService.createReservation(request.toDto());
        return Response.success(reservationId);
    }


    /**
     * 예약 조회
     */
    @GetMapping("/{id}")
    public Response<ReservationDetailResponse> getReservation(@PathVariable(value = "id") Long id) {
        return Response.success(ReservationDetailResponse.from(reservationQueryService.getReservation(id)));
    }

    /**
     * 예약 취소
     */
    @PostMapping("/{id}/cancel")
    public Response<Void> cancelReservation(@PathVariable(value = "id") Long id) {
        reservationService.cancelReservation(id);
        return Response.success();
    }
}
