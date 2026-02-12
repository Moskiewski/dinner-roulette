package model;

import java.time.LocalDate;

public class Dish {

    private String name;
    private double cost;
    private int prepTime;
    private String category;
    private int difficulty;
    private LocalDate lastCooked;

    public Dish(String name, double cost, int prepTime,
                String category, int difficulty) {
        this.name = name;
        this.cost = cost;
        this.prepTime = prepTime;
        this.category = category;
        this.difficulty = difficulty;
        this.lastCooked = null;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public int getPrepTime() {
        return prepTime;
    }

    public String getCategory() {
        return category;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setLastCooked(LocalDate date) {
        lastCooked = date;
    }

    public boolean wasCookedRecently() {
        if (lastCooked == null) return false;
        return lastCooked.isAfter(LocalDate.now().minusDays(7));
    }

    public String getDifficultyStars() {
        return "★".repeat(difficulty) + "☆".repeat(3 - difficulty);
    }

    public String toString() {
        return String.format("%s | %.2f zł | %d min | %s | %s",
                name, cost, prepTime, category, getDifficultyStars());
    }
}

