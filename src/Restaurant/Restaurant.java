package Restaurant;

import java.util.*;

public class Restaurant {
    static Scanner sc = new Scanner(System.in);
    public static final String[] items = {"Pizza", "Burger", "Pasta", "Salad", "Soda", "Fries", "Ice Cream", "Biryani"};
    public static final int[] prices = {250, 150, 200, 100, 50, 80, 120, 300};
    public static ArrayList<Order> orderQueue = new ArrayList<>();
    public static ArrayList<Order> orderList = new ArrayList<>();
    public static Map<String, Integer> menu = new HashMap<>();
    public static Waiter waiter = new Waiter();
    public static Kitchen kitchen = new Kitchen();
    public static Billing billing = new Billing();

    public  Restaurant(){
        for(int i=0;i<items.length;i++){
            menu.put(items[i], prices[i]);
        }
    }

    public  void displayMenu(){
        System.out.println("----- Restaurant Menu -----");
        System.out.printf("%-15s | %-15s\n","Item","Price");
        System.out.println("---------------------------");
        for(Map.Entry<String, Integer> entry : menu.entrySet()){
            System.out.printf("%-15s | %-15d\n",entry.getKey(), entry.getValue());
        }
        System.out.println("---------------------------");
    }

    public  void waiterOperations(){
        System.out.println("\n------ Waiter Menu ------");
        System.out.println("1. Take Order");
        System.out.println("2. Serve Order");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        switch(choice) {
            case 1:
                waiter.takeOrder();
                break;
            case 2:
                System.out.print("Enter table number to serve order: ");
                int tableNumber = sc.nextInt();
                waiter.serveOrder(tableNumber);
                break;
            case 3:
                System.out.println("Returning to main menu.");
                return;
            default:
                System.out.println("Invalid choice! Returning to main menu.");
        }
        waiterOperations();

    }

    public void kitchenOperations(){
        System.out.println("\n------ Kitchen Menu ------");
        System.out.println("1. View Pending Orders");
        System.out.println("2. Update Order Status");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        switch(choice) {
            case 1:
                kitchen.activeOrders();
                break;
            case 2:
                System.out.print("Enter table number to update order status: ");
                int tableNumber = sc.nextInt();
                System.out.print("Enter the Status to update ('Cooking', 'Ready'): ");
                String status = sc.next();
                kitchen.updateOrderStatus(tableNumber, status);
                break;
            case 3:
                System.out.println("Returning to main menu.");
                return;
            default:
                System.out.println("Invalid choice! Returning to main menu.");
        }
        kitchenOperations();
    }

    public void billingOperations(){
        System.out.println("\n------ Billing Menu ------");
        System.out.println("1. Generate Bill");
        System.out.println("2. Pay Bill");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        switch(choice) {
            case 1:
                System.out.print("Enter table number to generate bill: ");
                int tableNumber = sc.nextInt();
                System.out.print("Enter discount type (Fixed, Percentage): ");
                String discountType = sc.next();
                System.out.print("Enter payment method (cash, card, UPI): ");
                String paymentMethod = sc.next();
                billing.generateBill(tableNumber, discountType, paymentMethod);
                break;
            case 2:
                System.out.print("Enter table number to generate bill: ");
                int tableNo = sc.nextInt();
                billing.payBill(tableNo);

            case 3:
                System.out.println("Returning to main menu.");
                return;
            default:
                System.out.println("Invalid choice! Returning to main menu.");
        }
        billingOperations();
    }

}
