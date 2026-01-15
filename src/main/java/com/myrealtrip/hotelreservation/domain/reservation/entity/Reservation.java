package com.myrealtrip.hotelreservation.domain.reservation.entity;

import com.myrealtrip.hotelreservation.config.jpa.DefaultTimeStampEntity;
import com.myrealtrip.hotelreservation.domain.reservation.enums.ReservationStatus;
import com.myrealtrip.hotelreservation.domain.roomtype.entity.RoomType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "reservation", indexes = {
        @Index(name = "idx_reservation_status", columnList = "status"),
        @Index(name = "idx_reservation_check_in_out", columnList = "check_in, check_out")
})
public class Reservation extends DefaultTimeStampEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    /* =========================
//       식별 / 연관 정보
//       ========================= */
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "hotel_id", nullable = false)
//    private Hotel hotel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_type_id", nullable = false)
    private RoomType roomType;

    @Column(name = "guest_name", nullable = false, length = 80)
    private String guestName;

    @Column(name = "check_in", nullable = false)
    private LocalDate checkIn;

    @Column(name = "check_out", nullable = false)
    private LocalDate checkOut;

    @Column(nullable = false)
    private int roomCount; // 예약한 객실 수 (재고 차감 기준)

    @Column(name = "total_price", nullable = false)
    private long totalPrice; // 총 예약 금액

    /* =========================
       상태
       ========================= */

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ReservationStatus status;

    @Column(name = "canceled_at")
    private LocalDateTime canceledAt;


    @Builder(access = AccessLevel.PRIVATE)
    private Reservation(RoomType roomType, String guestName, LocalDate checkIn,
                       LocalDate checkOut, int roomCount, long totalPrice) {
        this.roomType = roomType;
        this.guestName = guestName;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.roomCount = roomCount;
        this.totalPrice = totalPrice;
        this.status = ReservationStatus.CONFIRMED;
    }

    public static Reservation createReservation(RoomType roomType, String guestName, LocalDate checkIn,
                                         LocalDate checkOut, int roomCount, long totalPrice) {
        return Reservation.builder()
                .roomType(roomType)
                .guestName(guestName)
                .checkIn(checkIn)
                .checkOut(checkOut)
                .roomCount(roomCount)
                .totalPrice(totalPrice)
                .build();
    }

    public void checkCancellable() {
        if (this.status == ReservationStatus.CANCELED) {
            throw new IllegalStateException("이미 취소된 예약입니다.");
        }
    }

    public void cancel() {
        this.status = ReservationStatus.CANCELED;
        this.canceledAt = LocalDateTime.now();
    }

}
