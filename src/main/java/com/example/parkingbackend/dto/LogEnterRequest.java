package com.example.parkingbackend.dto;

public class LogEnterRequest {

    private Long reservationId;
    private String inTime;

    public Long getReservationId() { return reservationId; }
    public void setReservationId(Long reservationId) { this.reservationId = reservationId; }

    public String getInTime() { return inTime; }
    public void setInTime(String inTime) { this.inTime = inTime; }
}
