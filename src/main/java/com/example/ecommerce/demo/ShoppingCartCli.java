package com.example.ecommerce.demo;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.ShoppingCart;

import java.math.BigDecimal;

/**
 * Small command-line entry point so you can exercise the model without Maven or a servlet
 * container. Not used by the web app.
 */
public final class ShoppingCartCli {

    public static void main(String[] args) {
        Product mug = new Product(99, "Demo mug", "For javac/java smoke tests.", new BigDecimal("12.50"), "");
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(mug, 2);
        cart.addProduct(
                new Product(100, "Sticker", "Vinyl", new BigDecimal("1.00"), ""),
                5);

        System.out.println("Line count: " + cart.getItems().size());
        System.out.println("Total items: " + cart.getTotalItemCount());
        System.out.println("Subtotal: " + cart.getSubtotal());
    }

    private ShoppingCartCli() {
    }
}
