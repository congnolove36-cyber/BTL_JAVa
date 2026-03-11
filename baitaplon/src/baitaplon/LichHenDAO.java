package baitaplon;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object cho bảng LichHen
 * Thực hiện các thao tác CRUD với database
 */
public class LichHenDAO {
    
    /**
     * Thêm lịch hẹn mới vào database
     */
    public boolean themLichHen(LichHen lichHen) {
        String sql = "INSERT INTO lichhen (maLichHen, maThuCung, ngayGioHen, lyDoKham, trangThai) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, lichHen.getMaLichHen());
            pstmt.setString(2, lichHen.getMaThuCung());
            pstmt.setTimestamp(3, Timestamp.valueOf(lichHen.getNgayGioHen()));
            pstmt.setString(4, lichHen.getLyDoKham());
            pstmt.setString(5, lichHen.getTrangThai());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm lịch hẹn: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Xóa lịch hẹn khỏi database
     */
    public boolean xoaLichHen(String maLichHen) {
        String sql = "DELETE FROM lichhen WHERE maLichHen=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maLichHen);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa lịch hẹn: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Lấy danh sách tất cả lịch hẹn
     */
    public List<LichHen> layDanhSachLichHen() {
        List<LichHen> danhSach = new ArrayList<>();
        String sql = "SELECT * FROM lichhen ORDER BY ngayGioHen DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                LichHen lh = new LichHen(
                    rs.getString("maLichHen"),
                    rs.getString("maThuCung"),
                    rs.getTimestamp("ngayGioHen").toLocalDateTime(),
                    rs.getString("lyDoKham"),
                    rs.getString("trangThai")
                );
                danhSach.add(lh);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách lịch hẹn: " + e.getMessage());
        }
        return danhSach;
    }
}
