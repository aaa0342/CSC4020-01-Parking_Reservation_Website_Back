package com.example.parkingbackend.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "parkingspace") // 실제 테이블명 소문자
public class ParkingSpace {

    @Id
    @Column(name = "spaceId")
    private Long spaceId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parkinglotId", nullable = false)
    private ParkingLot parkingLot;

    @Column(name = "floor", nullable = false)
    private Integer floor;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private SpaceType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private SpaceStatus status;

    @Column(name = "code", nullable = false, length = 10, unique = true)
    private String code;

    @Column(name = "update_at", nullable = false)
    private LocalDateTime updateAt;

    @Column(name = "can_res", nullable = false)
    private boolean canRes;

    public enum SpaceType {
        GENERAL, DISABLED, WOMEN, COMPACT, EV
    }

    public enum SpaceStatus {
        AVAILABLE, RESERVED, OCCUPIED, OUT_OF_SERVICE
    }

    public Long getSpaceId() { return spaceId; }
    public void setSpaceId(Long spaceId) { this.spaceId = spaceId; }

    public ParkingLot getParkingLot() { return parkingLot; }
    public void setParkingLot(ParkingLot parkingLot) { this.parkingLot = parkingLot; }

    public Integer getFloor() { return floor; }
    public void setFloor(Integer floor) { this.floor = floor; }

    public SpaceType getType() { return type; }
    public void setType(SpaceType type) { this.type = type; }

    public SpaceStatus getStatus() { return status; }
    public void setStatus(SpaceStatus status) { this.status = status; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public LocalDateTime getUpdateAt() { return updateAt; }
    public void setUpdateAt(LocalDateTime updateAt) { this.updateAt = updateAt; }

    public boolean isCanRes() { return canRes; }
    public void setCanRes(boolean canRes) { this.canRes = canRes; }
}
