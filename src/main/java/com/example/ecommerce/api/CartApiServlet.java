package com.example.ecommerce.api;

import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.ShoppingCart;
import com.example.ecommerce.mvc.CartSession;
import com.example.ecommerce.mvc.WebContextListener;
import com.example.ecommerce.service.ProductService;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "CartApiServlet", urlPatterns = "/api/cart")
public class CartApiServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        ShoppingCart cart = CartSession.getOrCreate(req.getSession());
        ApiJson.writeJson(resp, HttpServletResponse.SC_OK, cartToJson(cart));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        JsonObject body = ApiJson.readBody(req);
        String action = body.has("action") ? body.get("action").getAsString() : "";
        ShoppingCart cart = CartSession.getOrCreate(req.getSession());
        ProductService products = (ProductService) getServletContext().getAttribute(WebContextListener.ATTR_PRODUCT_SERVICE);

        switch (action) {
            case "add" -> {
                long productId = body.has("productId") ? body.get("productId").getAsLong() : -1;
                int qty = body.has("quantity") ? Math.max(1, body.get("quantity").getAsInt()) : 1;
                products.getProduct(productId).ifPresent(p -> cart.addProduct(p, qty));
            }
            case "update" -> {
                long productId = body.has("productId") ? body.get("productId").getAsLong() : -1;
                int qty = body.has("quantity") ? body.get("quantity").getAsInt() : 0;
                cart.updateQuantity(productId, qty);
            }
            case "remove" -> {
                long productId = body.has("productId") ? body.get("productId").getAsLong() : -1;
                cart.remove(productId);
            }
            default -> {
                ApiJson.writeJson(resp, HttpServletResponse.SC_BAD_REQUEST, error("Unknown action"));
                return;
            }
        }
        ApiJson.writeJson(resp, HttpServletResponse.SC_OK, cartToJson(cart));
    }

    private static JsonObject cartToJson(ShoppingCart cart) {
        JsonArray items = new JsonArray();
        for (CartItem line : cart.getItems()) {
            JsonObject row = new JsonObject();
            row.addProperty("quantity", line.getQuantity());
            row.addProperty("lineTotal", line.getLineTotal().toPlainString());
            row.add("product", ApiJson.gson().toJsonTree(line.getProduct()));
            items.add(row);
        }
        JsonObject root = new JsonObject();
        root.add("items", items);
        root.addProperty("subtotal", cart.getSubtotal().toPlainString());
        root.addProperty("itemCount", cart.getTotalItemCount());
        root.addProperty("empty", cart.isEmpty());
        return root;
    }

    private static JsonObject error(String message) {
        JsonObject o = new JsonObject();
        o.addProperty("error", message);
        return o;
    }
}
