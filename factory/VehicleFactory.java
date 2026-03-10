package factory;

import enums.VehicleType;
import vehicle.Bike;
import vehicle.Car;
import vehicle.Truck;
import vehicle.Vehicle;

public class VehicleFactory {

    private VehicleFactory() {}

    public static Vehicle createVehicle(VehicleType type, String licensePlate) {
        switch (type) {
            case CAR:   return new Car(licensePlate);
            case BIKE:  return new Bike(licensePlate);
            case TRUCK: return new Truck(licensePlate);
            default:    throw new IllegalArgumentException(
                            "Unknown vehicle type: " + type);
        }
    }
}