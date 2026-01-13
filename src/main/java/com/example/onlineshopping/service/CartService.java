package com.example.onlineshopping.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.onlineshopping.entity.CartItem;
import com.example.onlineshopping.entity.Product;
import com.example.onlineshopping.repository.CartRepository;

@Service
public class CartService {

    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public List<CartItem> getCartItems() {
        return cartRepository.findAll();
    }

    public void addToCart(Product product) {
        CartItem item = new CartItem(product, 1);
        cartRepository.save(item);
    }

    public void removeFromCart(Long id) {
        cartRepository.deleteById(id);
    }

    public void clearCart() {
        cartRepository.deleteAll();
    }
}
