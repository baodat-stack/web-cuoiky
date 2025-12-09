package filter;

import entity.User;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

// Chặn các đường dẫn liên quan đến thanh toán hoặc tài khoản
@WebFilter(urlPatterns = {"/checkout", "/profile"}) 
public class AuthFilter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) 
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        HttpSession session = request.getSession();
        
        User account = (User) session.getAttribute("acc"); // Giả sử khi login bạn lưu user vào session tên là "acc"
        
        if (account == null) {
            // Chưa đăng nhập thì đá về trang login
            response.sendRedirect("login.jsp");
        } else {
            // Đã đăng nhập thì cho đi tiếp
            chain.doFilter(req, res);
        }
    }
    // init và destroy để trống cũng được
    public void init(FilterConfig config) {}
    public void destroy() {}
}