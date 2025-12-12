package com.example.parkingbackend.service;

import com.example.parkingbackend.domain.LogEntry;
import com.example.parkingbackend.domain.Reservation;
import com.example.parkingbackend.domain.User;
import com.example.parkingbackend.dto.LogDto;
import com.example.parkingbackend.dto.LogEnterRequest;
import com.example.parkingbackend.dto.LogExitRequest;
import com.example.parkingbackend.repository.LogEntryRepository;
import com.example.parkingbackend.repository.ReservationRepository;
import com.example.parkingbackend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LogService {

    private final LogEntryRepository logEntryRepository;
    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;

    public LogService(LogEntryRepository logEntryRepository,
                      ReservationRepository reservationRepository,
                      UserRepository userRepository) {
        this.logEntryRepository = logEntryRepository;
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public LogDto enter(LogEnterRequest request) {
        Reservation reservation = reservationRepository.findById(request.getReservationId())
                .orElseThrow(() -> new IllegalArgumentException("예약을 찾을 수 없습니다."));

        LocalDateTime inTime;
        try {
            inTime = LocalDateTime.parse(request.getInTime());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("시간 형식이 올바르지 않습니다. ISO-8601 형식을 사용하세요.", e);
        }

        LogEntry log = new LogEntry();
        log.setLogId(System.currentTimeMillis());
        log.setReservation(reservation);
        log.setSpace(reservation.getSpace());
        log.setInTime(inTime);

        LogEntry saved = logEntryRepository.save(log);
        return LogDto.from(saved);
    }

    @Transactional
    public LogDto exit(LogExitRequest request) {
        LogEntry log = logEntryRepository.findById(request.getLogId())
                .orElseThrow(() -> new IllegalArgumentException("로그를 찾을 수 없습니다."));

        LocalDateTime outTime;
        try {
            outTime = LocalDateTime.parse(request.getOutTime());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("시간 형식이 올바르지 않습니다. ISO-8601 형식을 사용하세요.", e);
        }

        log.setOutTime(outTime);
        return LogDto.from(log);
    }

    @Transactional(readOnly = true)
    public List<LogDto> getRecentLogsForUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
        return logEntryRepository.findTop10ByUserOrderByInTimeDesc(user).stream()
                .map(LogDto::from)
                .collect(Collectors.toList());
    }
}
