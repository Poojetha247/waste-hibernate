package com.waste.bean;

import jakarta.persistence.*;

@Entity
@Table(name = "ZONE_TBL")
public class Zone {

    @Id
    @Column(name = "ZONE_ID")
    private String zoneID;

    @Column(name = "ZONE_NAME")
    private String zoneName;

    @Column(name = "ZONE_TYPE")
    private String zoneType;

    @Column(name = "AREA_SQKM")
    private double areaSqKm;

    @Column(name = "STATUS")
    private String status;

    // Getters & Setters

    public String getZoneID() { return zoneID; }
    public void setZoneID(String zoneID) { this.zoneID = zoneID; }

    public String getZoneName() { return zoneName; }
    public void setZoneName(String zoneName) { this.zoneName = zoneName; }

    public String getZoneType() { return zoneType; }
    public void setZoneType(String zoneType) { this.zoneType = zoneType; }

    public double getAreaSqKm() { return areaSqKm; }
    public void setAreaSqKm(double areaSqKm) { this.areaSqKm = areaSqKm; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}