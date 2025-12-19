package Restaurant;

public class Kitchen extends Restaurant{
    public void activeOrders(){
        System.out.println("\n------ Active Orders ------");
        boolean isAnyPending = false;
        for(Order order : orderQueue){
            if(order.getStatus().equals("Ready") || order.getStatus().equals("Served")){
                continue;
            }
            System.out.println("Table Number: " + order.getTableNumber());
            System.out.println("Items Ordered: " + order.getItemsOrdered());
            System.out.println("Special Instructions: " + order.getSpecialInstructions());
            System.out.println("Status: " + order.getStatus());
            System.out.println();
            isAnyPending = true;
        }
        if(!isAnyPending){
            System.out.println("No active orders at the moment.");
        }
        System.out.println("---------------------------");
    }

    public void updateOrderStatus(int tableNumber, String status){
        for(Order order : orderQueue){
            if(order.getTableNumber() == tableNumber && order.getStatus().equals("Pending")){
                order.updateStatus(status);
                System.out.println("Order status updated successfully!");
                return;
            }else if(order.getTableNumber() == tableNumber && order.getStatus().equals("Cooking")){
                order.updateStatus(status);
                System.out.println("Order status updated successfully!");
                return;
            }
        }
        System.out.println("Order not found for the given table number!");
    }
}
