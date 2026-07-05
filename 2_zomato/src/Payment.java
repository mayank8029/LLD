package src;

import java.util.Date;

public class Payment {
    private  Order order ;
    private Date date ;
    private Integer amount ;
    private User user ;
    private Restaurant restaurant ;

    public Payment(Order order , Date date , Integer amount , User user , Restaurant restaurant){
        this.order = order ;
        this.date = date ;
        this.amount = amount ;
        this.user = user ;
        this.restaurant = restaurant ;
    }

}
