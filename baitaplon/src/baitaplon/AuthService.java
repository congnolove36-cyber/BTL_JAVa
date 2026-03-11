package baitaplon;

import java.util.ArrayList;
import java.util.List;

public class AuthService {
    private List<User> danhSachUser;
    private User currentUser;
    
    public AuthService() {
        danhSachUser = new ArrayList<>();
        // Tạo tài khoản mặc định
        danhSachUser.add(new User("admin", "admin123", "Quản trị viên", "admin@vet.com"));
    }
    
    public boolean dangKy(String username, String password, String hoTen, String email) {
        // Kiểm tra username đã tồn tại chưa
        for (User user : danhSachUser) {
            if (user.getUsername().equals(username)) {
                return false; // Username đã tồn tại
            }
        }
        
        User newUser = new User(username, password, hoTen, email);
        danhSachUser.add(newUser);
        return true;
    }
    
    public boolean dangNhap(String username, String password) {
        for (User user : danhSachUser) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user;
                return true;
            }
        }
        return false;
    }
    
    public void dangXuat() {
        currentUser = null;
    }
    
    public User getCurrentUser() {
        return currentUser;
    }
    
    public boolean isLoggedIn() {
        return currentUser != null;
    }
}
