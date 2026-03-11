package baitaplon;

public class HoSoKhamBenh {
    private String maHoSo;
    private String maThuCung;
    private String ngayKham;
    private String chuanDoan;
    private String dieuTri;
    private String thuoc;
    private double chiPhi;
    
    public HoSoKhamBenh() {}
    
    public HoSoKhamBenh(String maHoSo, String maThuCung, String ngayKham, String chuanDoan, String dieuTri, String thuoc, double chiPhi) {
        this.maHoSo = maHoSo;
        this.maThuCung = maThuCung;
        this.ngayKham = ngayKham;
        this.chuanDoan = chuanDoan;
        this.dieuTri = dieuTri;
        this.thuoc = thuoc;
        this.chiPhi = chiPhi;
    }
    
    public String getMaHoSo() { return maHoSo; }
    public void setMaHoSo(String maHoSo) { this.maHoSo = maHoSo; }
    
    public String getMaThuCung() { return maThuCung; }
    public void setMaThuCung(String maThuCung) { this.maThuCung = maThuCung; }
    
    public String getNgayKham() { return ngayKham; }
    public void setNgayKham(String ngayKham) { this.ngayKham = ngayKham; }
    
    public String getChuanDoan() { return chuanDoan; }
    public void setChuanDoan(String chuanDoan) { this.chuanDoan = chuanDoan; }
    
    public String getDieuTri() { return dieuTri; }
    public void setDieuTri(String dieuTri) { this.dieuTri = dieuTri; }
    
    public String getThuoc() { return thuoc; }
    public void setThuoc(String thuoc) { this.thuoc = thuoc; }
    
    public double getChiPhi() { return chiPhi; }
    public void setChiPhi(double chiPhi) { this.chiPhi = chiPhi; }
    
    @Override
    public String toString() {
        return String.format("%-10s %-10s %-12s %-20s %-20s %-15s %,.0f VND", 
            maHoSo, maThuCung, ngayKham, chuanDoan, dieuTri, thuoc, chiPhi);
    }
}
