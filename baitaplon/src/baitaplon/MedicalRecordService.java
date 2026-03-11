package baitaplon;

import java.util.ArrayList;
import java.util.List;

public class MedicalRecordService {
    private List<HoSoKhamBenh> danhSachHoSo;
    
    public MedicalRecordService() {
        danhSachHoSo = new ArrayList<>();
    }
    
    public void themHoSo(HoSoKhamBenh hoSo) {
        danhSachHoSo.add(hoSo);
    }
    
    public List<HoSoKhamBenh> layDanhSach() {
        return danhSachHoSo;
    }
    
    public List<HoSoKhamBenh> layHoSoTheoThuCung(String maThuCung) {
        List<HoSoKhamBenh> ketQua = new ArrayList<>();
        for (HoSoKhamBenh hs : danhSachHoSo) {
            if (hs.getMaThuCung().equals(maThuCung)) {
                ketQua.add(hs);
            }
        }
        return ketQua;
    }
}
