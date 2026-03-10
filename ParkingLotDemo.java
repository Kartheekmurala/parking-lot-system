import core.ParkingFloor;
import core.ParkingLot;
import core.ParkingSpot;
import core.ParkingTicket;
import  enums.SpotType;
import  enums.VehicleSize;
import  enums.VehicleType;
import  exception.InvalidTicketException;
import  exception.ParkingLotFullException;
import  factory.VehicleFactory;
import  fee.impl.VehicleBasedFeeStrategy;
import  vehicle.Vehicle;

import java.util.HashMap;
import java.util.Map;

public class ParkingLotDemo {

    public static void main(String[] args) {

        // ── Step 1: Get singleton instance ──────────────────
        ParkingLot lot = ParkingLot.getInstance();


        // ── Step 2: Setup fee strategy ───────────────────────
        Map<VehicleSize, Double> rates = new HashMap<>();
        rates.put(VehicleSize.SMALL,  1.0);   // Bike  -> $1/hr
        rates.put(VehicleSize.MEDIUM, 3.0);   // Car   -> $3/hr
        rates.put(VehicleSize.LARGE,  5.0);   // Truck -> $5/hr

        lot.setFeeStrategy(new VehicleBasedFeeStrategy(rates));


        // ── Step 3: Build Floor 1 ────────────────────────────
        ParkingFloor floor1 = new ParkingFloor(1);

        floor1.addSpot(new ParkingSpot("F1-S01", VehicleSize.SMALL,  SpotType.REGULAR));
        floor1.addSpot(new ParkingSpot("F1-S02", VehicleSize.SMALL,  SpotType.REGULAR));
        floor1.addSpot(new ParkingSpot("F1-M01", VehicleSize.MEDIUM, SpotType.REGULAR));
        floor1.addSpot(new ParkingSpot("F1-M02", VehicleSize.MEDIUM, SpotType.VIP));
        floor1.addSpot(new ParkingSpot("F1-L01", VehicleSize.LARGE,  SpotType.REGULAR));

        lot.addFloor(floor1);


        // ── Step 4: Build Floor 2 ────────────────────────────
        ParkingFloor floor2 = new ParkingFloor(2);

        floor2.addSpot(new ParkingSpot("F2-S01", VehicleSize.SMALL,  SpotType.REGULAR));
        floor2.addSpot(new ParkingSpot("F2-M01", VehicleSize.MEDIUM, SpotType.REGULAR));
        floor2.addSpot(new ParkingSpot("F2-M02", VehicleSize.MEDIUM, SpotType.RESERVED));
        floor2.addSpot(new ParkingSpot("F2-L01", VehicleSize.LARGE,  SpotType.REGULAR));
        floor2.addSpot(new ParkingSpot("F2-L02", VehicleSize.LARGE,  SpotType.REGULAR));

        lot.addFloor(floor2);


        // ── Step 5: Show initial availability ───────────────
        System.out.println(" ================================");
        System.out.println("       INITIAL AVAILABILITY     ");
        System.out.println(" ================================");
        lot.displayAvailability();


        // ── Step 6: Create vehicles ──────────────────────────
        Vehicle bike1  = VehicleFactory.createVehicle(VehicleType.BIKE,  "BIKE-001");
        Vehicle bike2  = VehicleFactory.createVehicle(VehicleType.BIKE,  "BIKE-002");
        Vehicle car1   = VehicleFactory.createVehicle(VehicleType.CAR,   "CAR-001");
        Vehicle car2   = VehicleFactory.createVehicle(VehicleType.CAR,   "CAR-002");
        Vehicle truck1 = VehicleFactory.createVehicle(VehicleType.TRUCK, "TRUCK-001");


        // ── Step 7: Park vehicles ────────────────────────────
        System.out.println("\n ================================");
        System.out.println("          PARKING VEHICLES      ");
        System.out.println(" ================================");

        ParkingTicket bikeTicket1  = lot.parkVehicle(bike1);
        ParkingTicket bikeTicket2  = lot.parkVehicle(bike2);
        ParkingTicket carTicket1   = lot.parkVehicle(car1);
        ParkingTicket carTicket2   = lot.parkVehicle(car2);
        ParkingTicket truckTicket1 = lot.parkVehicle(truck1);


        // ── Step 8: Show availability after parking ──────────
        System.out.println("\n ================================");
        System.out.println("    AVAILABILITY AFTER PARKING  ");
        System.out.println(" ================================");
        lot.displayAvailability();


        // ── Step 9: Unpark vehicles ───────────────────────────
        System.out.println("\n ================================");
        System.out.println("         UNPARKING VEHICLES     ");
        System.out.println(" ================================");

        lot.unparkVehicle(bikeTicket1.getTicketId());
        lot.unparkVehicle(carTicket1.getTicketId());
        lot.unparkVehicle(truckTicket1.getTicketId());


        // ── Step 10: Show availability after unparking ───────
        System.out.println("\n ================================");
        System.out.println("  AVAILABILITY AFTER UNPARKING  ");
        System.out.println(" ================================");
        lot.displayAvailability();


        // ── Step 11: Edge case — invalid ticket ───────────────
        System.out.println("\n ================================");
        System.out.println("         EDGE CASES             ");
        System.out.println(" ================================");

        try {
            lot.unparkVehicle("FAKE-TICKET-999");
        } catch (InvalidTicketException e) {
            System.out.println(" InvalidTicket  -> " + e.getMessage());
        }

        try {
            // ticket already completed — using it again
            lot.unparkVehicle(bikeTicket1.getTicketId());
        } catch (InvalidTicketException e) {
            System.out.println(" InvalidTicket  -> " + e.getMessage());
        }


        // ── Step 12: Edge case — lot full ─────────────────────
        try {
            // park 10 bikes to exhaust all SMALL spots
            for (int i = 0; i < 10; i++) {
                Vehicle extraBike = VehicleFactory.createVehicle(
                    VehicleType.BIKE, "BIKE-EX" + i
                );
                lot.parkVehicle(extraBike);
            }
        } catch (ParkingLotFullException e) {
            System.out.println(" LotFull        -> " + e.getMessage());
        }
    }
}