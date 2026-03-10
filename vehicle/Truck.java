package vehicle;
import enums.VehicleSize;
import enums.VehicleType;
public class Truck extends Vehicle
{
    public Truck(String licensenumber)
    {
        super(licensenumber,VehicleSize.LARGE,VehicleType.TRUCK);
    }
}
