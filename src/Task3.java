
import java.util.ArrayList;
import java.util.List;

class Order {
    private int orderId;
    private String customerName;
    private double amount;
    private String status;

    public Order(int orderId, String customerName, double amount, String status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
        this.status = status;
    }

    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return "OrderId=" + orderId + ", Customer='" + customerName + "', Amount=Rs " + amount + ", Status='" + status + "'";
    }
}

public class Task3 {
    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();


        orders.add(new Order(501, "Rahul", 1200.0, "Completed"));
        orders.add(new Order(502, "Anjali", 450.0, "Pending"));
        orders.add(new Order(503, "Rahul", 2500.0, "Completed")); // Duplicate customer name
        orders.add(new Order(504, "Vikram", 350.0, "Cancelled"));
        orders.add(new Order(505, "Priya", 1800.0, "Completed"));
        orders.add(new Order(506, "Anjali", 990.0, "Completed"));  // Duplicate customer name
        orders.add(new Order(507, "Amit", 5400.0, "Completed"));
        orders.add(new Order(508, "Siddharth", 150.0, "Pending"));

        System.out.println("--- All Orders ---");
        orders.forEach(System.out::println);
        System.out.println();

        List<Order> completedOrders = orders.stream()
                .filter(order -> order.getStatus().equalsIgnoreCase("Completed"))
                .toList();

        System.out.println("Completed Orders: ");
        completedOrders.forEach(System.out::println);
        System.out.println();

        double totalRevenue = orders.stream()
                .filter(order -> order.getStatus().equalsIgnoreCase("Completed"))
                .mapToDouble(Order::getAmount).sum();

        System.out.println("Total Revenue Generated: Rs " + totalRevenue);
        System.out.println();

        Order highestOrder = orders.get(0);
        
        for (Order order:orders){
            if(order.getAmount()>highestOrder.getAmount()){
                highestOrder=order;
            }
        }
        
        System.out.println("Order with the Highest Amount: "+highestOrder);
        System.out.println();
        
        List<String> uniqueCustomers = orders.stream()
                .map(Order::getCustomerName)
                .distinct() 
                .toList();

        System.out.println("Unique Customer Names:");
        System.out.println(uniqueCustomers);
    }
}