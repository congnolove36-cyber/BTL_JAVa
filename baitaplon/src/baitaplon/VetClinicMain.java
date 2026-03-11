package baitaplon;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class VetClinicMain {
    private static Scanner scanner = new Scanner(System.in);
    private static AuthService authService = new AuthService();
    private static PetService petService = new PetService();
    private static OwnerService ownerService = new OwnerService();
    private static AppointmentService appointmentService = new AppointmentService();
    private static MedicalRecordService medicalRecordService = new MedicalRecordService();
    
    public static void main(String[] args) {
        while (true) {
            if (!authService.isLoggedIn()) {
                menuDangNhap();
            } else {
                menuChinh();
            }
        }
    }
    
    private static void menuDangNhap() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   VET CLINIC MANAGEMENT SYSTEM         ║");
        System.out.println("║   Hệ Thống Quản Lý Phòng Khám Thú Y    ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Đăng nhập");
        System.out.println("2. Đăng ký tài khoản");
        System.out.println("0. Thoát");
        System.out.print("Chọn: ");
        
        int chon = scanner.nextInt();
        scanner.nextLine();
        
        switch (chon) {
            case 1:
                dangNhap();
                break;
            case 2:
                dangKy();
                break;
            case 0:
                System.out.println("Tạm biệt!");
                System.exit(0);
            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
    }
    
    private static void dangNhap() {
        System.out.println("\n=== ĐĂNG NHẬP ===");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        if (authService.dangNhap(username, password)) {
            System.out.println("✓ Đăng nhập thành công!");
            System.out.println("Xin chào, " + authService.getCurrentUser().getHoTen());
        } else {
            System.out.println("✗ Sai tên đăng nhập hoặc mật khẩu!");
        }
    }
    
    private static void dangKy() {
        System.out.println("\n=== ĐĂNG KÝ TÀI KHOẢN ===");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Họ tên: ");
        String hoTen = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        if (authService.dangKy(username, password, hoTen, email)) {
            System.out.println("✓ Đăng ký thành công! Vui lòng đăng nhập.");
        } else {
            System.out.println("✗ Username đã tồn tại!");
        }
    }
    
    private static void menuChinh() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║     VET CLINIC MANAGEMENT              ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 1. Quản lý thú cưng                    ║");
        System.out.println("║ 2. Quản lý chủ nuôi                    ║");
        System.out.println("║ 3. Quản lý lịch khám                   ║");
        System.out.println("║ 4. Hồ sơ khám bệnh                     ║");
        System.out.println("║ 5. Thống kê thú cưng                   ║");
        System.out.println("║ 0. Đăng xuất                           ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Chọn: ");
        
        int chon = scanner.nextInt();
        scanner.nextLine();
        
        switch (chon) {
            case 1:
                menuQuanLyThuCung();
                break;
            case 2:
                menuQuanLyChuNuoi();
                break;
            case 3:
                menuQuanLyLichKham();
                break;
            case 4:
                menuHoSoKhamBenh();
                break;
            case 5:
                thongKeThuCung();
                break;
            case 0:
                authService.dangXuat();
                System.out.println("Đã đăng xuất!");
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
    }
    
    // ==================== QUẢN LÝ THÚ CƯNG ====================
    private static void menuQuanLyThuCung() {
        System.out.println("\n=== QUẢN LÝ THÚ CƯNG ===");
        System.out.println("1. Thêm thú cưng");
        System.out.println("2. Hiển thị danh sách");
        System.out.println("3. Tìm thú cưng theo tên");
        System.out.println("4. Cập nhật thông tin");
        System.out.println("5. Xóa thú cưng");
        System.out.println("0. Quay lại");
        System.out.print("Chọn: ");
        
        int chon = scanner.nextInt();
        scanner.nextLine();
        
        switch (chon) {
            case 1: themThuCung(); break;
            case 2: hienThiDanhSachThuCung(); break;
            case 3: timThuCungTheoTen(); break;
            case 4: capNhatThuCung(); break;
            case 5: xoaThuCung(); break;
            case 0: return;
            default: System.out.println("Lựa chọn không hợp lệ!");
        }
    }
    
    private static void themThuCung() {
        System.out.println("\n=== THÊM THÚ CƯNG ===");
        System.out.print("Mã thú cưng: ");
        String ma = scanner.nextLine();
        System.out.print("Tên thú cưng: ");
        String ten = scanner.nextLine();
        System.out.print("Loại (Chó/Mèo/...): ");
        String loai = scanner.nextLine();
        System.out.print("Tuổi: ");
        int tuoi = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Giới tính: ");
        String gioiTinh = scanner.nextLine();
        System.out.print("Mã chủ nuôi: ");
        String maChuNuoi = scanner.nextLine();
        
        ThuCung tc = new ThuCung(ma, ten, loai, tuoi, gioiTinh, maChuNuoi);
        petService.themThuCung(tc);
        System.out.println("✓ Thêm thú cưng thành công!");
    }
    
    private static void hienThiDanhSachThuCung() {
        System.out.println("\n=== DANH SÁCH THÚ CƯNG ===");
        System.out.println(String.format("%-10s %-20s %-10s %-5s %-10s %-10s", 
            "Mã", "Tên", "Loại", "Tuổi", "Giới tính", "Mã chủ"));
        System.out.println("─".repeat(75));
        
        for (ThuCung tc : petService.layDanhSach()) {
            System.out.println(tc);
        }
        System.out.println("Tổng: " + petService.layDanhSach().size() + " thú cưng");
    }
    
    private static void timThuCungTheoTen() {
        System.out.print("\nNhập tên cần tìm: ");
        String ten = scanner.nextLine();
        
        var ketQua = petService.timTheoTen(ten);
        if (ketQua.isEmpty()) {
            System.out.println("Không tìm thấy thú cưng nào!");
        } else {
            System.out.println("\n=== KẾT QUẢ TÌM KIẾM ===");
            System.out.println(String.format("%-10s %-20s %-10s %-5s %-10s %-10s", 
                "Mã", "Tên", "Loại", "Tuổi", "Giới tính", "Mã chủ"));
            System.out.println("─".repeat(75));
            for (ThuCung tc : ketQua) {
                System.out.println(tc);
            }
        }
    }
    
    private static void capNhatThuCung() {
        System.out.print("\nNhập mã thú cưng cần cập nhật: ");
        String ma = scanner.nextLine();
        
        ThuCung tc = petService.timTheoMa(ma);
        if (tc == null) {
            System.out.println("Không tìm thấy thú cưng!");
            return;
        }
        
        System.out.println("Thông tin hiện tại:");
        System.out.println(tc);
        
        System.out.print("Tên mới (Enter để giữ nguyên): ");
        String ten = scanner.nextLine();
        if (!ten.isEmpty()) tc.setTenThuCung(ten);
        
        System.out.print("Loại mới (Enter để giữ nguyên): ");
        String loai = scanner.nextLine();
        if (!loai.isEmpty()) tc.setLoai(loai);
        
        System.out.print("Tuổi mới (0 để giữ nguyên): ");
        int tuoi = scanner.nextInt();
        scanner.nextLine();
        if (tuoi > 0) tc.setTuoi(tuoi);
        
        System.out.println("✓ Cập nhật thành công!");
    }
    
    private static void xoaThuCung() {
        System.out.print("\nNhập mã thú cưng cần xóa: ");
        String ma = scanner.nextLine();
        
        System.out.print("Bạn có chắc muốn xóa? (y/n): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("y")) {
            if (petService.xoa(ma)) {
                System.out.println("✓ Xóa thành công!");
            } else {
                System.out.println("✗ Không tìm thấy thú cưng!");
            }
        }
    }
    
    // ==================== QUẢN LÝ CHỦ NUÔI ====================
    private static void menuQuanLyChuNuoi() {
        System.out.println("\n=== QUẢN LÝ CHỦ NUÔI ===");
        System.out.println("1. Thêm chủ nuôi");
        System.out.println("2. Hiển thị danh sách");
        System.out.println("0. Quay lại");
        System.out.print("Chọn: ");
        
        int chon = scanner.nextInt();
        scanner.nextLine();
        
        switch (chon) {
            case 1: themChuNuoi(); break;
            case 2: hienThiDanhSachChuNuoi(); break;
            case 0: return;
            default: System.out.println("Lựa chọn không hợp lệ!");
        }
    }
    
    private static void themChuNuoi() {
        System.out.println("\n=== THÊM CHỦ NUÔI ===");
        System.out.print("Mã chủ nuôi: ");
        String ma = scanner.nextLine();
        System.out.print("Họ tên: ");
        String hoTen = scanner.nextLine();
        System.out.print("Số điện thoại: ");
        String sdt = scanner.nextLine();
        System.out.print("Địa chỉ: ");
        String diaChi = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        ChuSoHuu csh = new ChuSoHuu(ma, hoTen, sdt, diaChi, email);
        ownerService.themChuSoHuu(csh);
        System.out.println("✓ Thêm chủ nuôi thành công!");
    }
    
    private static void hienThiDanhSachChuNuoi() {
        System.out.println("\n=== DANH SÁCH CHỦ NUÔI ===");
        System.out.println(String.format("%-10s %-25s %-15s %-30s %-25s", 
            "Mã", "Họ tên", "SĐT", "Địa chỉ", "Email"));
        System.out.println("─".repeat(105));
        
        for (ChuSoHuu csh : ownerService.layDanhSach()) {
            System.out.println(csh);
        }
        System.out.println("Tổng: " + ownerService.layDanhSach().size() + " chủ nuôi");
    }
    
    // ==================== QUẢN LÝ LỊCH KHÁM ====================
    private static void menuQuanLyLichKham() {
        System.out.println("\n=== QUẢN LÝ LỊCH KHÁM ===");
        System.out.println("1. Đặt lịch khám");
        System.out.println("2. Hiển thị lịch khám");
        System.out.println("0. Quay lại");
        System.out.print("Chọn: ");
        
        int chon = scanner.nextInt();
        scanner.nextLine();
        
        switch (chon) {
            case 1: datLichKham(); break;
            case 2: hienThiLichKham(); break;
            case 0: return;
            default: System.out.println("Lựa chọn không hợp lệ!");
        }
    }
    
    private static void datLichKham() {
        System.out.println("\n=== ĐẶT LỊCH KHÁM ===");
        System.out.print("Mã lịch khám: ");
        String ma = scanner.nextLine();
        System.out.print("Mã thú cưng: ");
        String maThuCung = scanner.nextLine();
        System.out.print("Ngày khám (dd/MM/yyyy): ");
        String ngay = scanner.nextLine();
        System.out.print("Giờ khám (HH:mm): ");
        String gio = scanner.nextLine();
        System.out.print("Lý do khám: ");
        String lyDo = scanner.nextLine();
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime ngayGio = LocalDateTime.parse(ngay + " " + gio, formatter);
        
        LichHen lh = new LichHen(ma, maThuCung, ngayGio, lyDo, "Đã đặt");
        appointmentService.datLichKham(lh);
        System.out.println("✓ Đặt lịch khám thành công!");
    }
    
    private static void hienThiLichKham() {
        System.out.println("\n=== DANH SÁCH LỊCH KHÁM ===");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println(String.format("%-10s %-10s %-18s %-30s %-15s", 
            "Mã", "Mã TC", "Ngày giờ", "Lý do", "Trạng thái"));
        System.out.println("─".repeat(90));
        
        for (LichHen lh : appointmentService.layDanhSach()) {
            System.out.println(String.format("%-10s %-10s %-18s %-30s %-15s",
                lh.getMaLichHen(), lh.getMaThuCung(), 
                lh.getNgayGioHen().format(formatter),
                lh.getLyDoKham(), lh.getTrangThai()));
        }
        System.out.println("Tổng: " + appointmentService.layDanhSach().size() + " lịch khám");
    }
    
    // ==================== HỒ SƠ KHÁM BỆNH ====================
    private static void menuHoSoKhamBenh() {
        System.out.println("\n=== HỒ SƠ KHÁM BỆNH ===");
        System.out.println("1. Thêm hồ sơ khám");
        System.out.println("2. Hiển thị hồ sơ khám");
        System.out.println("0. Quay lại");
        System.out.print("Chọn: ");
        
        int chon = scanner.nextInt();
        scanner.nextLine();
        
        switch (chon) {
            case 1: themHoSoKham(); break;
            case 2: hienThiHoSoKham(); break;
            case 0: return;
            default: System.out.println("Lựa chọn không hợp lệ!");
        }
    }
    
    private static void themHoSoKham() {
        System.out.println("\n=== THÊM HỒ SƠ KHÁM ===");
        System.out.print("Mã hồ sơ: ");
        String ma = scanner.nextLine();
        System.out.print("Mã thú cưng: ");
        String maThuCung = scanner.nextLine();
        System.out.print("Ngày khám (dd/MM/yyyy): ");
        String ngayKham = scanner.nextLine();
        System.out.print("Chuẩn đoán: ");
        String chuanDoan = scanner.nextLine();
        System.out.print("Điều trị: ");
        String dieuTri = scanner.nextLine();
        System.out.print("Thuốc: ");
        String thuoc = scanner.nextLine();
        System.out.print("Chi phí: ");
        double chiPhi = scanner.nextDouble();
        scanner.nextLine();
        
        HoSoKhamBenh hs = new HoSoKhamBenh(ma, maThuCung, ngayKham, chuanDoan, dieuTri, thuoc, chiPhi);
        medicalRecordService.themHoSo(hs);
        System.out.println("✓ Thêm hồ sơ khám thành công!");
    }
    
    private static void hienThiHoSoKham() {
        System.out.println("\n=== DANH SÁCH HỒ SƠ KHÁM ===");
        System.out.println(String.format("%-10s %-10s %-12s %-20s %-20s %-15s %s", 
            "Mã HS", "Mã TC", "Ngày khám", "Chuẩn đoán", "Điều trị", "Thuốc", "Chi phí"));
        System.out.println("─".repeat(110));
        
        for (HoSoKhamBenh hs : medicalRecordService.layDanhSach()) {
            System.out.println(hs);
        }
        System.out.println("Tổng: " + medicalRecordService.layDanhSach().size() + " hồ sơ");
    }
    
    // ==================== THỐNG KÊ ====================
    private static void thongKeThuCung() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║        THỐNG KÊ THÚ CƯNG              ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ Tổng số thú cưng: " + String.format("%-19d", petService.demTongSo()) + "║");
        System.out.println("║ Số chó:           " + String.format("%-19d", petService.demTheoLoai("Chó")) + "║");
        System.out.println("║ Số mèo:           " + String.format("%-19d", petService.demTheoLoai("Mèo")) + "║");
        System.out.println("╚════════════════════════════════════════╝");
        
        System.out.println("\nNhấn Enter để tiếp tục...");
        scanner.nextLine();
    }
}
