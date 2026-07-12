import Enums.ParkingType;
import Enums.VehicleType;
import Interfaces.BillCalculationStrategy;
import Interfaces.ParkingStrategy;
import Modals.*;

public class Main {

    public static  void main(String[] args){
        System.out.println("hi");
        Vehicle vehicle  = new Vehicle("1209") ;
        ParkingLot parkingLot = new ParkingLot() ;
        parkingLot.addParkingFloor();
        parkingLot.addParkingFloor();
        ParkingSpace parkingSpace= new ParkingSpace(ParkingType.SMALL);
        parkingLot.getParkingFloorList().get(0).addParkingSpace(parkingSpace);
        ParkingStrategy parkingStrategy = new FirstParkingSpace() ;
        ParkingManager parkingManager = new ParkingManager(parkingStrategy , parkingLot) ;
        EntryGate entryGate1 = new EntryGate(parkingManager) ;
        Ticket ticket = entryGate1.getParkingTicket(VehicleType.SMALL, vehicle) ;

        BillCalculationStrategy billCalculationStrategy = new BillCalculationStrategy() {
            @Override
            public Integer calculateBill(Ticket ticket) {
                return 100;
            }
        };
        BillManager billManager = new BillManager(billCalculationStrategy) ;


        ExiteGate gate = new ExiteGate(billManager ,parkingManager) ;
        gate.getBill(ticket , parkingManager) ;

    }
}
