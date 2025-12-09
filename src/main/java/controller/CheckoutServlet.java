package controller;

import dao.OrderDAO;
import entity.Item;
import entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "CheckoutServlet", urlPatterns = {"/checkout"})
public class CheckoutServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User acc = (User) session.getAttribute("acc");
        List<Item> cart = (List<Item>) session.getAttribute("cart");

        // 1. Kiểm tra đăng nhập
        if (acc == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        // 2. Kiểm tra giỏ hàng có trống không
        if (cart == null || cart.isEmpty()) {
            response.sendRedirect("home");
            return;
        }

        // 3. Lưu đơn hàng
        OrderDAO dao = new OrderDAO();
        double total = (double) session.getAttribute("totalMoney");
        dao.addOrder(acc, cart, total);

        // 4. Xóa giỏ hàng sau khi mua thành công
        session.removeAttribute("cart");
        session.removeAttribute("totalMoney");
        
        // 5. Chuyển hướng thông báo thành công
        request.setAttribute("mess", "Đặt hàng thành công! Cảm ơn bạn.");
        request.getRequestDispatcher("home").forward(request, response);
    }
}