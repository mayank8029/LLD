package Modals;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor{
    private List<ParkingSpace> parkingSpaceList ;
    public ParkingFloor(){
        parkingSpaceList = new ArrayList<>();
    }

    public List<ParkingSpace> getParkingSpaceList() {
        return parkingSpaceList;
    }

    public void  addParkingSpace(ParkingSpace parkingSpace){
        parkingSpaceList.add(parkingSpace) ;
    }
}