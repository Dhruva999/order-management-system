
package com.example.order.service;

import com.example.order.model.Order;
import com.example.order.repository.OrderRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repo = new OrderRepository();

    public Order createOrder(Order order) {
        return repo.save(order);
    }

    public Order getOrder(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public List<Order> getAllOrders() {
        return repo.findAll();
    }

    public void deleteOrder(Long id) {
        repo.delete(id);
    }
}
