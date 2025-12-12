package com.example.parkingbackend.dto;

import com.example.parkingbackend.domain.Reservation;

import java.time.LocalDateTime;

public class ReservationDto {

    private Long id;
    private Long parkingLotId;
    private String parkingLotName;
    private String parkingLotAddress;
    private String spaceCode;
    private LocalDateTime reservedDate;
    private LocalDateTime usageStart;
    private LocalDateTime usageEnd;
    private Integer estPrice;

    public static ReservationDto from(Reservation r) {
        ReservationDto dto = new ReservationDto();
        dto.id = r.getReservationId();
        dto.parkingLotId = r.getSpace().getParkingLot().getParkinglotId();
        dto.parkingLotName = r.getSpace().getParkingLot().getName();
        dto.parkingLotAddress = r.getSpace().getParkingLot().getAddress();
        dto.spaceCode = r.getSpace().getCode();
        dto.reservedDate = r.getRegisterDate();
        dto.usageStart = r.getStartDate();
        dto.usageEnd = r.getEndDate();
        dto.estPrice = r.getEstPrice();
        return dto;
    }

    public Long getId() { return id; }
    public Long getParkingLotId() { return parkingLotId; }
    public String getParkingLotName() { return parkingLotName; }
    public String getParkingLotAddress() { return parkingLotAddress; }
    public String getSpaceCode() { return spaceCode; }
    public LocalDateTime getReservedDate() { return reservedDate; }
    public LocalDateTime getUsageStart() { return usageStart; }
    public LocalDateTime getUsageEnd() { return usageEnd; }
    public Integer getEstPrice() { return estPrice; }
}
