package com.example.ecommerce.api;

import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.ShoppingCart;
import com.example.ecommerce.mvc.CartSession;
import com.example.ecommerce.mvc.WebContextListener;
import com.example.ecommerce.service.OrderService;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "CheckoutApiServlet", urlPatterns = "/api/checkout")
public class CheckoutApiServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        OrderService orderService = (OrderService) getServletContext().getAttribute(WebContextListener.ATTR_ORDER_SERVICE);
        ShoppingCart cart = CartSession.getOrCreate(req.getSession());
        JsonObject body = ApiJson.readBody(req);
        String email = body.has("email") ? body.get("email").getAsString() : "";

        try {
            Order order = orderService.placeOrder(cart, email);
            ApiJson.writeJson(resp, HttpServletResponse.SC_OK, orderToJson(order));
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JsonObject err = new JsonObject();
            err.addProperty("error", ex.getMessage());
            ApiJson.writeJson(resp, HttpServletResponse.SC_BAD_REQUEST, err);
        }
    }

    private static JsonObject orderToJson(Order order) {
        JsonArray items = new JsonArray();
        for (CartItem line : order.getItems()) {
            JsonObject row = new JsonObject();
            row.addProperty("quantity", line.getQuantity());
            row.addProperty("lineTotal", line.getLineTotal().toPlainString());
            row.add("product", ApiJson.gson().toJsonTree(line.getProduct()));
            items.add(row);
        }
        JsonObject o = new JsonObject();
        o.addProperty("id", order.getId());
        o.addProperty("createdAt", order.getCreatedAt().toString());
        o.addProperty("customerEmail", order.getCustomerEmail());
        o.addProperty("total", order.getTotal().toPlainString());
        o.add("items", items);
        return o;
    }
}
