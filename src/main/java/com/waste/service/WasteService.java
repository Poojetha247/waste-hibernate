package com.waste.service;

import com.waste.bean.*;
import com.waste.dao.*;
import java.util.Date;

public class WasteService {

    private ZoneDAO zoneDAO = new ZoneDAO();
    private VehicleDAO vehicleDAO = new VehicleDAO();
    private PickupDAO pickupDAO = new PickupDAO();

    public void registerZone(Zone z) {
        zoneDAO.save(z);
    }

    public void registerVehicle(Vehicle v) {
        vehicleDAO.save(v);
    }

    public void schedulePickup(String zoneID, String vehicleID,
                               Date date, String time, int volume) {

        Zone zone = zoneDAO.findZone(zoneID);
        Vehicle vehicle = vehicleDAO.findVehicle(vehicleID);

        Pickup p = new Pickup();
        p.setZone(zone);
        p.setVehicle(vehicle);
        p.setPickupDate(date);
        p.setStartTime(time);
        p.setExpectedVolumeKg(volume);
        p.setStatus("SCHEDULED");

        pickupDAO.save(p);
    }
}