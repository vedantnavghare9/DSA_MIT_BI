import java.util.Scanner;

public class InventoryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter current stock: ");
        int currentStock = sc.nextInt();
        System.out.print("Enter minimum stock: ");
        int minStock = sc.nextInt();
        
        int neededStock = minStock - currentStock;

        if (currentStock < minStock) {
            System.out.println("Restock for Product X");
            System.out.println(neededStock + "units needed");
        }
    }
}
