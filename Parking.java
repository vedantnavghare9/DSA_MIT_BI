import java.util.Scanner;

public class Parking {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double hours = sc.nextDouble();

        int a = sc.nextInt();
        
        if( a <=2){
            System.out.println("parking fee is:"+ a*100);
        }
        else if(a<=5){
            System.out.println("parking fee is :"+ a*100 + (a-2)*50);
        }
        else if(a>5){
            System.out.println("parking fee is :"+ a*100 + (a-2)*50 + (a-5)*10);
        }

    }
   
    
}
