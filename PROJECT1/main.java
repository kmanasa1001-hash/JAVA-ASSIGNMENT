package main;
import java.util.Scanner;
import model.Customer;
import model.Food;
import model.Order;
import model.OrderStatus;
import billing.Bill;
import payment.Payment;
import payment.CashPayment;
import payment.UpiPayment;
import restaurant.Restaurant;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Restaurant restaurant =
                new Restaurant("Dedeepya Restaurant");
        Food pizza = new Food(1, "Pizza", 200);
        Food burger = new Food(2, "Burger", 120);
        Food biryani = new Food(3, "Biryani", 180);
        Food coffee = new Food(4, "Coffee", 80);

        
        restaurant.addFood(pizza);
        restaurant.addFood(burger);
        restaurant.addFood(biryani);
        restaurant.addFood(coffee);

        Customer customer =
                new Customer(1, "Dedeepya", "9876543210");

        
        Order order =
                restaurant.createOrder(101, customer);

        Bill bill = null;

        int choice;
        do {
            System.out.println("\n===== RESTAURANT ORDERING SYSTEM =====");
            System.out.println("1. View Menu");
            System.out.println("2. Place Order");
            System.out.println("3. View Bill");
            System.out.println("4. Make Payment");
            System.out.println("5. View Order Status");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            switch (choice) {

                case 1:
                    restaurant.displayMenu();
                    break;
                case 2:
                    restaurant.displayMenu();
                    System.out.print("Enter food ID: ");
                    int foodId = scanner.nextInt();
                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();
                    if (quantity <= 0) {
                        System.out.println(
                                "Quantity must be greater than 0.");
                        break;
                    }
                    boolean added =
                            restaurant.addItemToOrder(
                                    order,
                                    foodId,
                                    quantity);
                    if (added) {
                        System.out.println(
                                "Item added successfully!");
                    } else {
                        System.out.println(
                                "Invalid food ID.");
                    }
                    break;
                case 3:
                    if (bill == null) {
                        bill = new Bill(501, order);
                    }
                    bill.printBill();
                    break;
                case 4:
                    if (bill == null) {
                        bill = new Bill(501, order);
                    }
                    System.out.println("\nChoose Payment Method:");
                    System.out.println("1. Cash");
                    System.out.println("2. UPI");
                    System.out.print("Enter choice: ");
                    int paymentChoice = scanner.nextInt();
                    Payment payment;
                    if (paymentChoice == 1) {
                        payment =
                                new CashPayment(
                                        bill.getBillAmount());
                        bill.makePayment(payment);
                    } else if (paymentChoice == 2) {
                        payment =
                                new UpiPayment(
                                        bill.getBillAmount());
                        bill.makePayment(payment);
                    } else {
                        System.out.println(
                                "Invalid payment choice.");
                    }
                    break;
                case 5:
                    System.out.println("\n===== ORDER STATUS =====");
                    System.out.println(
                            "Current Status: "
                            + order.getStatus());
                    System.out.println("\n1. PLACED");
                    System.out.println("2. PREPARING");
                    System.out.println("3. READY");
                    System.out.println("4. DELIVERED");
                    System.out.print("Choose new status: ");
                    int statusChoice = scanner.nextInt();
                    if (statusChoice == 1) {
                        order.updateStatus(
                                OrderStatus.PLACED);
                    } else if (statusChoice == 2) {
                        order.updateStatus(
                                OrderStatus.PREPARING);
                    } else if (statusChoice == 3) {
                        order.updateStatus(
                                OrderStatus.READY);
                    } else if (statusChoice == 4) {
                        order.updateStatus(
                                OrderStatus.DELIVERED);
                    } else {
                        System.out.println(
                                "Invalid status choice.");
                        break;
                    }
                    System.out.println(
                            "Order status updated to: "
                            + order.getStatus());
                    break;
                case 6:
                    System.out.println(
                            "Thank you for visiting!");
                    break;
                default:
                    System.out.println(
                            "Invalid choice.");
            }
        } while (choice != 6);
        scanner.close();
    }
}
