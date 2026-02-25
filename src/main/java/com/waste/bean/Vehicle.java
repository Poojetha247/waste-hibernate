package com.waste.bean;

import jakarta.persistence.*;

@Entity
@Table(name = "VEHICLE_TBL")
public class Vehicle {

    @Id
    @Column(name = "VEHICLE_ID")
    private String vehicleID;

    @Column(name = "VEHICLE_TYPE")
    private String vehicleType;

    @Column(name = "CAPACITY_KG")
    private int capacityKg;

    @Column(name = "SUITABILITY")
    private String suitability;

    @Column(name = "STATUS")
    private String status;

    // Getters & Setters

    public String getVehicleID() { return vehicleID; }
    public void setVehicleID(String vehicleID) { this.vehicleID = vehicleID; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public int getCapacityKg() { return capacityKg; }
    public void setCapacityKg(int capacityKg) { this.capacityKg = capacityKg; }

    public String getSuitability() { return suitability; }
    public void setSuitability(String suitability) { this.suitability = suitability; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}