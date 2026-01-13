package com.example.onlineshopping.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.onlineshopping.entity.Product;
import com.example.onlineshopping.service.ProductService;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public String showProducts(Model model) {

        // If DB empty, add sample products
        if (productService.getAllProducts().isEmpty()) {
            productService.saveProduct(
                new Product("T-Shirt", "Cotton casual wear", 499, 10)
            );
            productService.saveProduct(
                new Product("Jeans", "Blue denim jeans", 1299, 5)
            );
            productService.saveProduct(
                new Product("Shoes", "Running shoes", 2499, 3)
            );
        }

        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);

        return "products"; // products.jsp
    }
}
