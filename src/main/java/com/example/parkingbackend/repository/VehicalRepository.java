package com.example.parkingbackend.repository;

import com.example.parkingbackend.domain.Vehical;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicalRepository extends JpaRepository<Vehical, Long> {

    // User 엔티티에서 PK 필드명이 userId 라고 가정
    List<Vehical> findByUserUserId(Long userId);

    // 수동 id 생성용 (가장 큰 id 찾기)
    Vehical findTopByOrderByVehicalIdDesc();
}
