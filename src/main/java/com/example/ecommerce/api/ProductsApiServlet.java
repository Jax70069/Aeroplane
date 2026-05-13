package com.example.ecommerce.api;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.mvc.WebContextListener;
import com.example.ecommerce.service.ProductService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProductsApiServlet", urlPatterns = "/api/products")
public class ProductsApiServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        ProductService products = (ProductService) getServletContext().getAttribute(WebContextListener.ATTR_PRODUCT_SERVICE);
        List<Product> list = products.listCatalog();
        ApiJson.writeJson(resp, HttpServletResponse.SC_OK, list);
    }
}
