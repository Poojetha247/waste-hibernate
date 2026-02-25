package com.waste.bean;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "PICKUP_TBL")
public class Pickup {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pickup_seq")
    @SequenceGenerator(name = "pickup_seq", sequenceName = "PICKUP_SEQ", allocationSize = 1)
    @Column(name = "PICKUP_ID")
    private Long pickupId;

    @ManyToOne
    @JoinColumn(name = "ZONE_ID")
    private Zone zone;

    @ManyToOne
    @JoinColumn(name = "VEHICLE_ID")
    private Vehicle vehicle;

    @Temporal(TemporalType.DATE)
    @Column(name = "PICKUP_DATE")
    private Date pickupDate;

    @Column(name = "START_TIME")
    private String startTime;

    @Column(name = "EXPECTED_VOLUME_KG")
    private int expectedVolumeKg;

    @Column(name = "ACTUAL_VOLUME_KG")
    private Integer actualVolumeKg;

    @Column(name = "STATUS")
    private String status;

    // Getters & Setters

    public Long getPickupId() { return pickupId; }
    public void setPickupId(Long pickupId) { this.pickupId = pickupId; }

    public Zone getZone() { return zone; }
    public void setZone(Zone zone) { this.zone = zone; }

    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

    public Date getPickupDate() { return pickupDate; }
    public void setPickupDate(Date pickupDate) { this.pickupDate = pickupDate; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public int getExpectedVolumeKg() { return expectedVolumeKg; }
    public void setExpectedVolumeKg(int expectedVolumeKg) { this.expectedVolumeKg = expectedVolumeKg; }

    public Integer getActualVolumeKg() { return actualVolumeKg; }
    public void setActualVolumeKg(Integer actualVolumeKg) { this.actualVolumeKg = actualVolumeKg; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}