package baitaplon;

import java.util.HashMap;
import java.util.Map;

/**
 * Service thống kê nâng cao
 */
public class ThongKeService {
    private QuanLyThuCung quanLy;
    private HoSoKhamBenhDAO hoSoDAO;
    
    public ThongKeService(QuanLyThuCung quanLy) {
        this.quanLy = quanLy;
        this.hoSoDAO = new HoSoKhamBenhDAO();
    }
    
    /**
     * Thống kê số lượng thú cưng theo loại
     */
    public Map<String, Integer> thongKeTheoLoai() {
        Map<String, Integer> thongKe = new HashMap<>();
        
        for (ThuCung tc : quanLy.getDanhSachThuCung()) {
            String loai = tc.getLoai();
            thongKe.put(loai, thongKe.getOrDefault(loai, 0) + 1);
        }
        
        return thongKe;
    }
    
    /**
     * Thống kê số lượng lịch hẹn theo trạng thái
     */
    public Map<String, Integer> thongKeLichHenTheoTrangThai() {
        Map<String, Integer> thongKe = new HashMap<>();
        
        for (LichHen lh : quanLy.getDanhSachLichHen()) {
            String trangThai = lh.getTrangThai();
            thongKe.put(trangThai, thongKe.getOrDefault(trangThai, 0) + 1);
        }
        
        return thongKe;
    }
    
    /**
     * Tính tổng doanh thu
     */
    public double tinhTongDoanhThu() {
        return hoSoDAO.tinhTongChiPhi();
    }
    
    /**
     * Đếm số thú cưng theo độ tuổi
     */
    public Map<String, Integer> thongKeTheoDoTuoi() {
        Map<String, Integer> thongKe = new HashMap<>();
        thongKe.put("Dưới 1 tuổi", 0);
        thongKe.put("1-3 tuổi", 0);
        thongKe.put("3-5 tuổi", 0);
        thongKe.put("Trên 5 tuổi", 0);
        
        for (ThuCung tc : quanLy.getDanhSachThuCung()) {
            int tuoi = tc.getTuoi();
            if (tuoi < 1) {
                thongKe.put("Dưới 1 tuổi", thongKe.get("Dưới 1 tuổi") + 1);
            } else if (tuoi <= 3) {
                thongKe.put("1-3 tuổi", thongKe.get("1-3 tuổi") + 1);
            } else if (tuoi <= 5) {
                thongKe.put("3-5 tuổi", thongKe.get("3-5 tuổi") + 1);
            } else {
                thongKe.put("Trên 5 tuổi", thongKe.get("Trên 5 tuổi") + 1);
            }
        }
        
        return thongKe;
    }
    
    /**
     * Tìm chủ sở hữu có nhiều thú cưng nhất
     */
    public String timChuSoHuuNhieuThuCungNhat() {
        Map<String, Integer> demThuCung = new HashMap<>();
        
        for (ThuCung tc : quanLy.getDanhSachThuCung()) {
            String maChu = tc.getMaChuSoHuu();
            demThuCung.put(maChu, demThuCung.getOrDefault(maChu, 0) + 1);
        }
        
        String chuNhieuNhat = "";
        int maxSoLuong = 0;
        
        for (Map.Entry<String, Integer> entry : demThuCung.entrySet()) {
            if (entry.getValue() > maxSoLuong) {
                maxSoLuong = entry.getValue();
                chuNhieuNhat = entry.getKey();
            }
        }
        
        return chuNhieuNhat + " (" + maxSoLuong + " thú cưng)";
    }
}
