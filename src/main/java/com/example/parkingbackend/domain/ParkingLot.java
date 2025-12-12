package com.example.parkingbackend.domain;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "parkinglot") // 실제 테이블명 소문자
public class ParkingLot {

    @Id
    @Column(name = "parkinglotId")
    private Long parkinglotId;

    @Column(name = "total", nullable = false)
    private Integer total;

    @Column(name = "name", nullable = false, length = 20)
    private String name;

    @Column(name = "lat")
    private Float lat;

    @Column(name = "long")
    private Float lng;

    @Column(name = "address", length = 20)
    private String address;

    @Column(name = "open_time")
    private LocalTime openTime;

    @Column(name = "end_time")
    private LocalTime endTime;

    public Long getParkinglotId() { return parkinglotId; }
    public void setParkinglotId(Long parkinglotId) { this.parkinglotId = parkinglotId; }

    public Integer getTotal() { return total; }
    public void setTotal(Integer total) { this.total = total; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Float getLat() { return lat; }
    public void setLat(Float lat) { this.lat = lat; }

    public Float getLng() { return lng; }
    public void setLng(Float lng) { this.lng = lng; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public LocalTime getOpenTime() { return openTime; }
    public void setOpenTime(LocalTime openTime) { this.openTime = openTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
}
