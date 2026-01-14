package com.example.onlineshopping.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.onlineshopping.entity.Product;
import com.example.onlineshopping.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }
    
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

}
