package entity;

public class User {
    private int id;
    private String username;
    private String password;
    private String fullName;
    private int role; // 1: Admin, 0: User

    public User() {}
    public User(int id, String username, String password, String fullName, int role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
    }
    // Getter & Setter (Bạn tự generate nhé: Alt+Insert trong IntelliJ/Netbeans)
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getFullName() { return fullName; }
    public int getRole() { return role; }
}