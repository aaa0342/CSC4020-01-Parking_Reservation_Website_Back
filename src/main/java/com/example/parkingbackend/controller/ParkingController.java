package com.example.parkingbackend.controller;

import com.example.parkingbackend.dto.ManagerDto;
import com.example.parkingbackend.dto.ParkingLotDto;
import com.example.parkingbackend.dto.ParkingSpaceDto;
import com.example.parkingbackend.service.ManagerService;
import com.example.parkingbackend.service.ParkingSearchService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/parkinglots")
@CrossOrigin(origins = "*")
public class ParkingController {

    private final ParkingSearchService parkingSearchService;
    private final ManagerService managerService;

    public ParkingController(ParkingSearchService parkingSearchService,
                             ManagerService managerService) {
        this.parkingSearchService = parkingSearchService;
        this.managerService = managerService;
    }

    // 1. 이름/주소 검색
    @GetMapping("/search")
    public ResponseEntity<List<ParkingLotDto>> search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam("start")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam("end")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(parkingSearchService.searchByKeyword(query, start, end));
    }

    // 2,3. 지역별 검색 + 필터
    @GetMapping("/region")
    public ResponseEntity<List<ParkingLotDto>> searchByRegion(
            @RequestParam(required = false) String province,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String district,
            @RequestParam(required = false) String dong,
            @RequestParam("start")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam("end")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(parkingSearchService.searchByRegion(province, city, district, dong, start, end));
    }

    // 4. 지도 검색 (bounding box)
    @GetMapping("/map")
    public ResponseEntity<List<ParkingLotDto>> searchByMap(
            @RequestParam("minLat") Float minLat,
            @RequestParam("maxLat") Float maxLat,
            @RequestParam("minLng") Float minLng,
            @RequestParam("maxLng") Float maxLng,
            @RequestParam("start")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam("end")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(parkingSearchService.searchByMap(minLat, maxLat, minLng, maxLng, start, end));
    }

    // 5. 특정 주차장의 자리 정보 조회
    @GetMapping("/{parkingLotId}/spaces")
    public ResponseEntity<List<ParkingSpaceDto>> getSpaces(
            @PathVariable Long parkingLotId,
            @RequestParam("start")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam("end")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(parkingSearchService.getSpacesForLot(parkingLotId, start, end));
    }

    // 주차장 상세에서 관리자 정보 조회
    @GetMapping("/{parkingLotId}/manager")
    public ResponseEntity<ManagerDto> getManager(@PathVariable Long parkingLotId) {
        return ResponseEntity.ok(managerService.getManagerForLot(parkingLotId));
    }
}
