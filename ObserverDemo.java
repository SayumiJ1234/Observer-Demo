
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sheha
 */
public class ObserverDemo {
  public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Product product = new Product();

        // Add customers (observers)
        System.out.print("Enter number of customers to notify: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter name of customer " + i + ": ");
            String name = scanner.nextLine();
            product.addObserver(new Customer(name));
        }

        // User enters a message for all observers
        System.out.print("Enter the message to notify customers: ");
        String message = scanner.nextLine();

        // Notify all observers
        product.notifyObservers(message);

        scanner.close();
    }  
}
