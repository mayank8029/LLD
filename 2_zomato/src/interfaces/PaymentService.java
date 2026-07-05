package src.interfaces;

import src.Order;
import src.Payment;
import src.Restaurant;
import src.User;

public interface PaymentService {
    public Payment pay(Order order , User user , Restaurant restaurant) ;
}
