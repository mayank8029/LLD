package Modals;

import Enums.VehicleType;
import Interfaces.ParkingStrategy;

public class ParkingManager{
    private ParkingStrategy parkingStrategy ;
    private ParkingLot parkingLot ;

    public ParkingManager(ParkingStrategy parkingStrategy , ParkingLot parkingLot){
        this.parkingStrategy = parkingStrategy ;
        this.parkingLot = parkingLot ;
    }

    public Ticket parkVehicle(VehicleType vehicleType , Vehicle vehicle) {
        ParkingSpace parkingspace = parkingStrategy.getParkingSpace(vehicleType , parkingLot);
        parkingspace.markSpaceOccupied(); ;
        Ticket ticket = new Ticket(vehicle , vehicleType , parkingspace) ;
        return ticket ;
    }

    public void unParkVehicle(Ticket ticket){
        ParkingSpace parkingSpace = ticket.getParkingSpace() ;
        parkingSpace.markSpaceUnoccupied(); ;
    }
}