package restaurant.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private final String orderId;
    private final Customer customer;
    private final LocalDateTime createdAt;
    private final List<OrderItem> items = new ArrayList<>();
    private OrderStatus status;

    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.PENDING;
    }

    public void addItem(MenuItem item, int qty) {
        items.add(new OrderItem(item, qty));
    }

    public double total() {
        return items.stream().mapToDouble(OrderItem::lineTotal).sum();
    }

    public String getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<OrderItem> getItems() { return items; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus s) { status = s; }
}