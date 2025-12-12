package com.example.parkingbackend.dto;

public class VehicalCreateRequestDto {

    // 프론트에서 보내는 이름 그대로 사용
    private String carNumber;
    private String model; // 현재는 사용 안 하지만, JSON 포맷 맞추기용

    public VehicalCreateRequestDto() {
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
