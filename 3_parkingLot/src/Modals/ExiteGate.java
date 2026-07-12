package Modals;

import Interfaces.BillCalculationStrategy;

public class ExiteGate {
    private BillManager billManager ;
    private ParkingManager parkingManager ;
    public ExiteGate(BillManager billManager , ParkingManager parkingManager){
        this.billManager = billManager ;
        this.parkingManager = parkingManager ;
    }

    public Bill getBill(Ticket ticket , ParkingManager parkingManager){
        parkingManager.unParkVehicle(ticket) ;
        return billManager.getBill(ticket) ;
    }
}
