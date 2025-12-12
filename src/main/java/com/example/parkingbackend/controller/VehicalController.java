package com.example.parkingbackend.controller;

import com.example.parkingbackend.dto.VehicalCreateRequestDto;
import com.example.parkingbackend.dto.VehicalResponseDto;
import com.example.parkingbackend.service.VehicalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class VehicalController {

    private final VehicalService vehicalService;

    public VehicalController(VehicalService vehicalService) {
        this.vehicalService = vehicalService;
    }

    /**
     * 사용자 차량 목록 조회
     *  GET /api/users/{userId}/vehicals
     */
    @GetMapping("/users/{userId}/vehicals")
    public ResponseEntity<List<VehicalResponseDto>> getVehicals(@PathVariable Long userId) {
        List<VehicalResponseDto> list = vehicalService.getVehicalsByUser(userId);
        return ResponseEntity.ok(list);
    }

    @PostMapping("/users/{userId}/vehicals")
    public ResponseEntity<VehicalResponseDto> addVehical(
            @PathVariable Long userId,
            @RequestBody VehicalCreateRequestDto request
    ) {
        VehicalResponseDto created = vehicalService.addVehical(userId, request);
        return ResponseEntity.ok(created);
    }
}
