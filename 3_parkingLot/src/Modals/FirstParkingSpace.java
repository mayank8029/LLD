package Modals;

import Enums.ParkingType;
import Enums.VehicleType;
import Interfaces.ParkingStrategy;

public class FirstParkingSpace implements ParkingStrategy{

    @Override
    public ParkingSpace getParkingSpace(VehicleType vehicleType, ParkingLot parkingLot) {
        return parkingLot.getParkingFloorList().stream().flatMap(floor-> floor.getParkingSpaceList().stream())
                .filter(ParkingSpace::isParkingSpaceEmpty).filter(parkingSpace -> parkingSpace.getParkingType().equals(ParkingTypeMapper.ParkingTypeMap(vehicleType)))
                .findFirst().orElse(null) ;
    }
}
