package core;

import enums.TicketStatus;
import vehicle.Vehicle;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final long entryTime;
    private  long exitTime;
    private TicketStatus status;

    public ParkingTicket(String ticketId,Vehicle vehicle,ParkingSpot spot)
    {
        this.ticketId=ticketId;
        this.vehicle=vehicle;
        this.spot=spot;
        this.entryTime=System.currentTimeMillis();
        this.status=TicketStatus.ACTIVE;
    }

    public void completeTicket()
    {
        this.exitTime=System.currentTimeMillis();
        this.status=TicketStatus.COMPLETED;
    }

    public void markLost()
    {
        this.status=TicketStatus.LOST;
    }

    public double getParkingDurationInHours()
    {
        long time=(entryTime>0)?entryTime:System.currentTimeMillis();
        return (time-entryTime)/(1000*60*60);
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public long getExitTime() {
        return exitTime;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public String toString()
    {
        return "Ticket["+ticketId+"] Vehicle="+vehicle.getLicenseNumber()+" spot="+spot.getSpotId()+" status="+status;
    }

    
}
