package fee.impl;

import core.ParkingTicket;
import enums.VehicleSize;
import fee.FeeStrategy;

import java.util.Map;

public class VehicleBasedFeeStrategy implements FeeStrategy {

    // different hourly rate per vehicle size
    private final Map<VehicleSize, Double> rateMap;

    public VehicleBasedFeeStrategy(Map<VehicleSize, Double> rateMap) {
        this.rateMap = rateMap;
    }

    @Override
    public double calculateFee(ParkingTicket ticket) {
        VehicleSize size = ticket.getVehicle().getSize();

        // look up rate for this vehicle size
        double ratePerHour = rateMap.getOrDefault(size, 5.0); // default $5/hr

        double hours        = ticket.getParkingDurationInHours();
        double billableHours = Math.max(1.0, Math.ceil(hours));

        return billableHours * ratePerHour;
    }
}
