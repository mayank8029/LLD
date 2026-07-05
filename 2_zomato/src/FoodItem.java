package src;

import jdk.jshell.Snippet;
import src.enums.FoodItemStatus;

public class FoodItem {
    private String foodItemName ;
    private FoodItemStatus status ;
    private Integer price ;

    public FoodItem(String foodItemName , FoodItemStatus status , Integer price){
        this.foodItemName = foodItemName ;
        this.status = status ;
        this.price  = price ;
    }

    public Integer getPrice(){
        return  this.price ;
    }

    public void updateItemStatus(FoodItemStatus status){
        this.status = status ;
    }


}
