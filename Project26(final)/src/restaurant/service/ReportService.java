package restaurant.service;

import restaurant.model.MenuItem;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {

    public Map<String, Double> toMap(List<MenuItem> menu) {
        return menu.stream()
                .collect(Collectors.toMap(MenuItem::name, MenuItem::price));
    }

    public Map<String, List<MenuItem>> group(List<MenuItem> menu) {
        return menu.stream()
                .collect(Collectors.groupingBy(MenuItem::category));
    }

    public Map<Boolean, List<MenuItem>> partition(List<MenuItem> menu) {
        return menu.stream()
                .collect(Collectors.partitioningBy(m -> m.price() > 10));
    }
}