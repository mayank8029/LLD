package src;

public class CartItem {
    private FoodItem foodItem ;
    private Integer count ;
    private Integer price ;
    private String Description ;



    public CartItem( FoodItem foodItem) {
        this.foodItem = foodItem;
        this.count = 1;
        this.price = foodItem.getPrice();
    }

    public void setDescription(String text){
        this.Description = text ;
    }

    public Integer getItemCount(){
        return count ;
    }
    public void incrementItemCount(){
        count++ ;
    }

    //similarly decrement count ;
    public  Integer getPrice(){
        return price ;
    }
}
