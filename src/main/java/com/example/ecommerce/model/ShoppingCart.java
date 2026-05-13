package com.example.ecommerce.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ShoppingCart {

    private final Map<Long, CartItem> itemsByProductId = new LinkedHashMap<>();

    public void addProduct(Product product, int quantity) {
        if (quantity <= 0) {
            return;
        }
        itemsByProductId.merge(product.getId(), new CartItem(product, quantity), (existing, incoming) -> {
            existing.addQuantity(incoming.getQuantity());
            return existing;
        });
    }

    public void updateQuantity(long productId, int quantity) {
        CartItem item = itemsByProductId.get(productId);
        if (item == null) {
            return;
        }
        if (quantity <= 0) {
            itemsByProductId.remove(productId);
        } else {
            item.setQuantity(quantity);
        }
    }

    public void remove(long productId) {
        itemsByProductId.remove(productId);
    }

    public void clear() {
        itemsByProductId.clear();
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(itemsByProductId.values());
    }

    public boolean isEmpty() {
        return itemsByProductId.isEmpty();
    }

    public BigDecimal getSubtotal() {
        return itemsByProductId.values().stream()
                .map(i -> i.getProduct().getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public int getTotalItemCount() {
        return itemsByProductId.values().stream().mapToInt(CartItem::getQuantity).sum();
    }
}
