package com.myrealtrip.hotelreservation.domain.reservation.application;

import com.myrealtrip.hotelreservation.domain.inventory.application.InventoryService;
import com.myrealtrip.hotelreservation.domain.inventory.policy.StayDatePolicy;
import com.myrealtrip.hotelreservation.domain.reservation.application.dto.CreateReservationDto;
import com.myrealtrip.hotelreservation.domain.reservation.entity.Reservation;
import com.myrealtrip.hotelreservation.domain.reservation.repository.ReservationRepository;
import com.myrealtrip.hotelreservation.domain.roomtype.entity.RoomType;
import com.myrealtrip.hotelreservation.domain.roomtype.repository.RoomTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class ReservationService {
    private final InventoryService inventoryService;
    private final ReservationRepository reservationRepository;
    private final RoomTypeRepository roomTypeRepository;
    private final StayDatePolicy stayDatePolicy;

    @Transactional
    public Long createReservation(CreateReservationDto dto) {
        // 1. 룸타입 정보 조회 (단가 확인을 위해 필요)
        RoomType roomType = roomTypeRepository.findByIdOrException(dto.roomTypeId());

        // 2. 재고 차감 (내부에서 재고 확인 및 비관적 락 처리)
        inventoryService.decreaseStock(dto.roomTypeId(), dto.checkIn(), dto.checkOut(), dto.roomCount());

        // 3. 박수 계산
        long nights = stayDatePolicy.toStayDates(dto.checkIn(), dto.checkOut()).size();

        // 4. 총 가격 계산 (단가 * 박수 * 객실 수)
        long totalPrice = roomType.getPrice() * nights * dto.roomCount();

        // 5. 예약 엔티티 생성 및 저장
        Reservation reservation = Reservation.createReservation(roomType, dto.guestName(), dto.checkIn(), dto.checkOut(), dto.roomCount(), totalPrice);
        return reservationRepository
                .save(reservation)
                .getId();
    }


    /**
     * 예약 취소 기능
     */
    @Transactional
    public void cancelReservation(Long reservationId) {
        // 1. 예약 정보 조회 및 취소 가능 여부 확인
        Reservation reservation = reservationRepository.findByIdOrException(reservationId);
        reservation.checkCancellable(); // 엔티티에 위임

        // 2. 재고 복구
        inventoryService.increaseStock(
                reservation.getRoomType().getId(),
                reservation.getCheckIn(),
                reservation.getCheckOut(),
                reservation.getRoomCount());

        // 3. 예약 상태 변경 (CONFIRMED -> CANCELED)
        reservation.cancel();
    }
}
