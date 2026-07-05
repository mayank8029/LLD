package src;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> cartItems ;
    private Restaurant restaurant ;

    public Cart(){
        this.cartItems = new ArrayList<>();
    }



    public  void addCartItem(CartItem cartItem , Restaurant restaurant){
        if(this.restaurant!=null && !this.restaurant.equals(restaurant)){
            cartItems.clear() ;
        }
        this.restaurant = restaurant ;
        this.cartItems.add(cartItem);
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public  List<CartItem> getCartItem(){
        return cartItems ;
    }

}
