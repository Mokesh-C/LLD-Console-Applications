package Restaurant;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("------------- Welcome to the Restaurant Management System! -------------");
        Restaurant restaurant = new Restaurant();
        while(true){
            Home();
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    restaurant.displayMenu();
                    break;
                case 2:
                    restaurant.waiterOperations();
                    break;
                case 3:
                    restaurant.kitchenOperations();
                    break;
                case 4:
                    restaurant.billingOperations();
                    break;
                case 5:
                    System.out.println("Exiting the system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }


        }

    }

    public static void Home(){
        System.out.println("\n1. Display Menu");
        System.out.println("2. Waiter");
        System.out.println("3. Kitchen");
        System.out.println("4. Billing");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

}