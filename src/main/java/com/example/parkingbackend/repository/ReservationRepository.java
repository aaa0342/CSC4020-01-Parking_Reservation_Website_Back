package com.example.parkingbackend.repository;

import com.example.parkingbackend.domain.ParkingSpace;
import com.example.parkingbackend.domain.Reservation;
import com.example.parkingbackend.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    long countBySpaceAndStartDateLessThanAndEndDateGreaterThan(
            ParkingSpace space,
            LocalDateTime endDate,
            LocalDateTime startDate
    );

    // 마이페이지용: 특정 사용자의 예약 목록 (시작시간 기준 최신순)
    List<Reservation> findByUserOrderByStartDateDesc(User user);
}
