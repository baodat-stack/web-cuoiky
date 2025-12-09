package context;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBContext {
    public Connection getConnection() throws Exception {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=FoodShopDB;encrypt=true;trustServerCertificate=true;";
        String user = "sa"; // Thay bằng user SQL của bạn
        String pass = "123456"; // Thay bằng pass SQL của bạn
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(url, user, pass);
    }
}