package entity;

public class Product {
    // Các thuộc tính tương ứng với cột trong Database
    private int id;             // Tương ứng cột ProductID
    private String name;        // Tương ứng cột ProductName
    private String image;       // Tương ứng cột ImageURL
    private double price;       // Tương ứng cột Price
    private String description; // Tương ứng cột Description
    private int categoryId;     // Tương ứng cột CategoryID

    // 1. Constructor rỗng (Bắt buộc phải có để tuân thủ chuẩn JavaBean)
    public Product() {
    }

    // 2. Constructor đầy đủ tham số (Dùng để tạo đối tượng nhanh khi lấy từ DB lên)
    public Product(int id, String name, String image, double price, String description, int categoryId) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.price = price;
        this.description = description;
        this.categoryId = categoryId;
    }
    
    // Constructor rút gọn (Nếu bạn chỉ muốn hiển thị bên ngoài mà chưa cần category)
    public Product(int id, String name, String image, double price, String description) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.price = price;
        this.description = description;
    }

    // 3. Getter và Setter (Để truy xuất dữ liệu từ các class khác hoặc JSP)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    // 4. Hàm toString (Dùng để test, in log ra màn hình console xem dữ liệu đúng không)
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}