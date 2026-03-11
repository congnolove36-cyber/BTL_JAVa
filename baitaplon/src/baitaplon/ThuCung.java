package baitaplon;

public class ThuCung {
    private String maThuCung;
    private String tenThuCung;
    private String loai;
    private int tuoi;
    private String gioiTinh;
    private String maChuSoHuu;
    
    public ThuCung() {}
    
    public ThuCung(String maThuCung, String tenThuCung, String loai, int tuoi, String gioiTinh, String maChuSoHuu) {
        this.maThuCung = maThuCung;
        this.tenThuCung = tenThuCung;
        this.loai = loai;
        this.tuoi = tuoi;
        this.gioiTinh = gioiTinh;
        this.maChuSoHuu = maChuSoHuu;
    }
    
    public String getMaThuCung() { return maThuCung; }
    public void setMaThuCung(String maThuCung) { this.maThuCung = maThuCung; }
    
    public String getTenThuCung() { return tenThuCung; }
    public void setTenThuCung(String tenThuCung) { this.tenThuCung = tenThuCung; }
    
    public String getLoai() { return loai; }
    public void setLoai(String loai) { this.loai = loai; }
    
    public int getTuoi() { return tuoi; }
    public void setTuoi(int tuoi) { this.tuoi = tuoi; }
    
    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }
    
    public String getMaChuSoHuu() { return maChuSoHuu; }
    public void setMaChuSoHuu(String maChuSoHuu) { this.maChuSoHuu = maChuSoHuu; }
    
    @Override
    public String toString() {
        return "ThuCung{" + "maThuCung=" + maThuCung + ", tenThuCung=" + tenThuCung + 
               ", loai=" + loai + ", tuoi=" + tuoi + ", gioiTinh=" + gioiTinh + "}";
    }
}
