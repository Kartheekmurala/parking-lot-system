package core;

import vehicle.Vehicle;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class ParkingFloor {
    private final int floorNumber;
    private final Map<String, ParkingSpot> spots;  // spotId -> ParkingSpot

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.spots       = new LinkedHashMap<>();   
    }

    public void addSpot(ParkingSpot spot) {
        spots.put(spot.getSpotId(), spot);
    }

    // finds first available spot that fits the vehicle
    public Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle) {
        return spots.values()
                    .stream()
                    .filter(spot -> spot.canFitVehicle(vehicle))
                    .findFirst();
    }

    // display how many spots are free per floor
    public void displayAvailability() {
        long available = spots.values()
                              .stream()
                              .filter(ParkingSpot::isAvailable)
                              .count();
        System.out.println("Floor " + floorNumber
                         + " -> " + available + "/" + spots.size()
                         + " spots available");
    }

    public int getFloorNumber()               { return floorNumber; }
    public Map<String, ParkingSpot> getSpots(){ return spots; }
}