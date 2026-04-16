package restaurant.service;

import restaurant.model.Order;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileService {

    public void save(List<Order> orders) throws Exception {
        Files.writeString(Path.of("orders.txt"), orders.toString());
    }
}