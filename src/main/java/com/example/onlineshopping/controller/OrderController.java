package com.example.onlineshopping.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.onlineshopping.entity.CartItem;
import com.example.onlineshopping.service.CartService;
import com.example.onlineshopping.service.OrderService;

@Controller
public class OrderController {

    private final CartService cartService;
    private final OrderService orderService;

    public OrderController(CartService cartService, OrderService orderService) {
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @GetMapping("/order/place")
    public String placeOrder(Model model) {

        double totalAmount = 0;
        for (CartItem item : cartService.getCartItems()) {
            totalAmount += item.getProduct().getPrice();
        }

        orderService.placeOrder(totalAmount);
        cartService.clearCart();

        model.addAttribute("amount", totalAmount);
        return "order-success"; // order-success.jsp
    }
}
