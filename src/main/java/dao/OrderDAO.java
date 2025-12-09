package dao;
import context.DBContext;
import entity.Item;
import entity.User;
import java.sql.*;
import java.time.LocalDate;
import java.util.List;

public class OrderDAO {
    // Hàm này phải xử lý Transaction để đảm bảo tính toàn vẹn dữ liệu
    public void addOrder(User user, List<Item> cart, double totalAmount) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = new DBContext().getConnection();
            conn.setAutoCommit(false); // Bắt đầu Transaction (Tắt tự động lưu)

            // 1. Insert vào bảng Orders
            String sqlOrder = "INSERT INTO Orders(UserID, OrderDate, TotalAmount, Status) VALUES (?, GETDATE(), ?, 'Processing')";
            // Cần lấy lại ID của Order vừa tạo
            ps = conn.prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS); 
            ps.setInt(1, user.getId());
            ps.setDouble(2, totalAmount);
            ps.executeUpdate();

            // Lấy OrderID vừa sinh ra
            rs = ps.getGeneratedKeys();
            int orderId = 0;
            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            // 2. Insert từng món vào bảng OrderDetails
            String sqlDetail = "INSERT INTO OrderDetails(OrderID, ProductID, Quantity, Price) VALUES (?, ?, ?, ?)";
            ps = conn.prepareStatement(sqlDetail);
            
            for (Item item : cart) {
                ps.setInt(1, orderId);
                ps.setInt(2, item.getProduct().getId());
                ps.setInt(3, item.getQuantity());
                ps.setDouble(4, item.getPrice());
                ps.addBatch(); // Gom lệnh lại chạy 1 lần cho nhanh
            }
            ps.executeBatch();

            // 3. Nếu mọi thứ OK thì commit
            conn.commit();
            
        } catch (Exception e) {
            e.printStackTrace();
            try {
                if (conn != null) conn.rollback(); // Nếu lỗi thì hoàn tác
            } catch (SQLException ex) { ex.printStackTrace(); }
        } finally {
            // Đóng kết nối
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}