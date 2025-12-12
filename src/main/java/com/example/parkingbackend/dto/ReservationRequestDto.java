// src/main/java/com/example/parkingbackend/dto/ReservationRequestDto.java
package com.example.parkingbackend.dto;

import java.time.LocalDateTime;

public class ReservationRequestDto {

    private Long userId;
    private Long parkingLotId;
    private String seatCode;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private Integer paymentAmount;
    private String paymentMethod;
    private Long vehicalId; // 추가: 선택한 차량 ID

    public ReservationRequestDto() {
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getParkingLotId() {
        return parkingLotId;
    }

    public void setParkingLotId(Long parkingLotId) {
        this.parkingLotId = parkingLotId;
    }

    public String getSeatCode() {
        return seatCode;
    }

    public void setSeatCode(String seatCode) {
        this.seatCode = seatCode;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(LocalDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public Integer getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(Integer paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Long getVehicalId() {
        return vehicalId;
    }

    public void setVehicalId(Long vehicalId) {
        this.vehicalId = vehicalId;
    }
}
