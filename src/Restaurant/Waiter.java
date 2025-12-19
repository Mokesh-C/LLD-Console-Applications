package Restaurant;

import java.util.*;

public class Waiter extends Restaurant{

    public void takeOrder(){
        System.out.println("\n------ Taking Order ------");
        System.out.println("1. Basic Order(Table Number, Items, Quantities)");
        System.out.println("2. Special Order(Table Number, Items, Quantities, Special Instructions)");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if(choice == 1){
            System.out.print("Enter the table number: ");
            int tableNumber = sc.nextInt();
            Map<String, Integer> itemsOrdered = new HashMap<>();
            orderLoop(itemsOrdered);
            Order order = new Order(tableNumber, itemsOrdered);
            orderQueue.add(order);
            System.out.println("Order placed successfully!");
        }
        else if(choice == 2){
            System.out.print("Enter the table number: ");
            int tableNumber = sc.nextInt();
            Map<String, Integer> itemsOrdered = new HashMap<>();
            orderLoop(itemsOrdered);
            System.out.print("Enter any special instructions: ");
            sc.nextLine(); // Consume newline
            String specialInstructions = sc.nextLine();
            Order order = new Order(tableNumber, itemsOrdered, specialInstructions);
            orderQueue.add(order);
            System.out.println("Special order placed successfully!");
        } else {
            System.out.println("Invalid choice! Returning to main menu.");
        }
    }

    public void orderLoop(Map<String, Integer> itemsOrdered){
        while(true){
            System.out.println("1. Add Items ");
            System.out.println("2. Finish Order ");
            System.out.print("Enter your choice: ");
            int itemChoice = sc.nextInt();
            if(itemChoice == 1){
                System.out.print("Enter item name: ");
                sc.nextLine(); // Consume newline
                String itemName = sc.nextLine();
                System.out.print("Enter quantity: ");
                int quantity = sc.nextInt();
                if(!menu.containsKey(itemName)){
                    System.out.println("Item not found in menu! Please try again.\n");
                    continue;
                }
                itemsOrdered.put(itemName, quantity);
            } else if(itemChoice == 2){
                break;
            } else {
                System.out.println("Invalid choice! Please try again.");
            }
            System.out.println();
        }
    }

    public void serveOrder(int tableNumber){
        boolean isOrderFound = false;
        for(Order order : orderQueue){
            if(order.getTableNumber() == tableNumber && order.getStatus().equals("Ready")) {
                order.updateStatus("Served");
                System.out.println("Order served successfully!");
                isOrderFound = true;
            } else if(order.getTableNumber() == tableNumber && order.getStatus().equals("Cooking") || order.getStatus().equals("Pending")) {
                System.out.println("Order is still being prepared!");
                return;
            }
        }
        if(!isOrderFound){
            System.out.println("Order not found for the given table number! Please Order first.");
            return;
        }
    }
}
