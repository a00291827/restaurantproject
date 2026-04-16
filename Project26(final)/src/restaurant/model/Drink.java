package restaurant.model;

public record Drink(String name, double price, boolean alcoholic, String size)
        implements MenuItem {

    @Override
    public String category() {
        return "Drink";
    }
}