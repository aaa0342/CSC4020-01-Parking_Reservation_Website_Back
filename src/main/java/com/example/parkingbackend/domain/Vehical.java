package com.example.parkingbackend.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "vehicals")
public class Vehical {

    @Id
    @Column(name = "vehicalId")
    private Long vehicalId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId", nullable = false)
    @JsonIgnore
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private VehicalType type;

    @Column(name = "plate_number", nullable = false, length = 10, unique = true)
    private String plateNumber;

    public enum VehicalType {
        SMALL, MEDIUM, LARGE
    }

    public Long getVehicalId() { return vehicalId; }
    public void setVehicalId(Long vehicalId) { this.vehicalId = vehicalId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public VehicalType getType() { return type; }
    public void setType(VehicalType type) { this.type = type; }

    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }
}
