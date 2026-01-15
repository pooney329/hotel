package com.myrealtrip.hotelreservation.domain.inventory.repository.query;

import com.myrealtrip.hotelreservation.domain.inventory.entity.Inventory;
import com.myrealtrip.hotelreservation.domain.inventory.repository.query.dao.QRoomTypeInventoryDao;
import com.myrealtrip.hotelreservation.domain.inventory.repository.query.dao.RoomTypeInventoryDao;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.LockModeType;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.List;

import static com.myrealtrip.hotelreservation.domain.inventory.entity.QInventory.inventory;
import static com.myrealtrip.hotelreservation.domain.roomtype.entity.QRoomType.roomType;

@RequiredArgsConstructor
public class InventoryQueryRepositoryImpl implements InventoryQueryRepository {
    private final JPAQueryFactory jpaQueryFactory;


    @Override
    public List<RoomTypeInventoryDao> findAvailableRoomByHotelId(Long hotelId, List<LocalDate> stayDates, Integer roomCount) {
        return jpaQueryFactory
                .select(
                        new QRoomTypeInventoryDao(
                                inventory.roomType.id,
                                inventory.roomType.name,
                                inventory.availableCount.min().intValue(),
                                roomType.price
                        )
                )
                .from(inventory)
                .innerJoin(inventory.roomType, roomType)
                .where(
                        inventory.stayDate.in(stayDates),
                        inventory.availableCount.goe(roomCount)
                )
                .groupBy(inventory.roomType.id)
                .having(inventory.id.count().intValue().eq(stayDates.size()))
                .fetch();

    }

    // 예약 실행 시 비관적 락 획득 (SELECT ... FOR UPDATE)
    @Override
    public List<Inventory> findWithLock(Long roomTypeId, LocalDate start, LocalDate end) {
        return jpaQueryFactory
                .selectFrom(inventory)
                .where(
                        inventory.roomType.id.eq(roomTypeId),
                        inventory.stayDate.goe(start),
                        inventory.stayDate.lt(end)
                )
                .setLockMode(LockModeType.PESSIMISTIC_WRITE)
                .fetch();
    }
}
