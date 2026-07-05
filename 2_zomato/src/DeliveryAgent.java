package src;

import src.enums.OrderStatus;

public class DeliveryAgent {
    private String agentName ;
    private String address ;
    private Long agentId ;
    private Order currentOrder ;

    public DeliveryAgent(String agentName , String address , Long agentIdId ){
        this.agentName = agentName ;
        this.address = address ;
        this.agentId = agentIdId ;
    }

    public void setCurrentOrder(Order currentOrder) {
        this.currentOrder = currentOrder;
        currentOrder.setOrderStatus(OrderStatus.OUT_FOR_DELIVERY);
    }

    public Order getCurrentOrder(){
        return this.currentOrder ;
    }

    public  void orderDelivered(){
        currentOrder.setOrderStatus(OrderStatus.DELIVERED) ;
    }
}
