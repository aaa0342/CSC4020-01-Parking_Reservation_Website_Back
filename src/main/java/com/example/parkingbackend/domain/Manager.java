package com.example.parkingbackend.domain;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "manager")
public class Manager {

    @Id
    @Column(name = "managerId")
    private Long managerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parkinglotId", nullable = false)
    private ParkingLot parkingLot;

    @Column(name = "name", nullable = false, length = 5)
    private String name;

    @Column(name = "phone", length = 11)
    private String phone;

    @Column(name = "on_time")
    private LocalTime onTime;

    @Column(name = "off_time")
    private LocalTime offTime;

    public Long getManagerId() { return managerId; }
    public void setManagerId(Long managerId) { this.managerId = managerId; }

    public ParkingLot getParkingLot() { return parkingLot; }
    public void setParkingLot(ParkingLot parkingLot) { this.parkingLot = parkingLot; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LocalTime getOnTime() { return onTime; }
    public void setOnTime(LocalTime onTime) { this.onTime = onTime; }

    public LocalTime getOffTime() { return offTime; }
    public void setOffTime(LocalTime offTime) { this.offTime = offTime; }
}
