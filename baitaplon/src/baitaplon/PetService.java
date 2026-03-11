package baitaplon;

import java.util.ArrayList;
import java.util.List;

public class PetService {
    private List<ThuCung> danhSachThuCung;
    
    public PetService() {
        danhSachThuCung = new ArrayList<>();
        // Dữ liệu mẫu
        danhSachThuCung.add(new ThuCung("TC001", "Milu", "Chó", 3, "Đực", "CN001"));
        danhSachThuCung.add(new ThuCung("TC002", "Kitty", "Mèo", 2, "Cái", "CN001"));
    }
    
    public void themThuCung(ThuCung thuCung) {
        danhSachThuCung.add(thuCung);
    }
    
    public List<ThuCung> layDanhSach() {
        return danhSachThuCung;
    }
    
    public ThuCung timTheoMa(String ma) {
        for (ThuCung tc : danhSachThuCung) {
            if (tc.getMaThuCung().equals(ma)) {
                return tc;
            }
        }
        return null;
    }
    
    public List<ThuCung> timTheoTen(String ten) {
        List<ThuCung> ketQua = new ArrayList<>();
        for (ThuCung tc : danhSachThuCung) {
            if (tc.getTenThuCung().toLowerCase().contains(ten.toLowerCase())) {
                ketQua.add(tc);
            }
        }
        return ketQua;
    }
    
    public boolean capNhat(String ma, ThuCung thuCungMoi) {
        for (int i = 0; i < danhSachThuCung.size(); i++) {
            if (danhSachThuCung.get(i).getMaThuCung().equals(ma)) {
                danhSachThuCung.set(i, thuCungMoi);
                return true;
            }
        }
        return false;
    }
    
    public boolean xoa(String ma) {
        return danhSachThuCung.removeIf(tc -> tc.getMaThuCung().equals(ma));
    }
    
    public int demTongSo() {
        return danhSachThuCung.size();
    }
    
    public int demTheoLoai(String loai) {
        int count = 0;
        for (ThuCung tc : danhSachThuCung) {
            if (tc.getLoai().equalsIgnoreCase(loai)) {
                count++;
            }
        }
        return count;
    }
}
