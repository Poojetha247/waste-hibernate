package com.waste.app;

import com.waste.bean.*;
import com.waste.service.WasteService;

import java.util.Date;
import java.util.Scanner;

public class WasteMain {

    private static WasteService service = new WasteService();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- Waste Collection System ---");
            System.out.println("1. Add Zone");
            System.out.println("2. Add Vehicle");
            System.out.println("3. Schedule Pickup");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    addZone();
                    break;

                case 2:
                    addVehicle();
                    break;

                case 3:
                    schedulePickup();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addZone() {
        Zone z = new Zone();

        System.out.print("Enter Zone ID: ");
        z.setZoneID(sc.nextLine());

        System.out.print("Enter Zone Name: ");
        z.setZoneName(sc.nextLine());

        System.out.print("Enter Zone Type: ");
        z.setZoneType(sc.nextLine());

        System.out.print("Enter Area: ");
        z.setAreaSqKm(sc.nextDouble());
        sc.nextLine();

        z.setStatus("ACTIVE");

        service.registerZone(z);
        System.out.println("Zone added successfully!");
    }

    private static void addVehicle() {
        Vehicle v = new Vehicle();

        System.out.print("Enter Vehicle ID: ");
        v.setVehicleID(sc.nextLine());

        System.out.print("Enter Vehicle Type: ");
        v.setVehicleType(sc.nextLine());

        System.out.print("Enter Capacity: ");
        v.setCapacityKg(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Suitability: ");
        v.setSuitability(sc.nextLine());

        v.setStatus("AVAILABLE");

        service.registerVehicle(v);
        System.out.println("Vehicle added successfully!");
    }

    private static void schedulePickup() {

        System.out.print("Enter Zone ID: ");
        String zoneId = sc.nextLine();

        System.out.print("Enter Vehicle ID: ");
        String vehicleId = sc.nextLine();

        System.out.print("Enter Start Time (HH:MM): ");
        String time = sc.nextLine();

        System.out.print("Enter Expected Volume: ");
        int volume = sc.nextInt();
        sc.nextLine();

        service.schedulePickup(zoneId, vehicleId,
                new Date(), time, volume);

        System.out.println("Pickup Scheduled Successfully!");
    }
}