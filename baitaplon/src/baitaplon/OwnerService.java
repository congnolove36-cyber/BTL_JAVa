package baitaplon;

import java.util.ArrayList;
import java.util.List;

public class OwnerService {
    private List<ChuSoHuu> danhSachChuSoHuu;
    
    public OwnerService() {
        danhSachChuSoHuu = new ArrayList<>();
        // Dữ liệu mẫu
        danhSachChuSoHuu.add(new ChuSoHuu("CN001", "Nguyễn Văn An", "0901234567", "123 Lê Lợi, Q1", "an@email.com"));
        danhSachChuSoHuu.add(new ChuSoHuu("CN002", "Trần Thị Bình", "0912345678", "456 Nguyễn Huệ, Q1", "binh@email.com"));
    }
    
    public void themChuSoHuu(ChuSoHuu chuSoHuu) {
        danhSachChuSoHuu.add(chuSoHuu);
    }
    
    public List<ChuSoHuu> layDanhSach() {
        return danhSachChuSoHuu;
    }
    
    public ChuSoHuu timTheoMa(String ma) {
        for (ChuSoHuu csh : danhSachChuSoHuu) {
            if (csh.getMaChuSoHuu().equals(ma)) {
                return csh;
            }
        }
        return null;
    }
}
