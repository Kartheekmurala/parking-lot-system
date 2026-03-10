package vehicle;

import enums.VehicleSize;
import enums.VehicleType;

public class Car  extends Vehicle
{
    
    public Car(String licensePlate)
    {
        super(licensePlate,VehicleSize.MEDIUM,VehicleType.CAR);
    }
}
