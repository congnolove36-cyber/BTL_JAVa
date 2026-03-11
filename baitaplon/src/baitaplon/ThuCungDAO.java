package baitaplon;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object cho bảng ThuCung
 * Thực hiện các thao tác CRUD với database
 */
public class ThuCungDAO {
    
    /**
     * Thêm thú cưng mới vào database
     * @param thuCung đối tượng ThuCung cần thêm
     * @return true nếu thành công, false nếu thất bại
     */
    public boolean themThuCung(ThuCung thuCung) {
        String sql = "INSERT INTO thucung (maThuCung, tenThuCung, loai, tuoi, gioiTinh, maChuSoHuu) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, thuCung.getMaThuCung());
            pstmt.setString(2, thuCung.getTenThuCung());
            pstmt.setString(3, thuCung.getLoai());
            pstmt.setInt(4, thuCung.getTuoi());
            pstmt.setString(5, thuCung.getGioiTinh());
            pstmt.setString(6, thuCung.getMaChuSoHuu());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm thú cưng: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Cập nhật thông tin thú cưng
     * @param thuCung đối tượng ThuCung cần cập nhật
     * @return true nếu thành công, false nếu thất bại
     */
    public boolean capNhatThuCung(ThuCung thuCung) {
        String sql = "UPDATE thucung SET tenThuCung=?, loai=?, tuoi=?, gioiTinh=?, maChuSoHuu=? WHERE maThuCung=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, thuCung.getTenThuCung());
            pstmt.setString(2, thuCung.getLoai());
            pstmt.setInt(3, thuCung.getTuoi());
            pstmt.setString(4, thuCung.getGioiTinh());
            pstmt.setString(5, thuCung.getMaChuSoHuu());
            pstmt.setString(6, thuCung.getMaThuCung());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật thú cưng: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Xóa thú cưng khỏi database
     * @param maThuCung mã thú cưng cần xóa
     * @return true nếu thành công, false nếu thất bại
     */
    public boolean xoaThuCung(String maThuCung) {
        String sql = "DELETE FROM thucung WHERE maThuCung=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maThuCung);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa thú cưng: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Tìm kiếm thú cưng theo mã
     * @param maThuCung mã thú cưng cần tìm
     * @return đối tượng ThuCung hoặc null nếu không tìm thấy
     */
    public ThuCung timThuCung(String maThuCung) {
        String sql = "SELECT * FROM thucung WHERE maThuCung=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maThuCung);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new ThuCung(
                    rs.getString("maThuCung"),
                    rs.getString("tenThuCung"),
                    rs.getString("loai"),
                    rs.getInt("tuoi"),
                    rs.getString("gioiTinh"),
                    rs.getString("maChuSoHuu")
                );
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm thú cưng: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Lấy danh sách tất cả thú cưng
     * @return List chứa các đối tượng ThuCung
     */
    public List<ThuCung> layDanhSachThuCung() {
        List<ThuCung> danhSach = new ArrayList<>();
        String sql = "SELECT * FROM thucung";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                ThuCung tc = new ThuCung(
                    rs.getString("maThuCung"),
                    rs.getString("tenThuCung"),
                    rs.getString("loai"),
                    rs.getInt("tuoi"),
                    rs.getString("gioiTinh"),
                    rs.getString("maChuSoHuu")
                );
                danhSach.add(tc);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách thú cưng: " + e.getMessage());
        }
        return danhSach;
    }
}
