package com.example.parkingbackend.dto;

import com.example.parkingbackend.domain.ParkingLot;

public class ParkingLotDto {

    private Long id;
    private String name;
    private String address;
    private Integer availableSpots;
    private Integer basePrice;

    public static ParkingLotDto from(ParkingLot lot, int availableSpots, int basePrice) {
        ParkingLotDto dto = new ParkingLotDto();
        dto.id = lot.getParkinglotId();
        dto.name = lot.getName();
        dto.address = lot.getAddress();
        dto.availableSpots = availableSpots;
        dto.basePrice = basePrice;
        return dto;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public Integer getAvailableSpots() { return availableSpots; }
    public Integer getBasePrice() { return basePrice; }
}
