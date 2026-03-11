package baitaplon.console;

public class OwnerConsole {
    private String maChuNuoi;
    private String hoTen;
    private String soDienThoai;
    private String diaChi;
    private String email;
    
    public OwnerConsole() {}
    
    public OwnerConsole(String maChuNuoi, String hoTen, String soDienThoai, String diaChi, String email) {
        this.maChuNuoi = maChuNuoi;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.diaChi = diaChi;
        this.email = email;
    }
    
    public String getMaChuNuoi() { return maChuNuoi; }
    public void setMaChuNuoi(String maChuNuoi) { this.maChuNuoi = maChuNuoi; }
    
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    
    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    
    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public void hienThiThongTin() {
        System.out.println("=== THÔNG TIN CHỦ NUÔI ===");
        System.out.println("Mã: " + maChuNuoi);
        System.out.println("Họ tên: " + hoTen);
        System.out.println("SĐT: " + soDienThoai);
        System.out.println("Địa chỉ: " + diaChi);
        System.out.println("Email: " + email);
        System.out.println("===========================");
    }
}
