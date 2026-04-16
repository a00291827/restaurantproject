package restaurant.model;

public sealed interface MenuItem permits Food, Drink, Dessert {
    String name();
    double price();
    String category();
}