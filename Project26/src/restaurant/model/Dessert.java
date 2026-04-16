package restaurant.model;

public record Dessert(String name, double price, boolean cold, int calories)
        implements MenuItem {

    @Override
    public String category() {
        return "Dessert";
    }
}