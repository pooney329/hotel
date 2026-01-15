package com.myrealtrip.hotelreservation.domain.inventory.repository.query;

import com.myrealtrip.hotelreservation.domain.inventory.entity.Inventory;
import com.myrealtrip.hotelreservation.domain.inventory.repository.query.dao.RoomTypeInventoryDao;

import java.time.LocalDate;
import java.util.List;

public interface InventoryQueryRepository {
    List<RoomTypeInventoryDao> findAvailableRoomByHotelId(Long hotelId, List<LocalDate> stayDates, Integer roomCount);
    List<Inventory> findWithLock(Long roomTypeId, LocalDate start, LocalDate end);

}
