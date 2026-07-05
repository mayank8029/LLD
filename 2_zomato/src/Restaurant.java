package src;

import src.enums.RestaurantStatus;

public class Restaurant {
    private String restaurantName ;
    private String address ;
    private Long restaurantId ;
    private Menu menu ;
    private RestaurantStatus restaurantStatus ;

    public Restaurant(String restaurantName , String Address , Long RestaurantId ){
        this.restaurantName = restaurantName ;
        this.address = Address ;
        this.restaurantId = RestaurantId ;
        this.menu = new Menu() ;
        this.restaurantStatus = RestaurantStatus.OFFLINE ;
    }

    public Menu  getMenu(){
        return this.menu ;
    }

    public void setRestaurantStatus(RestaurantStatus restaurantStatus) {
        this.restaurantStatus = restaurantStatus;
    }

    public RestaurantStatus getRestaurantStatus(){
        return  this.restaurantStatus ;
    }

}
