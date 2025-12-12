package com.example.parkingbackend.dto;

import com.example.parkingbackend.domain.ParkingSpace;

public class ParkingSpaceDto {

    private Long id;
    private String code;
    private int floor;
    private String type;
    /** parkingspace.can_res (온라인 예약 가능 여부) */
    private boolean canRes;
    /**
     * 선택한 시간대에 예약이 하나도 없고(canRes=true 인 경우에만),
     * 온라인 예약이 가능한지 여부
     */
    private boolean available;

    public static ParkingSpaceDto from(ParkingSpace space, boolean available) {
        ParkingSpaceDto dto = new ParkingSpaceDto();
        dto.id = space.getSpaceId();
        dto.code = space.getCode();
        dto.floor = space.getFloor();
        dto.type = space.getType() != null ? space.getType().name() : null;
        dto.canRes = space.isCanRes();
        dto.available = available;
        return dto;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public int getFloor() {
        return floor;
    }

    public String getType() {
        return type;
    }

    public boolean isCanRes() {
        return canRes;
    }

    public boolean isAvailable() {
        return available;
    }
}
