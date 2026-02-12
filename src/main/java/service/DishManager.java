package service;

import model.Dish;

import java.util.ArrayList;
import java.util.List;

public class DishManager {

    private List<Dish> dishes = new ArrayList<>();

    public DishManager() {
        loadSampleDish();
    }

    private void loadSampleDish() {

        dishes.add(new Dish("Spaghetti Bolognese", 5.50, 45, "pasta", 2));
        dishes.add(new Dish("Chicken goujons", 5, 30, "chicken", 2));
        dishes.add(new Dish("Pizza", 4, 60, "pizza", 2));
        dishes.add(new Dish("Lentil Stir Fry Noodles", 6, 20, "noodles", 2));
        dishes.add(new Dish("Laksa Noodles", 6, 30, "noodles", 2));
        dishes.add(new Dish("Quinoa Burger", 5, 30, "burgers", 2));
        dishes.add(new Dish("Chicken Burger", 4, 30, "burgers", 2));
        dishes.add(new Dish("Puttanesca", 4, 30, "pasta", 2));
        dishes.add(new Dish("Penne all'arrabbiata", 4, 45, "pasta", 3));
        dishes.add(new Dish("Salmon with baby potatoes", 7, 45, "fishdish", 3));
        dishes.add(new Dish("Chorizo risotto", 4, 45, "ricedishes", 2));
        dishes.add(new Dish("Vegetable risotto", 5, 45, "ricedishes", 3));
        dishes.add(new Dish("Halloumi burger", 4, 30, "burgers", 2));
        dishes.add(new Dish("Tacos", 6, 35, "tacos", 2));
        dishes.add(new Dish("Kettle", 5, 120, "other", 2));
        dishes.add(new Dish("Jerk chicken", 5, 65, "chicken", 2));
        dishes.add(new Dish("Carbonara", 5, 45, "pasta", 2));
        dishes.add(new Dish("Hash browns", 5, 45, "other", 2));
        dishes.add(new Dish("Tomato soup", 5, 75, "soups", 2));
        dishes.add(new Dish("Chicken soup", 5, 120, "soups", 2));

    }

    public List<Dish> getAllDishes() {
        return new ArrayList<>(dishes);
    }

    public List<Dish> getDishesByCategory(String category) {
        List<Dish> result = new ArrayList<>();
        for (Dish dish : dishes) {
            if (dish.getCategory().equalsIgnoreCase(category)) {
                result.add(dish);
            }
        }
        return result;
    }

    public Dish findDishByName(String name) {
        for (Dish dish : dishes) {
            if (dish.getName().equalsIgnoreCase(name)) {
                return dish;
            }
        }
        return null;

    }

    public void addDish(Dish dish) {
        dishes.add(dish);
    }
}
