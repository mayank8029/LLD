package src;
import src.enums.OrderStatus;
import src.enums.PaymentStatus;

import java.util.*;

public class Order {
    private List<OrderItem> itemList ;
    private DeliveryAgent deliveryAgent ;
    private User user ;
    private Restaurant restaurant ;
    private OrderStatus orderStatus ;
    private PaymentStatus paymentStatus ;

    public Order(User user ){
        itemList = new ArrayList<>() ;
        for(CartItem cartItem : user.getCart().getCartItem()){
            itemList.add(new OrderItem(cartItem));
        }

        this.user = user ;
        this.restaurant = user.getCart().getRestaurant() ;
        orderStatus = OrderStatus.PENDING ;
        paymentStatus = PaymentStatus.PENDING ;
    }


    public void setDeliveryAgent(DeliveryAgent deliveryAgent) {
        this.deliveryAgent = deliveryAgent;
    }

    public DeliveryAgent getDeliveryAgent() {
        return deliveryAgent;
    }

    public  int getTotalAmount(){
        int amount = 0 ;
        for(OrderItem orderItem : itemList){
            amount+= orderItem.getPrice() ;
        }

        return  amount ;
    }

    public List<OrderItem> getItemList() {
        return itemList;
    }

    public User getUser() {
        return user;
    }

    public Restaurant getRestaurant(){
        return restaurant ;
    }

    public List<OrderItem> getOrderItem() {
        return itemList ;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
