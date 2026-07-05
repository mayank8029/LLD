package src;

import src.enums.FoodItemStatus;

public class OrderItem {
    private CartItem cartItem ;
    private Integer count ;
    private Integer price ;



    public OrderItem(CartItem cartItem){
        this.cartItem = cartItem;
        this.count = cartItem.getItemCount();
        this.price = cartItem.getPrice() ;
    }

    public  CartItem getCartItem(){return this.cartItem ; }
    public Integer getItemCount(){
        return count ;
    }
    public  Integer getPrice(){
        return price ;
    }

}
