package baitaplon.console;

public class PetConsole {
    private String maThuCung;
    private String tenThuCung;
    private String loai;
    private int tuoi;
    private String gioiTinh;
    private String maChuNuoi;
    
    public PetConsole() {}
    
    public PetConsole(String maThuCung, String tenThuCung, String loai, int tuoi, String gioiTinh, String maChuNuoi) {
        this.maThuCung = maThuCung;
        this.tenThuCung = tenThuCung;
        this.loai = loai;
        this.tuoi = tuoi;
        this.gioiTinh = gioiTinh;
        this.maChuNuoi = maChuNuoi;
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
    
    public String getMaChuNuoi() { return maChuNuoi; }
    public void setMaChuNuoi(String maChuNuoi) { this.maChuNuoi = maChuNuoi; }
    
    public void hienThiThongTin() {
        System.out.println("=== THÔNG TIN THÚ CƯNG ===");
        System.out.println("Mã: " + maThuCung);
        System.out.println("Tên: " + tenThuCung);
        System.out.println("Loại: " + loai);
        System.out.println("Tuổi: " + tuoi);
        System.out.println("Giới tính: " + gioiTinh);
        System.out.println("Mã chủ nuôi: " + maChuNuoi);
        System.out.println("==========================");
    }
}
