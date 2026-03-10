package core;

import enums.SpotStatus;
import enums.SpotType;
import enums.VehicleSize;
import vehicle.Vehicle;

public class ParkingSpot {
    private final String spotId;
    private final VehicleSize allowedSize;
    private final SpotType spotType;
    private SpotStatus status;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, VehicleSize allowedSize, SpotType spotType)
    {
        this.spotId=spotId;
        this.allowedSize=allowedSize;
        this.spotType=spotType;
        this.status=SpotStatus.AVAILABLE;
        this.parkedVehicle=null;
    }

    public boolean canFitVehicle(Vehicle vehicle)
    {
        return this.status==SpotStatus.AVAILABLE&&
        this.allowedSize==vehicle.getSize();
    }
    
    public void parkVehicle(Vehicle vehicle)
    {
        this.parkedVehicle=vehicle;
        this.status=SpotStatus.OCCUPIED;
    }
    
    public void unParkVehicle()
    {
        this.parkedVehicle=null;
        this.status=SpotStatus.AVAILABLE;
    }

    public boolean isAvailable()
    {
        return this.status==SpotStatus.AVAILABLE;
    }

    public String getSpotId()
    { 
        return spotId;
    }

    public VehicleSize getAllowedSize()
    {
        return allowedSize;
    }

    public SpotType getSpotType()
    {
        return spotType;
    }

    public SpotStatus getSpotStatus()
    {
        return status;
    }
    public Vehicle getParkedVehicle()
    {
        return parkedVehicle;
    }

    public void setStatus(SpotStatus status)
    {
        this.status=status;
    }
    public String toString()
    {
        return "Spot [" + spotId + "] size = " + allowedSize+" type="+spotType+" status="+status; 
    }
}

