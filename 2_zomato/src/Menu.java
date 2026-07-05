package src;
import src.enums.FoodItemStatus;

import java.util.ArrayList;
import java.util.List ;

public class Menu {
    private Long MenuId ;
    private List<FoodItem> foodItemList ;

    public Menu(){
        foodItemList = new ArrayList<>() ;
    }
    public List<FoodItem> getFoodItemList(){
        return  this.foodItemList ;
    }

    public void addFoodItem(FoodItem foodItem){
        foodItemList.add(foodItem) ;
    }

    public void updateItemStatus(FoodItem foodItem , FoodItemStatus status){
        for(FoodItem item : foodItemList){
            if(item.equals(foodItem)){
                foodItem.updateItemStatus(status) ;
            }
        }
    }
}
