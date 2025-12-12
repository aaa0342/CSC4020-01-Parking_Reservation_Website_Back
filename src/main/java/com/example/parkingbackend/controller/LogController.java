package com.example.parkingbackend.controller;

import com.example.parkingbackend.dto.LogDto;
import com.example.parkingbackend.dto.LogEnterRequest;
import com.example.parkingbackend.dto.LogExitRequest;
import com.example.parkingbackend.service.LogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LogController {

    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    // 입차 로그 생성
    @PostMapping("/logs/enter")
    public ResponseEntity<LogDto> enter(@RequestBody LogEnterRequest request) {
        return ResponseEntity.ok(logService.enter(request));
    }

    // 출차 시간 기록
    @PostMapping("/logs/exit")
    public ResponseEntity<LogDto> exit(@RequestBody LogExitRequest request) {
        return ResponseEntity.ok(logService.exit(request));
    }

    // 마이페이지: 최근 이용한 주차장/자리 (log 기반)
    @GetMapping("/users/{userId}/logs")
    public ResponseEntity<List<LogDto>> recentLogs(@PathVariable Long userId) {
        return ResponseEntity.ok(logService.getRecentLogsForUser(userId));
    }
}
