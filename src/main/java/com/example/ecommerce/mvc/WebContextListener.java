package com.example.ecommerce.mvc;

import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.service.OrderService;
import com.example.ecommerce.service.ProductService;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class WebContextListener implements ServletContextListener {

    public static final String ATTR_PRODUCT_SERVICE = "productService";
    public static final String ATTR_ORDER_SERVICE = "orderService";

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();
        ProductRepository repo = new ProductRepository();
        ctx.setAttribute(ATTR_PRODUCT_SERVICE, new ProductService(repo));
        ctx.setAttribute(ATTR_ORDER_SERVICE, new OrderService());
    }
}
