package dao;

import context.DBContext;
import entity.Product; // Bạn tự tạo class Entity Product (id, name, price...) nhé
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        String query = "SELECT * FROM Products";
        try {
            conn = new DBContext().getConnection();
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(
                    rs.getInt("ProductID"),
                    rs.getString("ProductName"),
                    rs.getString("ImageURL"),
                    rs.getDouble("Price"),
                    rs.getString("Description")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}