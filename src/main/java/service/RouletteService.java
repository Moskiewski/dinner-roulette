package service;

import model.Dish;

import java.time.LocalDate;
import java.util.*;

public class RouletteService {

    private DishManager dishManager;
    private List<Dish> recentlyCooked = new ArrayList<>();

    public RouletteService(DishManager manager) {
        this.dishManager = manager;
    }

    public Dish drawDish(boolean excludeRecent, String preferredCategory, double maxCost, int maxPrepTime) {
        List<Dish> candidates = dishManager.getAllDishes();
        if (candidates.isEmpty()) {
            throw new IllegalArgumentException("No dishes in data base");
        }
        List<Dish> filtered = new ArrayList<>();

        for (Dish dish : candidates) {
            boolean valid = true;

            if (excludeRecent && dish.wasCookedRecently()) {
                valid = false;
            }
            if (preferredCategory != null && !dish.getCategory().equalsIgnoreCase(preferredCategory)) {
                valid = false;
            }
            if (dish.getCost() > maxCost) {
                valid = false;
            }
            if (dish.getPrepTime() > maxPrepTime) {
                valid = false;
            }
            if (valid) {
                filtered.add(dish);
            }
        }

        if (filtered.isEmpty()) {
            filtered = candidates;
        }

        Random random = new Random();
        Dish chosen = filtered.get(random.nextInt(filtered.size()));

        chosen.setLastCooked(LocalDate.now());
        recentlyCooked.add(chosen);

        return chosen;
    }

    public List<Dish> drawWeeklyMenu() {
        List<Dish> weeklyMenu = new ArrayList<>();
        Set<String> usedCategories = new HashSet<>();
        for (int i = 0; i < 7; i++) {
            Dish dish;
            do {
                dish = drawDish(true, null, 35.0, 90);
            } while (usedCategories.contains(dish.getCategory()));
            weeklyMenu.add(dish);
            usedCategories.add(dish.getCategory());

        }
        return weeklyMenu;
    }

    public Dish suggestByBudget(double budget, int availableTime) {
        List<Dish> affordable = new ArrayList<>();
        for (Dish dish : dishManager.getAllDishes()) {
            if (dish.getCost() <= budget && dish.getPrepTime() <= availableTime) {
                affordable.add(dish);
            }
        }

        if (affordable.isEmpty()) {
            return null;
        }

        Random random = new Random();
        return affordable.get(random.nextInt(affordable.size()));
    }
}
