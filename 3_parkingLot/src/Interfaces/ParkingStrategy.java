package Interfaces ;

import Enums.VehicleType;
import Modals.ParkingLot;
import Modals.ParkingSpace;
public interface ParkingStrategy{
    public ParkingSpace getParkingSpace(VehicleType vehicleType  , ParkingLot parkingLot) ;
}