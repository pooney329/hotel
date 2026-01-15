package com.myrealtrip.hotelreservation.domain.inventory.application;

import com.myrealtrip.hotelreservation.domain.inventory.entity.Inventory;
import com.myrealtrip.hotelreservation.domain.inventory.policy.StayDatePolicy;
import com.myrealtrip.hotelreservation.domain.inventory.repository.InventoryRepository;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryService {

  private final InventoryRepository inventoryRepository;
  private final StayDatePolicy stayDatePolicy;

  @Transactional
  public void decreaseStock(Long roomTypeId, LocalDate checkIn, LocalDate checkOut, int roomCount) {
    long nights = stayDatePolicy.toStayDates(checkIn, checkOut).size();
    List<Inventory> inventories = inventoryRepository.findWithLock(roomTypeId, checkIn, checkOut);

    if (inventories.size() != nights) {
      throw new IllegalStateException("해당 기간에 빈 방이 없습니다.");
    }

    for (Inventory inv : inventories) {
      inv.decreaseAvailableCount(roomCount);
    }
  }

  @Transactional
  public void increaseStock(Long roomTypeId, LocalDate checkIn, LocalDate checkOut, int roomCount) {
    List<Inventory> inventories = inventoryRepository.findWithLock(roomTypeId, checkIn, checkOut);
    for (Inventory inventory : inventories) {
      inventory.increaseAvailableCount(roomCount);
    }
  }
}
