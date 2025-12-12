package com.example.parkingbackend.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "fee")
public class Fee {

    @Id
    @Column(name = "feeId")
    private Long feeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parkinglotId", nullable = false)
    private ParkingLot parkingLot;

    @Column(name = "unit_price", nullable = false)
    private Integer unitPrice;

    @Column(name = "unit_min", nullable = false)
    private Integer unitMin;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private FeeType type;

    @Column(name = "after_price", nullable = false)
    private Integer afterPrice;

    public enum FeeType {
        DAY, NIGHT, holiday
    }

    public Long getFeeId() { return feeId; }
    public void setFeeId(Long feeId) { this.feeId = feeId; }

    public ParkingLot getParkingLot() { return parkingLot; }
    public void setParkingLot(ParkingLot parkingLot) { this.parkingLot = parkingLot; }

    public Integer getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Integer unitPrice) { this.unitPrice = unitPrice; }

    public Integer getUnitMin() { return unitMin; }
    public void setUnitMin(Integer unitMin) { this.unitMin = unitMin; }

    public FeeType getType() { return type; }
    public void setType(FeeType type) { this.type = type; }

    public Integer getAfterPrice() { return afterPrice; }
    public void setAfterPrice(Integer afterPrice) { this.afterPrice = afterPrice; }
}
