package com.myrealtrip.hotelreservation.domain.reservation.application.query;

import com.myrealtrip.hotelreservation.domain.reservation.application.dto.ReservationDetailDto;
import com.myrealtrip.hotelreservation.domain.reservation.entity.Reservation;
import com.myrealtrip.hotelreservation.domain.reservation.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional(readOnly = true)
@RequiredArgsConstructor
@Service
public class ReservationQueryService {
    private final ReservationRepository reservationRepository;

    @Transactional(readOnly = true)
    public ReservationDetailDto getReservation(Long id) {
        Reservation reservation = reservationRepository.findByIdOrException(id);
        return ReservationDetailDto.from(reservation);
    }
}
