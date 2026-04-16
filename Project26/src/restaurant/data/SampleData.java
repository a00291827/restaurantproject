package restaurant.data;

import restaurant.model.Customer;
import restaurant.model.Dessert;
import restaurant.model.Drink;
import restaurant.model.Food;
import restaurant.model.MenuItem;
import restaurant.model.Order;

import java.util.List;

public class SampleData {

    public static List<MenuItem> menu() {
        return List.of(
                new Food("Margherita Pizza", 12.50, true, 850),
                new Food("Beef Burger", 14.00, false, 980),
                new Food("Caesar Salad", 10.00, false, 420),

                new Drink("Coke", 3.00, false, "330ml"),
                new Drink("Coke Zero", 2.50, false, "330ml"),
                new Drink("Orange Juice", 3.50, false, "300ml"),
                new Drink("House Wine", 6.50, true, "175ml"),

                new Dessert("Chocolate Cake", 5.50, false, 450),
                new Dessert("Ice Cream Sundae", 4.50, true, 380),
                new Dessert("Cheesecake", 5.00, false, 410)
        );
    }

    public static List<Order> orders(List<MenuItem> menu) {
        Customer c = new Customer("C1", "John", "john@mail.com");

        Order o1 = new Order("O1", c);
        o1.addItem(menu.get(0), 2);

        Order o2 = new Order("O2", c);
        o2.addItem(menu.get(1), 1);

        return List.of(o1, o2);
    }
}