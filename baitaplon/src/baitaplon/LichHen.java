package baitaplon;

import java.time.LocalDateTime;

public class LichHen {
    private String maLichHen;
    private String maThuCung;
    private LocalDateTime ngayGioHen;
    private String lyDoKham;
    private String trangThai;
    
    public LichHen() {}
    
    public LichHen(String maLichHen, String maThuCung, LocalDateTime ngayGioHen, String lyDoKham, String trangThai) {
        this.maLichHen = maLichHen;
        this.maThuCung = maThuCung;
        this.ngayGioHen = ngayGioHen;
        this.lyDoKham = lyDoKham;
        this.trangThai = trangThai;
    }
    
    public String getMaLichHen() { return maLichHen; }
    public void setMaLichHen(String maLichHen) { this.maLichHen = maLichHen; }
    
    public String getMaThuCung() { return maThuCung; }
    public void setMaThuCung(String maThuCung) { this.maThuCung = maThuCung; }
    
    public LocalDateTime getNgayGioHen() { return ngayGioHen; }
    public void setNgayGioHen(LocalDateTime ngayGioHen) { this.ngayGioHen = ngayGioHen; }
    
    public String getLyDoKham() { return lyDoKham; }
    public void setLyDoKham(String lyDoKham) { this.lyDoKham = lyDoKham; }
    
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}
