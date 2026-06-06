class A{
    void greet(){
        System.out.println("Hi form A");
    }
}

 class B extends A{
    void greet(){
        System.out.println("hi from B");
        super.greet();
    }
 }
public class poly2 {
    public static void main(String[] args) {
        A b = new B();
        b.greet();
    }
}
