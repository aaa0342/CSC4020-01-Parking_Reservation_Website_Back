package com.example.parkingbackend.repository;

import com.example.parkingbackend.domain.Blacklist;
import com.example.parkingbackend.domain.ParkingLot;
import com.example.parkingbackend.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlacklistRepository extends JpaRepository<Blacklist, Long> {

    boolean existsByParkingLotAndUserAndDeleteAtIsNull(ParkingLot parkingLot, User user);
}
