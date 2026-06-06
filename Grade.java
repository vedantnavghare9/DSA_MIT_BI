import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks for three subjects:");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        System.out.println("Enter weights for three subjects:");
        double w1 = sc.nextDouble();
        double w2 = sc.nextDouble();
        double w3 = sc.nextDouble();


        
        double wtAvg = m1*w1 + m2*w2 + m3*w3;
        System.out.println("Weighted Average: " + wtAvg);
        if(wtAvg >= 90){
            System.out.println("Grade: A");
        }
        else if(wtAvg >= 80){
            System.out.println("Grade: B");
        }
        else if(wtAvg >= 70){
            System.out.println("Grade: C");
        }
        else if(wtAvg >= 60){
            System.out.println("Grade: D");
        }
        else{
            System.out.println("Grade: F");
        }

    }
    
}
