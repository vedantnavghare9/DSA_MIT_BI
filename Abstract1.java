//object cant be created in abstract class
abstract class Animal{
    int no_of_legs;
    String color;
    String modes_of_food;

    void eat(){
        System.out.println("Eating time...");
    }
    void sleep(){
        System.out.println("Sleeping time...");
    }
    abstract void speak();


}
//
class Rabbit extends Animal{
    void speak(){
        System.out.println("Rabbit is saying something...");
    }
    void jump(){
        System.out.println("Rabbit is jumping...");
    }

}

abstract class bird extends Animal{
    //int no_of_legs;
    //String color;
    void fly(){
    System.out.println("flying time...focus");
    }
    void foodgather(){
    System.out.println("Food gathering..to eat later");
    }
    abstract void displayName();

}

class Koyal extends bird{
    void speak(){
        System.out.println("koo");
    }
     void displayName(){
            System.out.println("koyal ji");
        }
}
public class Abstract1 {
    public static void main(String[] args){
        //Animal a = new Animal();
        Rabbit chiku = new Rabbit();
        //Animal chiku = new Rabbit();
        chiku.jump();
        chiku.eat();
        chiku.color="white with black patches";
        System.out.println(chiku.color);

    }

}
