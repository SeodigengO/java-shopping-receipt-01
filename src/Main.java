import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        char currency = 'R';

        System.out.print("Enter item name: ");
        String productName = scanner.nextLine();

        System.out.print("Enter item price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter item quantity: ");
        int quantity = scanner.nextInt();

        System.out.println("-----------RECEIPT-----------");

        System.out.println("Item: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + currency + price * quantity);
        System.out.println("------THANK YOU!---------");

       scanner.close();
    }
}