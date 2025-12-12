// src/main/java/com/example/parkingbackend/service/ReservationService.java
package com.example.parkingbackend.service;

import com.example.parkingbackend.domain.Fee;
import com.example.parkingbackend.domain.ParkingLot;
import com.example.parkingbackend.domain.ParkingSpace;
import com.example.parkingbackend.domain.Reservation;
import com.example.parkingbackend.domain.User;
import com.example.parkingbackend.domain.Vehical;
import com.example.parkingbackend.dto.ReservationDto;
import com.example.parkingbackend.dto.ReservationRequestDto;
import com.example.parkingbackend.repository.BlacklistRepository;
import com.example.parkingbackend.repository.FeeRepository;
import com.example.parkingbackend.repository.ParkingLotRepository;
import com.example.parkingbackend.repository.ParkingSpaceRepository;
import com.example.parkingbackend.repository.ReservationRepository;
import com.example.parkingbackend.repository.UserRepository;
import com.example.parkingbackend.repository.VehicalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final ParkingSpaceRepository parkingSpaceRepository;
    private final VehicalRepository vehicalRepository;
    private final BlacklistRepository blacklistRepository;
    private final FeeRepository feeRepository;
    private final ParkingLotRepository parkingLotRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              UserRepository userRepository,
                              ParkingSpaceRepository parkingSpaceRepository,
                              VehicalRepository vehicalRepository,
                              BlacklistRepository blacklistRepository,
                              FeeRepository feeRepository,
                              ParkingLotRepository parkingLotRepository) {
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.parkingSpaceRepository = parkingSpaceRepository;
        this.vehicalRepository = vehicalRepository;
        this.blacklistRepository = blacklistRepository;
        this.feeRepository = feeRepository;
        this.parkingLotRepository = parkingLotRepository;
    }

    @Transactional
    public ReservationDto createReservation(ReservationRequestDto request) {
        // 1) 사용자 조회
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

        // 2) 주차장 조회
        ParkingLot lot = parkingLotRepository.findById(request.getParkingLotId())
                .orElseThrow(() -> new IllegalArgumentException("주차장을 찾을 수 없습니다."));

        // 3) 주차 공간 조회
        ParkingSpace space = parkingSpaceRepository
                .findByParkingLotAndCode(lot, request.getSeatCode())
                .orElseThrow(() -> new IllegalArgumentException("주차 자리를 찾을 수 없습니다."));

        // 4) 블랙리스트 체크
        boolean blacklisted = blacklistRepository
                .existsByParkingLotAndUserAndDeleteAtIsNull(lot, user);
        if (blacklisted) {
            throw new IllegalStateException("해당 주차장에서 예약이 제한된 사용자입니다.");
        }

        // 5) 차량 조회 (NOT NULL 제약 때문에 반드시 필요)
        Vehical vehical = null;
        if (request.getVehicalId() != null) {
            vehical = vehicalRepository.findById(request.getVehicalId())
                    .orElseThrow(() -> new IllegalArgumentException("차량을 찾을 수 없습니다."));
        } else {
            throw new IllegalArgumentException("차량 정보가 필요합니다.");
        }

        // 6) 시간 검증
        LocalDateTime start = request.getStartDateTime();
        LocalDateTime end = request.getEndDateTime();

        if (start == null || end == null) {
            throw new IllegalArgumentException("시작/종료 시간이 비어 있습니다.");
        }
        if (!end.isAfter(start)) {
            throw new IllegalArgumentException("종료 시간이 시작 시간보다 이후여야 합니다.");
        }

        // 7) 중복 예약 체크
        long overlap = reservationRepository
                .countBySpaceAndStartDateLessThanAndEndDateGreaterThan(space, end, start);
        if (overlap > 0) {
            throw new IllegalStateException("이미 예약된 시간입니다.");
        }

        // 8) 요금 계산
        int price;
        if (request.getPaymentAmount() != null && request.getPaymentAmount() > 0) {
            price = request.getPaymentAmount();
        } else {
            price = calculatePrice(lot, start, end);
        }

        // 9) 예약 엔티티 생성 및 저장
        Reservation reservation = new Reservation();
        reservation.setReservationId(System.currentTimeMillis());
        reservation.setUser(user);
        reservation.setSpace(space);
        reservation.setVehical(vehical); // ★ 이제 null 아님
        reservation.setRegisterDate(LocalDateTime.now());
        reservation.setStartDate(start);
        reservation.setEndDate(end);
        reservation.setEstPrice(price);

        Reservation saved = reservationRepository.save(reservation);
        return ReservationDto.from(saved);
    }

    private int calculatePrice(ParkingLot lot, LocalDateTime start, LocalDateTime end) {
        long minutes = Duration.between(start, end).toMinutes();
        if (minutes <= 0) return 0;

        Fee fee = feeRepository.findTopByParkingLotOrderByUnitPriceAsc(lot)
                .orElse(null);
        if (fee == null) {
            return (int) minutes * 10;
        }

        Integer unitMinObj = fee.getUnitMin();
        Integer unitPriceObj = fee.getUnitPrice();
        Integer afterPriceObj = fee.getAfterPrice();

        int unitMin = (unitMinObj != null && unitMinObj > 0) ? unitMinObj : 60;
        int unitPrice = (unitPriceObj != null) ? unitPriceObj : 0;
        int afterPrice = (afterPriceObj != null) ? afterPriceObj : unitPrice;

        long units = (minutes + unitMin - 1) / unitMin;

        if (units <= 1 || afterPrice <= 0) {
            return (int) units * unitPrice;
        } else {
            return unitPrice + (int) (units - 1) * afterPrice;
        }
    }

    @Transactional(readOnly = true)
    public List<ReservationDto> getReservationsForUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
        return reservationRepository.findByUserOrderByStartDateDesc(user).stream()
                .map(ReservationDto::from)
                .collect(Collectors.toList());
    }
}
