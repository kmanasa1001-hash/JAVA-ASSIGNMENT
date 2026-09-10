package menu;
import model.Food;
import java.util.ArrayList;
public class Menu {
    private ArrayList<Food> foods;
    public Menu() {
        foods = new ArrayList<>();
    }
    public void addFood(Food food) {
        foods.add(food);
    }
    public void displayMenu() {
        System.out.println("\n===== MENU =====");
        for (Food food : foods) {
            food.displayFood();
        }
    }
    public Food findFoodById(int foodId) {
        for (Food food : foods) {
            if (food.getFoodId() == foodId) {
                return food;
            }
        }
        return null;
    }
}