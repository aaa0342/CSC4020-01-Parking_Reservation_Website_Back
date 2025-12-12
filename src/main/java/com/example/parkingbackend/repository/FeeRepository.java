package com.example.parkingbackend.repository;

import com.example.parkingbackend.domain.Fee;
import com.example.parkingbackend.domain.ParkingLot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FeeRepository extends JpaRepository<Fee, Long> {

    List<Fee> findByParkingLot(ParkingLot parkingLot);

    Optional<Fee> findTopByParkingLotOrderByUnitPriceAsc(ParkingLot parkingLot);
}
