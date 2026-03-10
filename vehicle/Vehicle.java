package vehicle;

import enums.VehicleSize;
import enums.VehicleType;

public abstract class Vehicle {
    private final String licenseNumber;
    private final VehicleSize size;
    private final VehicleType type;
    public Vehicle(String licenseNumber,VehicleSize size,VehicleType type)
    {
        this.licenseNumber=licenseNumber;
        this.size=size;
        this.type=type;
    }
    public String getLicenseNumber()
    {
        return this.licenseNumber;
    }
    public VehicleSize getSize()
    {
        return this.size;
    }
    public VehicleType getType()
    {
        return this.type;
    } 

    public String toString()
    {
        return type + "[" + licenseNumber + "] size="+ size; 
    }
} 