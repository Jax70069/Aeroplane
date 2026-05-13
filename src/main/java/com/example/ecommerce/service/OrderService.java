package com.example.ecommerce.service;

import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.ShoppingCart;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class OrderService {

    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public Order placeOrder(ShoppingCart cart, String customerEmail) {
        if (cart == null || cart.isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }
        String email = customerEmail == null ? "" : customerEmail.trim();
        if (!EMAIL.matcher(email).matches()) {
            throw new IllegalArgumentException("Valid email is required");
        }
        List<CartItem> snapshot = new ArrayList<>(cart.getItems());
        Order order = new Order(email, snapshot, cart.getSubtotal());
        cart.clear();
        return order;
    }
}
