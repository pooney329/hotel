package com.myrealtrip.hotelreservation.domain.reservation.application;

import com.myrealtrip.hotelreservation.domain.hotel.entity.Hotel;
import com.myrealtrip.hotelreservation.domain.hotel.repository.HotelRepository;
import com.myrealtrip.hotelreservation.domain.inventory.entity.Inventory;
import com.myrealtrip.hotelreservation.domain.inventory.repository.InventoryRepository;
import com.myrealtrip.hotelreservation.domain.reservation.application.dto.CreateReservationDto;
import com.myrealtrip.hotelreservation.domain.reservation.entity.Reservation;
import com.myrealtrip.hotelreservation.domain.reservation.enums.ReservationStatus;
import com.myrealtrip.hotelreservation.domain.reservation.repository.ReservationRepository;
import com.myrealtrip.hotelreservation.domain.roomtype.entity.RoomType;
import com.myrealtrip.hotelreservation.domain.roomtype.repository.RoomTypeRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class ReservationServiceTest {

    @Autowired
    private ReservationService reservationService;
    @Autowired
    private TransactionTemplate transactionTemplate;
    @Autowired
    private ReservationRepository reservationRepository;
    @Autowired
    private InventoryRepository inventoryRepository;
    @Autowired
    private RoomTypeRepository roomTypeRepository;
    @Autowired
    private HotelRepository hotelRepository;


    private Hotel hotel;
    private RoomType roomType;
    private LocalDate checkIn = LocalDate.of(2026, 1, 20);
    private LocalDate checkOut = LocalDate.of(2026, 1, 22); // 2박

    @BeforeEach
    void setUp() {
        hotel = hotelRepository.save(Hotel.createHotel("test hotel"));
        roomType = roomTypeRepository.save(RoomType.builder().hotel(hotel).name("test room").price(100000L).capacity(2).build());
    }

    @Test
    @Transactional
    @DisplayName("예약 생성에 성공한다")
    void createReservation_success() {
        // given
        int initialStock = 5;
        createInventories(roomType, checkIn, checkOut, initialStock);
        int roomCountToReserve = 2;
        CreateReservationDto dto = new CreateReservationDto(roomType.getId(), "tester", checkIn, checkOut, roomCountToReserve, 2);

        // when
        Long reservationId = reservationService.createReservation(dto);

        // then
        Reservation reservation = reservationRepository.findByIdOrException(reservationId);
        assertThat(reservation.getStatus()).isEqualTo(ReservationStatus.CONFIRMED);
        assertThat(reservation.getTotalPrice()).isEqualTo(100000L * 2 * roomCountToReserve); // 가격 * 2박 * 2방

        List<Inventory> inventories = inventoryRepository.findAllByRoomTypeIdAndStayDateGreaterThanEqualAndStayDateLessThan(roomType.getId(), checkIn, checkOut);
        assertThat(inventories).allMatch(inv -> inv.getAvailableCount() == initialStock - roomCountToReserve);
    }

    @Test
    @Transactional
    @DisplayName("재고가 부족하면 예약 생성에 실패한다")
    void createReservation_fail_insufficientStock() {
        // given
        int initialStock = 1;
        createInventories(roomType, checkIn, checkOut, initialStock);
        int roomCountToReserve = 2; // 재고(1)보다 많이 요청
        CreateReservationDto dto = new CreateReservationDto(roomType.getId(), "tester", checkIn, checkOut, roomCountToReserve, 2);

        // when & then
        assertThatThrownBy(() -> reservationService.createReservation(dto))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("잔여 객실이 부족합니다");
    }

    @Test
    @Transactional
    @DisplayName("예약 취소에 성공한다")
    void cancelReservation_success() {
        // given
        int initialStock = 5;
        int roomCountToReserve = 2;
        createInventories(roomType, checkIn, checkOut, initialStock);
        CreateReservationDto createDto = new CreateReservationDto(roomType.getId(), "tester", checkIn, checkOut, roomCountToReserve, 2);
        Long reservationId = reservationService.createReservation(createDto);

        // when
        reservationService.cancelReservation(reservationId);

        // then
        Reservation reservation = reservationRepository.findByIdOrException(reservationId);
        assertThat(reservation.getStatus()).isEqualTo(ReservationStatus.CANCELED);

        List<Inventory> inventories = inventoryRepository.findAllByRoomTypeIdAndStayDateGreaterThanEqualAndStayDateLessThan(roomType.getId(), checkIn, checkOut);
        assertThat(inventories).allMatch(inv -> inv.getAvailableCount() == initialStock);
    }

    @Test
    @Transactional
    @DisplayName("이미 취소된 예약을 다시 취소하면 실패한다")
    void cancelReservation_fail_alreadyCanceled() {
        // given
        createInventories(roomType, checkIn, checkOut, 5);
        CreateReservationDto createDto = new CreateReservationDto(roomType.getId(), "tester", checkIn, checkOut, 1, 2);
        Long reservationId = reservationService.createReservation(createDto);
        reservationService.cancelReservation(reservationId);

        // when & then
        assertThatThrownBy(() -> reservationService.cancelReservation(reservationId))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("이미 취소된 예약입니다.");
    }



    @AfterEach
    void tearDown() {
        // 동시성 테스트는 롤백되지 않으므로 수동으로 데이터를 삭제해준다.
        reservationRepository.deleteAllInBatch();
        inventoryRepository.deleteAllInBatch();
        roomTypeRepository.deleteAllInBatch();
        hotelRepository.deleteAllInBatch();
    }

    private void createInventories(RoomType roomType, LocalDate start, LocalDate end, int count) {
        IntStream.range(0, (int) start.until(end).getDays())
                .forEach(i -> {
                    LocalDate stayDate = start.plusDays(i);
                    inventoryRepository.save(Inventory.builder()
                            .roomType(roomType)
                            .stayDate(stayDate)
                            .totalCount(count)
                            .availableCount(count)
                            .build());
                });
    }

    @Test
    @DisplayName("마지막 남은 방 1개를 동시에 여러명이 예약하면 1명만 성공한다")
    void createReservation_concurrency_test() throws InterruptedException {
        // given
        Long roomTypeId = transactionTemplate.execute(status -> {
            int initialStock = 1;
            createInventories(roomType, checkIn, checkOut, initialStock);
            return roomType.getId();
        });
        CreateReservationDto dto = new CreateReservationDto(roomTypeId, "tester", checkIn, checkOut, 1, 1);

        int threadCount = 5;
        var executorService = Executors.newFixedThreadPool(threadCount);
        var startLatch = new CountDownLatch(1);
        var doneLatch = new CountDownLatch(threadCount);

        final List<Long> successIds = Collections.synchronizedList(new ArrayList<>());
        final List<Throwable> failures = Collections.synchronizedList(new ArrayList<>());

        // when
        for (int i = 0; i < threadCount; i++) {
            executorService.execute(() -> {
                try {
                    startLatch.await();
                    Long reservationId = reservationService.createReservation(dto);
                    successIds.add(reservationId);
                } catch (Exception e) {
                    failures.add(e);
                } finally {
                    doneLatch.countDown();
                }
            });
        }

        startLatch.countDown();
        doneLatch.await();
        executorService.shutdown();

        // then
        List<Reservation> reservations = reservationRepository.findAll();
        List<Inventory> inventories = inventoryRepository.findAllByRoomTypeIdAndStayDateGreaterThanEqualAndStayDateLessThan(roomTypeId, checkIn, checkOut);

        assertThat(successIds.size()).isEqualTo(1);
        assertThat(failures.size()).isEqualTo(threadCount - 1);
        assertThat(failures).allMatch(e -> e instanceof IllegalStateException);
        assertThat(reservations.size()).isEqualTo(1);
        assertThat(inventories).allMatch(inv -> inv.getAvailableCount() == 0);
    }
}
