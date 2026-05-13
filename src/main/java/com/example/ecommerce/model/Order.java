package com.example.ecommerce.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class Order {

    private final String id;
    private final Instant createdAt;
    private final String customerEmail;
    private final List<CartItem> items;
    private final BigDecimal total;

    public Order(String customerEmail, List<CartItem> items, BigDecimal total) {
        this.id = UUID.randomUUID().toString();
        this.createdAt = Instant.now();
        this.customerEmail = customerEmail;
        this.items = List.copyOf(items);
        this.total = total;
    }

    public String getId() {
        return id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
