package vehicle;

import enums.VehicleSize;
import enums.VehicleType;

public class Bike extends Vehicle{
    public Bike(String LicensePlate)
    {
        super(LicensePlate,VehicleSize.SMALL,VehicleType.BIKE);
    }
}
