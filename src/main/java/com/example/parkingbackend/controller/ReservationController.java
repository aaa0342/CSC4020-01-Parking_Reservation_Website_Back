package com.example.parkingbackend.controller;

import com.example.parkingbackend.dto.ReservationDto;
import com.example.parkingbackend.dto.ReservationRequestDto;
import com.example.parkingbackend.service.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    /**
     * 6. 예약 생성
     */
    @PostMapping("/reservations")
    public ResponseEntity<?> reserve(@RequestBody ReservationRequestDto request) {
        try {
            ReservationDto dto = reservationService.createReservation(request);
            return ResponseEntity.ok(dto);
        } catch (IllegalStateException | IllegalArgumentException e) {
            // 비즈니스 로직 예외는 400으로 내려주고, 메시지는 그대로 응답 본문으로 전달
            // 예: "해당 주차장에서 예약이 제한된 사용자입니다."
            //     "이미 예약된 시간입니다."
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 7. 마이페이지: 해당 사용자 예약 목록
     */
    @GetMapping("/users/{userId}/reservations")
    public ResponseEntity<List<ReservationDto>> reservationsForUser(@PathVariable Long userId) {
        return ResponseEntity.ok(reservationService.getReservationsForUser(userId));
    }
}
