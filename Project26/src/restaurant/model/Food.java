package restaurant.model;

public record Food(String name, double price, boolean vegetarian, int calories)
        implements MenuItem {

    @Override
    public String category() {
        return "Food";
    }
}