package Modals;

import Enums.ParkingType;

public class ParkingSpace{

    private ParkingType parkingType ;
    private Boolean isOccupied ;

    public  ParkingSpace(ParkingType parkingType){
        this.parkingType = parkingType ;
        this.isOccupied = false ;
    }

    public void markSpaceOccupied(){

    }

    public void markSpaceUnoccupied(){

    }

    public boolean isParkingSpaceEmpty(){
        return !this.isOccupied ;
    }

    public ParkingType getParkingType() {
        return parkingType;
    }
}