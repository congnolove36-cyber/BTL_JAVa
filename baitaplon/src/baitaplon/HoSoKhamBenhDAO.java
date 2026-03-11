package baitaplon;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO cho Hồ sơ khám bệnh
 */
public class HoSoKhamBenhDAO {
    
    public boolean themHoSo(HoSoKhamBenh hoSo) {
        String sql = "INSERT INTO hosokhambenh (maHoSo, maThuCung, ngayKham, chuanDoan, dieuTri, thuoc, chiPhi, ghiChu) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, hoSo.getMaHoSo());
            pstmt.setString(2, hoSo.getMaThuCung());
            pstmt.setString(3, hoSo.getNgayKham());
            pstmt.setString(4, hoSo.getChuanDoan());
            pstmt.setString(5, hoSo.getDieuTri());
            pstmt.setString(6, hoSo.getThuoc());
            pstmt.setDouble(7, hoSo.getChiPhi());
            pstmt.setString(8, "");
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm hồ sơ: " + e.getMessage());
            return false;
        }
    }
    
    public List<HoSoKhamBenh> layDanhSach() {
        List<HoSoKhamBenh> danhSach = new ArrayList<>();
        String sql = "SELECT * FROM hosokhambenh ORDER BY ngayKham DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                HoSoKhamBenh hs = new HoSoKhamBenh(
                    rs.getString("maHoSo"),
                    rs.getString("maThuCung"),
                    rs.getString("ngayKham"),
                    rs.getString("chuanDoan"),
                    rs.getString("dieuTri"),
                    rs.getString("thuoc"),
                    rs.getDouble("chiPhi")
                );
                danhSach.add(hs);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
        return danhSach;
    }
    
    public List<HoSoKhamBenh> layHoSoTheoThuCung(String maThuCung) {
        List<HoSoKhamBenh> danhSach = new ArrayList<>();
        String sql = "SELECT * FROM hosokhambenh WHERE maThuCung=? ORDER BY ngayKham DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maThuCung);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                HoSoKhamBenh hs = new HoSoKhamBenh(
                    rs.getString("maHoSo"),
                    rs.getString("maThuCung"),
                    rs.getString("ngayKham"),
                    rs.getString("chuanDoan"),
                    rs.getString("dieuTri"),
                    rs.getString("thuoc"),
                    rs.getDouble("chiPhi")
                );
                danhSach.add(hs);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
        return danhSach;
    }
    
    public boolean xoaHoSo(String maHoSo) {
        String sql = "DELETE FROM hosokhambenh WHERE maHoSo=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maHoSo);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
            return false;
        }
    }
    
    public double tinhTongChiPhi() {
        String sql = "SELECT SUM(chiPhi) as tong FROM hosokhambenh";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getDouble("tong");
            }
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
        return 0;
    }
}
