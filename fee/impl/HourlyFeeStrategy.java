package fee.impl;

import core.ParkingTicket;
import fee.FeeStrategy;

public class HourlyFeeStrategy implements FeeStrategy {

    private final double ratePerHour;   // e.g. 2.0 = $2 per hour

    public HourlyFeeStrategy(double ratePerHour) {
        this.ratePerHour = ratePerHour;
    }

    @Override
    public double calculateFee(ParkingTicket ticket) {
        double hours = ticket.getParkingDurationInHours();

        // minimum 1 hour charge
        double billableHours = Math.max(1.0, Math.ceil(hours));

        return billableHours * ratePerHour;
    }
}