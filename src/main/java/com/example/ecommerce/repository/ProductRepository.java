package com.example.ecommerce.repository;

import com.example.ecommerce.model.Product;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ProductRepository {

    private final Map<Long, Product> products = new LinkedHashMap<>();

    public ProductRepository() {
        seedDemoData();
    }

    private void seedDemoData() {
        put(new Product(1, "Wireless Headphones",
                "Noise-cancelling over-ear headphones with 30h battery.",
                new BigDecimal("129.99"), "/static/img/headphones.svg"));
        put(new Product(2, "Mechanical Keyboard",
                "Tenkeyless RGB mechanical keyboard, tactile switches.",
                new BigDecimal("89.50"), "/static/img/keyboard.svg"));
        put(new Product(3, "USB-C Hub",
                "7-in-1 hub: HDMI, USB 3.0, SD, and power delivery.",
                new BigDecimal("45.00"), "/static/img/hub.svg"));
        put(new Product(4, "Webcam HD",
                "1080p autofocus webcam with privacy shutter.",
                new BigDecimal("59.99"), "/static/img/webcam.svg"));
    }

    private void put(Product p) {
        products.put(p.getId(), p);
    }

    public List<Product> findAll() {
        return List.copyOf(products.values());
    }

    public Optional<Product> findById(long id) {
        return Optional.ofNullable(products.get(id));
    }
}
