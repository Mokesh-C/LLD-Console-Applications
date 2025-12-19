package Restaurant;
import java.util.*;
public class Billing extends Restaurant{
    public static ArrayList<Bill> billList = new ArrayList<>();
    private double fixedDiscount = 0.10;
    private int percentageDiscount;

    class Bill {
        private int tableNumber;
        private ArrayList<Order> itemsOrdered;
        private String methodOfPayment;
        private double totalAmount;
        private String billStatus;

        public Bill(int tableNumber, ArrayList<Order> itemsOrdered, double totalAmount, String methodOfPayment) {
            this.tableNumber = tableNumber;
            this.itemsOrdered = itemsOrdered;
            this.totalAmount = totalAmount;
            this.methodOfPayment = methodOfPayment;
            this.billStatus =  "Pending";
        }

        public int getTableNumber() {
            return tableNumber;
        }

        public ArrayList<Order> getItemsOrdered() {
            return itemsOrdered;
        }

        public double getTotalAmount() {
            return totalAmount;
        }

        public String getMethodOfPayment() {
            return methodOfPayment;
        }

        public String getBillStatus() {
            return billStatus;
        }
    }

    public void generateBill(int tableNumber, String discountType, String paymentMethod){
        ArrayList<Order> orderToBill = new ArrayList<>();
        for(Order order : orderQueue){
            if(order.getTableNumber() == tableNumber &&order.getStatus().equals("Served")){
                orderToBill.add(order);
            }
        }
        if(!orderToBill.isEmpty()){
            double totalAmount = 0;
            System.out.println("\n----- Generated Bill -----");
            System.out.printf("%-15s %-15s %-15s %-15s \n","Items List","Quantity","Price/Per","Total Price");

            for (Order order : orderToBill) {
                for(Map.Entry<String, Integer> entry : order.getItemsOrdered().entrySet()){
                    double currAmt = menu.get(entry.getKey()) * entry.getValue();
                    totalAmount += currAmt;
                    System.out.printf("%-15s %-15s %-15.2f %-15.2f \n", entry.getKey(), entry.getValue(),(float) menu.get(entry.getKey()), currAmt);
                }
            }

            System.out.println("---------------------------------------------------------------");
            System.out.printf("%-47s %-15f \n","Total Amount Before Discount: ", totalAmount);
            totalAmount = applyDiscount(totalAmount, discountType);
            System.out.println("---------------------------------------------------------------");
            System.out.printf("\n%-47s %-15f\n","Total Amount After Discount: ", totalAmount);
            Bill bill = new Bill(tableNumber, orderToBill, (int) totalAmount, paymentMethod);

            billList.add(bill);
            for(Order order : orderToBill){
                orderList.add(order);
                orderQueue.remove(order);
            }
            System.out.println("Bill generated and payment recorded successfully!");
            return;
        }
        System.out.println("Order not found for the given table number!");
    }

    public double applyDiscount(double totalAmount, String discountType){
        double amountAfterDiscount = 0;
        if(discountType.equals("Fixed")){
            amountAfterDiscount = totalAmount -(totalAmount * 0.10);
            System.out.printf("%-47s %-15f","10% Fixed discount applied.", totalAmount * 0.10);
        }
        else if(discountType.equals("Percentage")){
            amountAfterDiscount = totalAmount -(totalAmount * (percentageDiscount / 100.0));
            System.out.printf("%-47s %-15f","5% Percentage discount applied.", (totalAmount * (percentageDiscount / 100.0)));
        } else {
            amountAfterDiscount = totalAmount;
            System.out.printf("%-47s %-15s","No discount applied.", "");
        }
        return amountAfterDiscount;
    }

    public void payBill(int tableNumber){
        for(Bill bill : billList){
            if(bill.getTableNumber() == tableNumber && bill.getBillStatus().equals("Pending") ){
                bill.billStatus = "Paid";
                System.out.println("Bill paid successfully for table number " + tableNumber);
                return;
            }
        }
        System.out.println("Bill not found for the given table number!");
    }
}
