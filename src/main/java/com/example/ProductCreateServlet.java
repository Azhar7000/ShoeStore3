package com.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import entity.Product;
import entity.ProductDAO;

import java.io.IOException;

@WebServlet("/product-create")
public class ProductCreateServlet extends HttpServlet {

    private ProductDAO dao = new ProductDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        Product p = new Product();
        p.setProductId(Integer.parseInt(req.getParameter("id")));
        p.setProductName(req.getParameter("name"));
        p.setProductDescription(req.getParameter("description"));
        p.setProductColor(req.getParameter("color"));
        p.setProductSize(Integer.parseInt(req.getParameter("size")));
        p.setProductPrice(Double.parseDouble(req.getParameter("price")));

        dao.insert(p);
//        resp.sendRedirect("product_read.jsp");
        resp.sendRedirect("products");

    }
}

