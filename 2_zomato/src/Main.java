package src;

import src.enums.FoodItemStatus;
import src.interfaces.PaymentService;

public class Main {
    public static void main(String[] args){
        System.out.println("welcome to food delivery service main method");
        User mayank = new User(1L , "Mayank" , "Gachibowli") ;
        Restaurant restaurant1 = new Restaurant("nawab" , "Gachibowli" , 1L) ;
        FoodItem foodItem1 = new FoodItem("food_1" , FoodItemStatus.AVAILABLE , 200) ;
        FoodItem foodItem2 = new FoodItem("Food_2" , FoodItemStatus.AVAILABLE , 300) ;

        restaurant1.getMenu().addFoodItem(foodItem1);
        restaurant1.getMenu().addFoodItem(foodItem2);

        CartItem cartItem = new CartItem(foodItem1) ;
        cartItem.incrementItemCount();
        cartItem.setDescription("make it spicy");

        CartItem cartItem1 = new CartItem(foodItem2) ;
        mayank.getCart().addCartItem(cartItem , restaurant1);
        mayank.getCart().addCartItem(cartItem1 , restaurant1);

        Order order = new Order(mayank) ;

        PaymentService upiPayment = new UpiPaymentService() ;
        upiPayment.pay(order , mayank , restaurant1) ;

        DeliveryAgent deliverBoy1 = new DeliveryAgent("agent1"  , "himachal" , 1L ) ;
        order.setDeliveryAgent(deliverBoy1);
        deliverBoy1.setCurrentOrder(order);

    }
}
