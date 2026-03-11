package baitaplon;

public class ChuSoHuu {
    private String maChuSoHuu;
    private String hoTen;
    private String soDienThoai;
    private String diaChi;
    private String email;
    
    public ChuSoHuu() {}
    
    public ChuSoHuu(String maChuSoHuu, String hoTen, String soDienThoai, String diaChi, String email) {
        this.maChuSoHuu = maChuSoHuu;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.diaChi = diaChi;
        this.email = email;
    }
    
    public String getMaChuSoHuu() { return maChuSoHuu; }
    public void setMaChuSoHuu(String maChuSoHuu) { this.maChuSoHuu = maChuSoHuu; }
    
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    
    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    
    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    @Override
    public String toString() {
        return "ChuSoHuu{" + "maChuSoHuu=" + maChuSoHuu + ", hoTen=" + hoTen + 
               ", soDienThoai=" + soDienThoai + ", diaChi=" + diaChi + "}";
    }
}
