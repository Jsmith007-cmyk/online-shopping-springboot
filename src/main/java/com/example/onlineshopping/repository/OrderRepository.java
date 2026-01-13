package com.example.onlineshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.onlineshopping.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
