package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "LogoutServlet", urlPatterns = {"/logout"})
public class LogoutServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Lấy phiên làm việc hiện tại (Session)
        HttpSession session = request.getSession();
        
        // 2. Xóa thông tin người dùng đã lưu trong session (key là "acc")
        session.removeAttribute("acc"); 
        
        // 3. (Tùy chọn) Xóa luôn giỏ hàng khi đăng xuất
        // session.removeAttribute("cart"); 
        // session.removeAttribute("totalMoney");

        // 4. Chuyển hướng về trang chủ
        response.sendRedirect("home");
    }
}