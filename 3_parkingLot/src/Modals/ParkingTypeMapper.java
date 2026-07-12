package Modals;

import Enums.ParkingType;
import Enums.VehicleType;

public class ParkingTypeMapper {

    public static ParkingType ParkingTypeMap(VehicleType vehicleType){
        return switch (vehicleType){
            case VehicleType.SMALL -> ParkingType.SMALL ;
            case VehicleType.MEDIUM -> ParkingType.MEDIUM ;
            case  VehicleType.LARGE -> ParkingType.LARGE ;
        };
    }
}
