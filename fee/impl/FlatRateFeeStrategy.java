package fee.impl;

import core.ParkingTicket;
import fee.FeeStrategy;

public class FlatRateFeeStrategy implements FeeStrategy {

    private final double flatRate;   // e.g. 10.0 = $10 flat no matter how long

    public FlatRateFeeStrategy(double flatRate) {
        this.flatRate = flatRate;
    }

    @Override
    public double calculateFee(ParkingTicket ticket) {
        // duration does not matter — always flat rate
        return flatRate;
    }
}