package controller;

import dao.UserDAO;
import entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    // GET: Hiển thị trang login
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    // POST: Xử lý form đăng nhập
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String u = request.getParameter("user");
        String p = request.getParameter("pass");
        
        UserDAO dao = new UserDAO();
        User a = dao.login(u, p);
        
        if (a == null) {
            request.setAttribute("mess", "Sai tài khoản hoặc mật khẩu!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            HttpSession session = request.getSession();
            session.setAttribute("acc", a); // Lưu user vào session
            session.setMaxInactiveInterval(60*60*24); // Session tồn tại 1 ngày
            response.sendRedirect("home"); // Quay về trang chủ
        }
    }
}