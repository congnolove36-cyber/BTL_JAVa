package baitaplon;

import java.util.ArrayList;
import java.util.List;

public class AppointmentService {
    private List<LichHen> danhSachLichHen;
    
    public AppointmentService() {
        danhSachLichHen = new ArrayList<>();
    }
    
    public void datLichKham(LichHen lichHen) {
        danhSachLichHen.add(lichHen);
    }
    
    public List<LichHen> layDanhSach() {
        return danhSachLichHen;
    }
    
    public LichHen timTheoMa(String ma) {
        for (LichHen lh : danhSachLichHen) {
            if (lh.getMaLichHen().equals(ma)) {
                return lh;
            }
        }
        return null;
    }
}
