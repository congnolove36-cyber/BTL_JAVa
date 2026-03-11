package baitaplon;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object cho bảng ChuSoHuu
 * Thực hiện các thao tác CRUD với database
 */
public class ChuSoHuuDAO {
    
    /**
     * Thêm chủ sở hữu mới vào database
     */
    public boolean themChuSoHuu(ChuSoHuu chuSoHuu) {
        String sql = "INSERT INTO chusohuu (maChuSoHuu, hoTen, soDienThoai, diaChi, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, chuSoHuu.getMaChuSoHuu());
            pstmt.setString(2, chuSoHuu.getHoTen());
            pstmt.setString(3, chuSoHuu.getSoDienThoai());
            pstmt.setString(4, chuSoHuu.getDiaChi());
            pstmt.setString(5, chuSoHuu.getEmail());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm chủ sở hữu: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Cập nhật thông tin chủ sở hữu
     */
    public boolean capNhatChuSoHuu(ChuSoHuu chuSoHuu) {
        String sql = "UPDATE chusohuu SET hoTen=?, soDienThoai=?, diaChi=?, email=? WHERE maChuSoHuu=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, chuSoHuu.getHoTen());
            pstmt.setString(2, chuSoHuu.getSoDienThoai());
            pstmt.setString(3, chuSoHuu.getDiaChi());
            pstmt.setString(4, chuSoHuu.getEmail());
            pstmt.setString(5, chuSoHuu.getMaChuSoHuu());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật chủ sở hữu: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Xóa chủ sở hữu khỏi database
     */
    public boolean xoaChuSoHuu(String maChuSoHuu) {
        String sql = "DELETE FROM chusohuu WHERE maChuSoHuu=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maChuSoHuu);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa chủ sở hữu: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Tìm kiếm chủ sở hữu theo mã
     */
    public ChuSoHuu timChuSoHuu(String maChuSoHuu) {
        String sql = "SELECT * FROM chusohuu WHERE maChuSoHuu=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maChuSoHuu);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new ChuSoHuu(
                    rs.getString("maChuSoHuu"),
                    rs.getString("hoTen"),
                    rs.getString("soDienThoai"),
                    rs.getString("diaChi"),
                    rs.getString("email")
                );
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm chủ sở hữu: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Lấy danh sách tất cả chủ sở hữu
     */
    public List<ChuSoHuu> layDanhSachChuSoHuu() {
        List<ChuSoHuu> danhSach = new ArrayList<>();
        String sql = "SELECT * FROM chusohuu";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                ChuSoHuu csh = new ChuSoHuu(
                    rs.getString("maChuSoHuu"),
                    rs.getString("hoTen"),
                    rs.getString("soDienThoai"),
                    rs.getString("diaChi"),
                    rs.getString("email")
                );
                danhSach.add(csh);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách chủ sở hữu: " + e.getMessage());
        }
        return danhSach;
    }
}
