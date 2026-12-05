import  java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<FoodItem> foodItems = new ArrayList<>();

        // Default Food items
        // 1st argument = FoodId, 2nd = Food Name, 3rd = Price, Fourth = Stock, Last = Category
        foodItems.add(new FoodItem(1, "Diwata Chicken", 120, 15, "Main Dish"));
        foodItems.add(new FoodItem(2, "Crispy Pork Sisig ", 99, 10, "Main Dish"));
        foodItems.add(new FoodItem(3, "Sizzling Liempo", 105, 5, "Main Dish"));

        foodItems.add(new FoodItem(4, "Iced Tea", 20, 15, "Drinks"));
        foodItems.add(new FoodItem(5, "Coke", 20, 15, "Drinks"));
        foodItems.add(new FoodItem(6, "Gulaman", 20, 15, "Drinks"));

        foodItems.add(new FoodItem(7, "Sinigang", 130, 3, "Soup"));
        foodItems.add(new FoodItem(8, "Bulalo", 150, 3, "Soup"));
        foodItems.add(new FoodItem(9, "Nilaga", 160, 3, "Soup"));

        Customer customer = new Customer(1, "Josh");
        customer.displayFoodMenu(foodItems);


    }
}