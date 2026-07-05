package src;

public class User {
    private  Long userId ;
    private String userName ;
    private String Address ;
    private Cart cart ;

    public User(Long userId , String userName , String Address){
        this.userId =userId ;
        this.Address = Address ;
        this.userName = userName ;
        cart = new Cart() ;
    }

    public Cart getCart() {
        return cart;
    }
}
