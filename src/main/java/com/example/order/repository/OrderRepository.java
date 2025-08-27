
package com.example.order.repository;

import com.example.order.model.Order;
import java.util.*;

public class OrderRepository {
    private final Map<Long, Order> orders = new HashMap<>();
    private long counter = 1;

    public Order save(Order order) {
        if (order.getId() == null) {
            order.setId(counter++);
        }
        orders.put(order.getId(), order);
        return order;
    }

    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(orders.get(id));
    }

    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    public void delete(Long id) {
        orders.remove(id);
    }
}
