package baitaplon.console;

import java.util.ArrayList;
import java.util.List;

public class AuthService {
    private List<User> danhSachUser;
    private User userDangNhap;
    
    public AuthService() {
        danhSachUser = new ArrayList<>();
        // Tạo tài khoản mặc định
        danhSachUser.add(new User("admin", "admin123", "Quản trị viên", "admin@vet.com"));
    }
    
    public boolean dangKy(String username, String password, String hoTen, String email) {
        // Kiểm tra username đã tồn tại
        for (User user : danhSachUser) {
            if (user.getUsername().equals(username)) {
                return false;
            }
        }
        
        User userMoi = new User(username, password, hoTen, email);
        danhSachUser.add(userMoi);
        return true;
    }
    
    public boolean dangNhap(String username, String password) {
        for (User user : danhSachUser) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                userDangNhap = user;
                return true;
            }
        }
        return false;
    }
    
    public void dangXuat() {
        userDangNhap = null;
    }
    
    public User getUserDangNhap() {
        return userDangNhap;
    }
    
    public boolean kiemTraDangNhap() {
        return userDangNhap != null;
    }
}
