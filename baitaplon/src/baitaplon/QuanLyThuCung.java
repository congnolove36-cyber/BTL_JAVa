package baitaplon;

import java.util.List;

/**
 * Class quản lý nghiệp vụ chính của hệ thống
 * Sử dụng các DAO để tương tác với database
 */
public class QuanLyThuCung {
    private ThuCungDAO thuCungDAO;
    private ChuSoHuuDAO chuSoHuuDAO;
    private LichHenDAO lichHenDAO;
    
    public QuanLyThuCung() {
        thuCungDAO = new ThuCungDAO();
        chuSoHuuDAO = new ChuSoHuuDAO();
        lichHenDAO = new LichHenDAO();
    }
    
    // Quản lý thú cưng
    public boolean themThuCung(ThuCung thuCung) {
        return thuCungDAO.themThuCung(thuCung);
    }
    
    public boolean xoaThuCung(String maThuCung) {
        return thuCungDAO.xoaThuCung(maThuCung);
    }
    
    public boolean capNhatThuCung(ThuCung thuCung) {
        return thuCungDAO.capNhatThuCung(thuCung);
    }
    
    public ThuCung timThuCung(String maThuCung) {
        return thuCungDAO.timThuCung(maThuCung);
    }
    
    public List<ThuCung> getDanhSachThuCung() {
        return thuCungDAO.layDanhSachThuCung();
    }
    
    // Quản lý chủ sở hữu
    public boolean themChuSoHuu(ChuSoHuu chuSoHuu) {
        return chuSoHuuDAO.themChuSoHuu(chuSoHuu);
    }
    
    public boolean xoaChuSoHuu(String maChuSoHuu) {
        return chuSoHuuDAO.xoaChuSoHuu(maChuSoHuu);
    }
    
    public boolean capNhatChuSoHuu(ChuSoHuu chuSoHuu) {
        return chuSoHuuDAO.capNhatChuSoHuu(chuSoHuu);
    }
    
    public ChuSoHuu timChuSoHuu(String maChuSoHuu) {
        return chuSoHuuDAO.timChuSoHuu(maChuSoHuu);
    }
    
    public List<ChuSoHuu> getDanhSachChuSoHuu() {
        return chuSoHuuDAO.layDanhSachChuSoHuu();
    }
    
    // Quản lý lịch hẹn
    public boolean themLichHen(LichHen lichHen) {
        return lichHenDAO.themLichHen(lichHen);
    }
    
    public boolean xoaLichHen(String maLichHen) {
        return lichHenDAO.xoaLichHen(maLichHen);
    }
    
    public List<LichHen> getDanhSachLichHen() {
        return lichHenDAO.layDanhSachLichHen();
    }
}
