package fee;

import core.ParkingTicket;

public interface FeeStrategy {
    double calculateFee(ParkingTicket ticket);
}