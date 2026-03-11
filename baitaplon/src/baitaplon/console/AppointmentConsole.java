package baitaplon.console;

public class AppointmentConsole {
    private String maLichKham;
    private String maThuCung;
    private String ngayKham;
    private String gioKham;
    private String lyDo;
    private String trangThai;
    
    public AppointmentConsole() {}
    
    public AppointmentConsole(String maLichKham, String maThuCung, String ngayKham, String gioKham, String lyDo, String trangThai) {
        this.maLichKham = maLichKham;
        this.maThuCung = maThuCung;
        this.ngayKham = ngayKham;
        this.gioKham = gioKham;
        this.lyDo = lyDo;
        this.trangThai = trangThai;
    }
    
    public String getMaLichKham() { return maLichKham; }
    public void setMaLichKham(String maLichKham) { this.maLichKham = maLichKham; }
    
    public String getMaThuCung() { return maThuCung; }
    public void setMaThuCung(String maThuCung) { this.maThuCung = maThuCung; }
    
    public String getNgayKham() { return ngayKham; }
    public void setNgayKham(String ngayKham) { this.ngayKham = ngayKham; }
    
    public String getGioKham() { return gioKham; }
    public void setGioKham(String gioKham) { this.gioKham = gioKham; }
    
    public String getLyDo() { return lyDo; }
    public void setLyDo(String lyDo) { this.lyDo = lyDo; }
    
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    
    public void hienThiThongTin() {
        System.out.println("=== LỊCH KHÁM ===");
        System.out.println("Mã: " + maLichKham);
        System.out.println("Mã thú cưng: " + maThuCung);
        System.out.println("Ngày: " + ngayKham);
        System.out.println("Giờ: " + gioKham);
        System.out.println("Lý do: " + lyDo);
        System.out.println("Trạng thái: " + trangThai);
        System.out.println("==================");
    }
}
