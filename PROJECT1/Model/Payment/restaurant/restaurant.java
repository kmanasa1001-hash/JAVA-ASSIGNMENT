package restaurant;
import menu.Menu;
import model.Customer;
import model.Food;
import model.Order;
import model.OrderItem;
public class Restaurant {
    private String restaurantName;
    private Menu menu;
    public Restaurant(String restaurantName) {
        this.restaurantName = restaurantName;
        this.menu = new Menu();
    }
    public void addFood(Food food) {
        menu.addFood(food);
    }
    public void displayMenu() {
        System.out.println("\n===== " + restaurantName + " =====");
        menu.displayMenu();
    }
    public Order createOrder(int orderId, Customer customer) {
        return new Order(orderId, customer);
    }
    public boolean addItemToOrder(
            Order order,
            int foodId,
            int quantity) {
        Food food = menu.findFoodById(foodId);
        if (food == null) {
            return false;
        }
        OrderItem item =
                new OrderItem(food, quantity);
        order.addItem(item);
        return true;
    }
}
