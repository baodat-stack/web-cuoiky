package controller;

import dao.ProductDAO;
import entity.Product;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Lấy dữ liệu từ DB
        ProductDAO dao = new ProductDAO();
        List<Product> list = dao.getAllProducts();
        
        // Đẩy dữ liệu sang JSP
        request.setAttribute("listP", list);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}