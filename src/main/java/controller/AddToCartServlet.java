package controller;

import dao.ProductDAO;
import entity.Item;
import entity.Product;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "AddToCartServlet", urlPatterns = {"/add-to-cart"})
public class AddToCartServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        ProductDAO dao = new ProductDAO();
        Product p = dao.getProductById(id); // Bạn cần viết thêm hàm này trong ProductDAO

        HttpSession session = request.getSession();
        List<Item> cart = (List<Item>) session.getAttribute("cart");
        
        if (cart == null) {
            cart = new ArrayList<>();
            cart.add(new Item(p, 1, p.getPrice()));
        } else {
            boolean found = false;
            for (Item item : cart) {
                if (item.getProduct().getId() == id) {
                    item.setQuantity(item.getQuantity() + 1);
                    found = true;
                    break;
                }
            }
            if (!found) {
                cart.add(new Item(p, 1, p.getPrice()));
            }
        }
        
        // Tính tổng tiền giỏ hàng để hiển thị
        double totalMoney = 0;
        for (Item item : cart) {
            totalMoney += (item.getQuantity() * item.getPrice());
        }
        
        session.setAttribute("cart", cart);
        session.setAttribute("totalMoney", totalMoney);
        response.sendRedirect("home"); // Hoặc redirect về trang sản phẩm
    }
}