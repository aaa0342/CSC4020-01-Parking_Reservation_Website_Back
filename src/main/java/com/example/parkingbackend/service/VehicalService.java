package com.example.parkingbackend.service;

import com.example.parkingbackend.domain.User;
import com.example.parkingbackend.domain.Vehical;
import com.example.parkingbackend.dto.VehicalCreateRequestDto;
import com.example.parkingbackend.dto.VehicalResponseDto;
import com.example.parkingbackend.repository.UserRepository;
import com.example.parkingbackend.repository.VehicalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class VehicalService {

    private final VehicalRepository vehicalRepository;
    private final UserRepository userRepository;

    public VehicalService(VehicalRepository vehicalRepository,
                          UserRepository userRepository) {
        this.vehicalRepository = vehicalRepository;
        this.userRepository = userRepository;
    }

    // 사용자 차량 목록 조회
    public List<VehicalResponseDto> getVehicalsByUser(Long userId) {
        return vehicalRepository.findByUserUserId(userId).stream()
                .map(VehicalResponseDto::fromEntity)
                .collect(Collectors.toList());
    }

    // 사용자 차량 등록
    public VehicalResponseDto addVehical(Long userId, VehicalCreateRequestDto dto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("존재하지 않는 사용자입니다. userId=" + userId));

        // PK 를 수동으로 생성 (max + 1)
        Vehical last = vehicalRepository.findTopByOrderByVehicalIdDesc();
        long nextId = Optional.ofNullable(last)
                .map(Vehical::getVehicalId)
                .orElse(0L) + 1L;

        Vehical vehical = new Vehical();
        vehical.setVehicalId(nextId);
        vehical.setUser(user);
        // 타입은 아직 UI 에서 안 받으니 일단 MEDIUM 으로 기본값 설정
        vehical.setType(Vehical.VehicalType.MEDIUM);
        vehical.setPlateNumber(dto.getCarNumber()); // carNumber -> plateNumber 매핑

        Vehical saved = vehicalRepository.save(vehical);
        return VehicalResponseDto.fromEntity(saved);
    }
}
