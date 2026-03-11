package baitaplon;

import java.sql.Connection;

/**
 * Class test kết nối database
 * Chạy file này để kiểm tra kết nối MySQL có thành công không
 */
public class TestConnection {
    
    public static void main(String[] args) {
        System.out.println("=== KIỂM TRA KẾT NỐI DATABASE ===\n");
        
        // Test kết nối
        Connection conn = DatabaseConnection.getConnection();
        
        if (conn != null) {
            System.out.println("✓ Kết nối database THÀNH CÔNG!");
            System.out.println("✓ Bạn có thể chạy ứng dụng chính.");
            System.out.println("\nHướng dẫn:");
            System.out.println("1. Đóng cửa sổ này");
            System.out.println("2. Chạy file Baitaplon.java để mở giao diện chính");
        } else {
            System.err.println("✗ Kết nối database THẤT BẠI!");
            System.err.println("\nKiểm tra lại:");
            System.err.println("1. MySQL Server đã chạy chưa? (XAMPP hoặc MySQL)");
            System.err.println("2. Database 'quanlythucung' đã được tạo chưa?");
            System.err.println("3. Username/Password trong DatabaseConnection.java có đúng không?");
            System.err.println("   - Mặc định: user='root', password=''");
            System.err.println("4. MySQL Connector đã được thêm vào Libraries chưa?");
        }
        
        // Đóng kết nối
        DatabaseConnection.closeConnection();
        
        System.out.println("\n=== KẾT THÚC KIỂM TRA ===");
    }
}
