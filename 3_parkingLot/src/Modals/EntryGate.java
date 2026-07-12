package Modals;

import Enums.VehicleType;

public  class EntryGate {
    private ParkingManager parkingManager ;

    public EntryGate(ParkingManager parkingManager){
        this.parkingManager = parkingManager ;
    }
    public Ticket getParkingTicket(VehicleType vehicleType , Vehicle vehicle){
       return  parkingManager.parkVehicle(vehicleType , vehicle) ;
    }
}