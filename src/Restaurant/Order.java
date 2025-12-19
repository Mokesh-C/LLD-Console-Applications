package Restaurant;

import java.util.*;

public class Order {
    private int tableNumber;
    private Map<String, Integer> itemsOrdered;
    private String specialInstructions;
    private String status;
    private static int orderCounter = 1;

    public Order(int tableNumber, Map<String, Integer> itemsOrdered) {
        this.tableNumber = tableNumber;
        this.itemsOrdered = itemsOrdered;
        this.status = "Pending";
        orderCounter++;
    }

    public Order(int tableNumber, Map<String, Integer> itemsOrdered, String specialInstructions) {
        this.tableNumber = tableNumber;
        this.itemsOrdered = itemsOrdered;
        this.specialInstructions = specialInstructions;
        this.status = "Pending";
        orderCounter++;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public Map<String, Integer> getItemsOrdered() {
        return itemsOrdered;
    }

    public String getSpecialInstructions() {
        return specialInstructions;
    }

    public String getStatus() {
        return status;
    }

    public void updateStatus(String status) {
        this.status = status;
    }
}
