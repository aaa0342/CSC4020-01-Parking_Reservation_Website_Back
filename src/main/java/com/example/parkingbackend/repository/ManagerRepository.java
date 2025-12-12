package com.example.parkingbackend.repository;

import com.example.parkingbackend.domain.Manager;
import com.example.parkingbackend.domain.ParkingLot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ManagerRepository extends JpaRepository<Manager, Long> {

    Optional<Manager> findByParkingLot(ParkingLot parkingLot);
}
