package com.example.parkingbackend.dto;

import com.example.parkingbackend.domain.Vehical;

public class VehicalResponseDto {

    private Long vehicalId;
    private String carNumber; // plateNumber 매핑
    private String model;     // 현재는 null

    public VehicalResponseDto() {
    }

    public VehicalResponseDto(Long vehicalId, String carNumber, String model) {
        this.vehicalId = vehicalId;
        this.carNumber = carNumber;
        this.model = model;
    }

    public static VehicalResponseDto fromEntity(Vehical vehical) {
        return new VehicalResponseDto(
                vehical.getVehicalId(),
                vehical.getPlateNumber(),
                null // 엔티티에 model 이 없으니 일단 null
        );
    }

    public Long getVehicalId() {
        return vehicalId;
    }

    public void setVehicalId(Long vehicalId) {
        this.vehicalId = vehicalId;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
