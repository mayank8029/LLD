package src;

import src.enums.OrderStatus;
import src.enums.PaymentStatus;
import src.interfaces.PaymentService;

import java.util.Date;
import java.util.List;

public class UpiPaymentService implements PaymentService {
    @Override
    public Payment pay(Order order  , User user , Restaurant restaurant ) {
        int amount = order.getTotalAmount() ;
        List<OrderItem> orderItems= order.getOrderItem() ;

        Payment payment = new Payment(order , new Date() , amount , user , restaurant) ;
        order.setOrderStatus( OrderStatus.CONFIRMED) ;
        System.out.println("Payment has been recorded of amount "+amount);
        order.setPaymentStatus(PaymentStatus.COMPLETED);
        return  payment ;
    }
}
