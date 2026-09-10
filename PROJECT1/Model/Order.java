package model;
import java.util.ArrayList;
public class Order {
    private int orderId;
    private Customer customer;
    private ArrayList<OrderItem> items;
    private OrderStatus status;

    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.status = OrderStatus.PLACED;
    }
    public void addItem(OrderItem item) {
        items.add(item);
    }
    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getItemTotal();
        }
        return total;
    }
    public OrderStatus getStatus() {
        return status;
    }
    public void updateStatus(OrderStatus status) {
        this.status = status;
    }
    public void displayOrder() {
        System.out.println("\n===== ORDER =====");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getCustomerName());
        System.out.println("Status: " + status);
        System.out.println("\nItems:");

        for (OrderItem item : items) {
            item.displayItem();
        }
        System.out.println("----------------");
        System.out.println("Total: ₹" + calculateTotal());
    }
}
