package com.myrealtrip.hotelreservation.domain.inventory.repository;

import com.myrealtrip.hotelreservation.domain.inventory.entity.Inventory;
import com.myrealtrip.hotelreservation.domain.inventory.repository.query.InventoryQueryRepository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface InventoryRepository extends JpaRepository<Inventory, Long>, InventoryQueryRepository {
    List<Inventory> findAllByRoomTypeIdAndStayDateGreaterThanEqualAndStayDateLessThan(Long roomTypeId, LocalDate start, LocalDate end);
}
