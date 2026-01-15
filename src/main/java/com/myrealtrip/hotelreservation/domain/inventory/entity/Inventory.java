package com.myrealtrip.hotelreservation.domain.inventory.entity;

import com.myrealtrip.hotelreservation.config.jpa.DefaultTimeStampEntity;
import com.myrealtrip.hotelreservation.domain.roomtype.entity.RoomType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@Entity
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Table(
        name = "inventory",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_inventory_room_type_date", columnNames = {"room_type_id", "stay_date"})
        },
        indexes = {
                @Index(name = "idx_inventory_room_type_id", columnList = "room_type_id"),
                @Index(name = "idx_inventory_stay_date", columnList = "stay_date")
        })
public class Inventory extends DefaultTimeStampEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_type_id", nullable = false)
    private RoomType roomType;

    @Column(name = "stay_date", nullable = false)
    private LocalDate stayDate;

    @Column(name = "total_count", nullable = false)
    private Integer totalCount;

    @Column(name = "available_count", nullable = false)
    private Integer availableCount;


    // 핵심: 재고 차감 로직
    public void decreaseAvailableCount(int rooms) {
        // SQL 스키마의 check 제약조건과 동일한 검증
        if (this.availableCount < rooms) {
            throw new IllegalStateException(
                    String.format("[%s] 날짜의 잔여 객실이 부족합니다. (현재: %d, 요청: %d)",
                            this.stayDate, this.availableCount, rooms)
            );
        }
        this.availableCount -= rooms;
    }

    // 예약 취소 시 사용되는 재고 복구 로직
    public void increaseAvailableCount(int rooms) {
        if (this.availableCount + rooms > this.totalCount) {
            throw new IllegalStateException("재고 복구량이 총 수량을 초과할 수 없습니다.");
        }
        this.availableCount += rooms;
    }
}
