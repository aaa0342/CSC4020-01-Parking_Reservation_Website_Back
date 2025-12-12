package com.example.parkingbackend.dto;

import com.example.parkingbackend.domain.LogEntry;

import java.time.LocalDateTime;

public class LogDto {

    private Long logId;
    private Long parkingLotId;
    private String parkingLotName;
    private String spaceCode;
    private LocalDateTime inTime;
    private LocalDateTime outTime;

    public static LogDto from(LogEntry log) {
        LogDto dto = new LogDto();
        dto.logId = log.getLogId();
        dto.parkingLotId = log.getSpace().getParkingLot().getParkinglotId();
        dto.parkingLotName = log.getSpace().getParkingLot().getName();
        dto.spaceCode = log.getSpace().getCode();
        dto.inTime = log.getInTime();
        dto.outTime = log.getOutTime();
        return dto;
    }

    public Long getLogId() { return logId; }
    public Long getParkingLotId() { return parkingLotId; }
    public String getParkingLotName() { return parkingLotName; }
    public String getSpaceCode() { return spaceCode; }
    public LocalDateTime getInTime() { return inTime; }
    public LocalDateTime getOutTime() { return outTime; }
}
