package core;

import enums.TicketStatus;
import exception.InvalidTicketException;
import exception.ParkingLotFullException;
import fee.FeeStrategy;
import vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingLot {

    // ── Singleton ──────────────────────────────────────────
    private static volatile ParkingLot instance;

    private ParkingLot() {
        this.floors        = new ArrayList<>();
        this.activeTickets = new ConcurrentHashMap<>();
    }
    //allowing only to create a single object.
    public static ParkingLot getInstance() {
        if (instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    instance = new ParkingLot();
                }
            }
        }
        return instance;
    }

    // ── Fields ─────────────────────────────────────────────
    private final List<ParkingFloor> floors;
    private final Map<String, ParkingTicket> activeTickets; // ticketId -> ticket
    private FeeStrategy feeStrategy;                        // swappable strategy

    // ── Setup ──────────────────────────────────────────────
    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    public void setFeeStrategy(FeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
    }

    // ── Core: Park ─────────────────────────────────────────
    public synchronized ParkingTicket parkVehicle(Vehicle vehicle) {

        // search all floors for first available matching spot
        for (ParkingFloor floor : floors) {
            Optional<ParkingSpot> spot = floor.findAvailableSpot(vehicle);

            if (spot.isPresent()) {
                ParkingSpot assignedSpot = spot.get();
                assignedSpot.parkVehicle(vehicle);

                // generate unique ticket
                String ticketId = UUID.randomUUID().toString();
                ParkingTicket ticket = new ParkingTicket(
                    ticketId, vehicle, assignedSpot
                );

                activeTickets.put(ticketId, ticket);
                System.out.println(" Parked  -> " + ticket);
                return ticket;
            }
        }

        // no spot found across all floors
        throw new ParkingLotFullException(
            "No available spot for vehicle size: " + vehicle.getSize()
        );
    }

    // ── Core: Unpark ───────────────────────────────────────
    public synchronized double unparkVehicle(String ticketId) {

        ParkingTicket ticket = activeTickets.get(ticketId);

        // ticket not found
        if (ticket == null) {
            throw new InvalidTicketException(
                "Ticket not found: " + ticketId
            );
        }

        // ticket already used
        if (ticket.getStatus() != TicketStatus.ACTIVE) {
            throw new InvalidTicketException(
                "Ticket already " + ticket.getStatus() + ": " + ticketId
            );
        }

        // release the spot
        ticket.getSpot().unParkVehicle();
        ticket.completeTicket();

        // calculate fee
        double fee = feeStrategy.calculateFee(ticket);
        System.out.println(" Unparked  ->" + ticket);
        System.out.println(" Fee      -> $" + String.format("%.2f", fee));
        return fee;
    }

    // ── Availability ───────────────────────────────────────
    public void displayAvailability() {
        System.out.println("----- Parking Lot Availability ------");
        floors.forEach(ParkingFloor::displayAvailability);
    }
}