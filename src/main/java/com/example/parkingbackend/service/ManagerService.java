package com.example.parkingbackend.service;

import com.example.parkingbackend.domain.Manager;
import com.example.parkingbackend.domain.ParkingLot;
import com.example.parkingbackend.dto.ManagerDto;
import com.example.parkingbackend.repository.ManagerRepository;
import com.example.parkingbackend.repository.ParkingLotRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ManagerService {

    private final ManagerRepository managerRepository;
    private final ParkingLotRepository parkingLotRepository;

    public ManagerService(ManagerRepository managerRepository, ParkingLotRepository parkingLotRepository) {
        this.managerRepository = managerRepository;
        this.parkingLotRepository = parkingLotRepository;
    }

    public ManagerDto getManagerForLot(Long parkingLotId) {
        ParkingLot lot = parkingLotRepository.findById(parkingLotId)
                .orElseThrow(() -> new IllegalArgumentException("주차장을 찾을 수 없습니다."));
        Manager manager = managerRepository.findByParkingLot(lot)
                .orElseThrow(() -> new IllegalArgumentException("등록된 관리자가 없습니다."));
        return ManagerDto.from(manager);
    }
}
