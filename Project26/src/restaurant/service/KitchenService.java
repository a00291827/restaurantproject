package restaurant.service;

import restaurant.model.Order;
import restaurant.model.OrderStatus;

import java.util.List;
import java.util.concurrent.*;

public class KitchenService {

    public List<String> process(List<Order> orders) {

        ExecutorService ex = Executors.newFixedThreadPool(2);

        List<Callable<String>> tasks = orders.stream()
                .map(o -> (Callable<String>) () -> {
                    o.setStatus(OrderStatus.PREPARING);
                    Thread.sleep(500);
                    o.setStatus(OrderStatus.READY);
                    return "Finished " + o.getOrderId();
                }).toList();

        try {
            return ex.invokeAll(tasks).stream()
                    .map(f -> {
                        try { return f.get(); }
                        catch (Exception e) { return "Error"; }
                    }).toList();
        } catch (InterruptedException e) {
            return List.of("Error");
        } finally {
            ex.shutdown();
        }
    }
}