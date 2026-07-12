package Modals;

import Enums.VehicleType;

public class Ticket{
    private int ticketNo ;
    private Vehicle vehicle ;
    private VehicleType VehicleType ;
    private ParkingSpace parkingSpace ;

    public Ticket(Vehicle vehicle , VehicleType vehicleType ,ParkingSpace parkingSpace){
        this.VehicleType   = vehicleType ;
        this.vehicle = vehicle ;
        this.parkingSpace  = parkingSpace ;
        this.ticketNo = 1 ; //just taking dummy value ;
    }

    public ParkingSpace getParkingSpace() {
        return parkingSpace;
    }
}