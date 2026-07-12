package Modals;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public  class ParkingLot{
    private List<ParkingFloor> parkingFloorList ;

    public ParkingLot(){
        parkingFloorList = new ArrayList<>() ;
    }

    public List<ParkingFloor> getParkingFloorList() {
        return parkingFloorList;
    }

    public void  addParkingFloor(){
        parkingFloorList.add(new ParkingFloor()) ;
    }
}