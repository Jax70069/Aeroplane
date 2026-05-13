package com.example.ecommerce.mvc;

import com.example.ecommerce.model.ShoppingCart;
import jakarta.servlet.http.HttpSession;

public final class CartSession {

    private static final String CART_KEY = "shoppingCart";

    private CartSession() {
    }

    public static ShoppingCart getOrCreate(HttpSession session) {
        Object o = session.getAttribute(CART_KEY);
        if (o instanceof ShoppingCart cart) {
            return cart;
        }
        ShoppingCart cart = new ShoppingCart();
        session.setAttribute(CART_KEY, cart);
        return cart;
    }
}
