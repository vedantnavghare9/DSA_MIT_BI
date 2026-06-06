import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int unit = sc.nextInt();

        if(unit <= 100){
            System.out.println("Electricity bill is: " + unit * 1.5 +  50);
        }
        else if(unit <= 200){
            System.out.println("Electricity bill is: " + (100 * 1.5 + (unit - 100) * 2.5 + 50));
        }
        else{
            System.out.println("Electricity bill is: " + (100 * 1.5 + 100 * 2.5 + (unit - 200) * 5 + 50));
        }

    }
    
}
