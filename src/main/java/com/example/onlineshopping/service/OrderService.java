package com.example.onlineshopping.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.onlineshopping.entity.Order;
import com.example.onlineshopping.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order placeOrder(double totalAmount) {
        Order order = new Order(totalAmount);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
