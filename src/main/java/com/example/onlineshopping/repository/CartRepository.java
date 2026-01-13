package com.example.onlineshopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.onlineshopping.entity.CartItem;

public interface CartRepository extends JpaRepository<CartItem, Long> {
}
