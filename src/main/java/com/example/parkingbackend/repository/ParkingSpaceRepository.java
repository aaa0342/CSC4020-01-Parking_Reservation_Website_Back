package com.example.parkingbackend.repository;

import com.example.parkingbackend.domain.ParkingLot;
import com.example.parkingbackend.domain.ParkingSpace;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParkingSpaceRepository extends JpaRepository<ParkingSpace, Long> {

    List<ParkingSpace> findByParkingLotAndCanResTrue(ParkingLot parkingLot);

    List<ParkingSpace> findByParkingLot(ParkingLot parkingLot);

    Optional<ParkingSpace> findByParkingLotAndCode(ParkingLot parkingLot, String code);

}
