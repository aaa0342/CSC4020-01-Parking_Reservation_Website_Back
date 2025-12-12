// src/main/java/com/example/parkingbackend/dto/ReservationResponseDto.java
package com.example.parkingbackend.dto;

import java.time.LocalDateTime;

public class ReservationResponseDto {

    private Long reservationId;
    private Long parkingLotId;
    private String seatCode;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private Integer paymentAmount;

    public ReservationResponseDto(Long reservationId,
                                  Long parkingLotId,
                                  String seatCode,
                                  LocalDateTime startDateTime,
                                  LocalDateTime endDateTime,
                                  Integer paymentAmount) {
        this.reservationId = reservationId;
        this.parkingLotId = parkingLotId;
        this.seatCode = seatCode;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.paymentAmount = paymentAmount;
    }

    public Long getReservationId() {
        return reservationId;
    }

    public Long getParkingLotId() {
        return parkingLotId;
    }

    public String getSeatCode() {
        return seatCode;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public Integer getPaymentAmount() {
        return paymentAmount;
    }
}
