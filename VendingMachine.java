import java.util.*;
public class VendingMachine {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.println("Select a Tray");
        int Tray = sc.nextInt();
        
        switch (Tray) {
            case 1:
                System.out.println("Select a item");
                String item = sc.nextLine();
                
                switch (item){
                    case "a" :
                        System.out.println("1. Coke "+ "Rs.20" );
                        break;
                    case "b" :
                        System.out.println("2. Thumsups "+ "Rs.30");
                        break;
                    case "c":
                        System.out.println("3. Pepsi "+ "Rs.20");   
                        break;           

                }
                break;
            case 2 :
                System.out.println("Select a item");
                break;
            case 3 :
                System.out.println("Select a item");   
                break;
            case 0 :
                System.out.println("Exit");
                break;


        
            default:

                break;
        }
    }
}
