package com.example.parkingbackend.dto;

import com.example.parkingbackend.domain.Manager;

import java.time.LocalTime;

public class ManagerDto {

    private String name;
    private String phone;
    private LocalTime onTime;
    private LocalTime offTime;

    public static ManagerDto from(Manager m) {
        ManagerDto dto = new ManagerDto();
        dto.name = m.getName();
        dto.phone = m.getPhone();
        dto.onTime = m.getOnTime();
        dto.offTime = m.getOffTime();
        return dto;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public LocalTime getOnTime() { return onTime; }
    public LocalTime getOffTime() { return offTime; }
}
