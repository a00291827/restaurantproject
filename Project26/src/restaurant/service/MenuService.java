package restaurant.service;

import restaurant.model.Food;
import restaurant.model.MenuItem;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class MenuService {

    private final List<MenuItem> menu;

    public MenuService(List<MenuItem> menu) {
        this.menu = menu;
    }

    // Sorts menu items by price from lowest to highest
    public List<MenuItem> sortedByPrice() {
        return menu.stream()
                .sorted((a, b) -> Double.compare(a.price(), b.price()))
                .toList();
    }

    // Finds the cheapest menu item
    public Optional<MenuItem> cheapest() {
        return menu.stream()
                .min((a, b) -> Double.compare(a.price(), b.price()));
    }

    // Returns only vegetarian food items
    public List<MenuItem> vegetarianItems() {
        return menu.stream()
                .filter(item -> item instanceof Food food && food.vegetarian())
                .toList();
    }

    // Generic filtering method using Predicate
    public List<MenuItem> filter(Predicate<MenuItem> p) {
        return menu.stream()
                .filter(p)
                .toList();
    }

    // Filters items by category such as Food, Drink or Dessert
    public List<MenuItem> byCategory(String category) {
        return menu.stream()
                .filter(item -> item.category().equalsIgnoreCase(category))
                .toList();
    }

    // Returns the number of menu items
    public long count() {
        return menu.stream().count();
    }

    // Checks if any item costs more than €10
    public boolean anyExpensive() {
        return menu.stream()
                .anyMatch(m -> m.price() > 10);
    }

    // Checks if all prices are greater than 0
    public boolean allPositive() {
        return menu.stream()
                .allMatch(m -> m.price() > 0);
    }

    // Checks if no item has an empty name
    public boolean noneBlank() {
        return menu.stream()
                .noneMatch(m -> m.name().isBlank());
    }
}