package Modals;

import Interfaces.BillCalculationStrategy;

public  class BillManager{
    private BillCalculationStrategy billCalculationStrategy ;

    public BillManager(BillCalculationStrategy billCalculationStrategy){
        this.billCalculationStrategy = billCalculationStrategy ;
    }

    public Bill getBill(Ticket ticket){
        int amount = billCalculationStrategy.calculateBill(ticket) ;
        return new Bill(amount) ;
    }
}