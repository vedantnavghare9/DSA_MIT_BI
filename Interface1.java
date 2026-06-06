interface A{
    void pay();
    //void display();
    default void display(){
        System.out.println("Hio form A");
    }
}
interface B{
    void pay();
    default void display(){
        System.out.println("hi from b");
    }
}
class UPI implements A, B{
    public void display(){
        System.out.println("Hi from UPI ");
        A.super.display();
        B.super.display();
    }
    public void pay(){
        System.err.println("Payment Done by UPI"); 
    }
}
public class Interface1 {
    public static void main(String[] args) {
        //UPI user = new UPI();
        //A user = new UPI();
        B user = new UPI();
        user.pay();
        user.display();


    }
}
