# 🐾 HỆ THỐNG QUẢN LÝ THÚ CƯNG - PHÒNG KHÁM THÚ Y

## 📋 THÔNG TIN DỰ ÁN

**Tên dự án:** Hệ Thống Quản Lý Thú Cưng - Phòng Khám Thú Y  
**Ngôn ngữ:** Java  
**Framework:** Swing (GUI), Console  
**Database:** MySQL  
**IDE:** NetBeans  

---

## ✨ TÍNH NĂNG CHÍNH

### 🔐 Đăng nhập & Phân quyền
- ✅ Đăng ký tài khoản mới
- ✅ Đăng nhập với 3 vai trò: Admin, Bác sĩ, User
- ✅ Phân quyền chức năng theo vai trò

### 👑 ADMIN (Quản trị viên)
- ✅ Quản lý thú cưng (Thêm/Sửa/Xóa/Tìm kiếm)
- ✅ Quản lý chủ sở hữu (Thêm/Sửa/Xóa)
- ✅ Quản lý lịch hẹn (Thêm/Sửa/Xóa)
- ✅ Quản lý tài khoản (Xóa user)
- ✅ Xem thống kê tổng quan

### 👨‍⚕️ BÁC SĨ (Doctor)
- ✅ Quản lý thú cưng
- ✅ Quản lý lịch hẹn
- ✅ Xem thông tin chủ sở hữu
- ✅ Xem thống kê

### 👤 NGƯỜI DÙNG (User/Chủ thú cưng)
- ✅ Quản lý thú cưng của mình
- ✅ Đặt lịch khám
- ✅ Xem lịch hẹn của mình
- ✅ Xem thống kê

### 📊 Dashboard
- ✅ Tổng số thú cưng
- ✅ Tổng số chủ sở hữu
- ✅ Tổng số lịch hẹn

---

## 🗂️ CẤU TRÚC DỰ ÁN

```
baitaplon/
├── src/baitaplon/
│   ├── Model Classes
│   │   ├── ThuCung.java
│   │   ├── ChuSoHuu.java
│   │   ├── LichHen.java
│   │   ├── HoSoKhamBenh.java
│   │   └── User.java
│   │
│   ├── DAO Classes (Database)
│   │   ├── DatabaseConnection.java
│   │   ├── ThuCungDAO.java
│   │   ├── ChuSoHuuDAO.java
│   │   ├── LichHenDAO.java
│   │   └── UserDAO.java
│   │
│   ├── Service Classes (Console)
│   │   ├── PetService.java
│   │   ├── OwnerService.java
│   │   ├── AppointmentService.java
│   │   ├── MedicalRecordService.java
│   │   ├── AuthService.java
│   │   └── QuanLyThuCung.java
│   │
│   ├── GUI Classes (Swing)
│   │   ├── ManHinhDangNhap.java
│   │   ├── ManHinhDangKy.java
│   │   └── GiaoDienChinh.java
│   │
│   └── Main Classes
│       ├── Baitaplon.java (GUI)
│       ├── VetClinicMain.java (Console)
│       └── TestConnection.java
│
├── Database Files
│   ├── database.sql
│   └── database_update.sql
│
└── Documentation
    ├── README.md
    ├── HUONG_DAN_CAI_DAT.md
    ├── SO_DO_CSDL.md
    └── TEST_CHECKLIST.md
```

---

## 🗄️ CƠ SỞ DỮ LIỆU

### Bảng trong Database:
1. **users** - Tài khoản đăng nhập
2. **chusohuu** - Chủ sở hữu thú cưng
3. **thucung** - Thông tin thú cưng
4. **lichhen** - Lịch hẹn khám
5. **hosokhambenh** - Hồ sơ khám bệnh

### Quan hệ:
- 1 Chủ sở hữu → N Thú cưng
- 1 Thú cưng → N Lịch hẹn
- 1 Thú cưng → N Hồ sơ khám

---

## 🚀 HƯỚNG DẪN CÀI ĐẶT

### 1. Yêu cầu hệ thống
- Java JDK 8+
- MySQL Server 5.7+
- NetBeans IDE
- MySQL Connector/J (đã có trong Libraries)

### 2. Cài đặt Database
```bash
# Bước 1: Cài MySQL hoặc XAMPP
# Bước 2: Chạy file database.sql trong phpMyAdmin hoặc MySQL Workbench
# Bước 3: Database 'quanlythucung' sẽ được tạo với dữ liệu mẫu
```

### 3. Cấu hình kết nối
Mở file `DatabaseConnection.java` và kiểm tra:
```java
private static final String URL = "jdbc:mysql://localhost:3306/quanlythucung";
private static final String USER = "root";
private static final String PASSWORD = ""; // Đổi nếu cần
```

### 4. Chạy ứng dụng

**GUI Application (Swing):**
```
Chuột phải vào Baitaplon.java → Run File
```

**Console Application:**
```
Chuột phải vào VetClinicMain.java → Run File
```

---

## 👥 TÀI KHOẢN MẶC ĐỊNH

| Username | Password | Vai trò | Quyền |
|----------|----------|---------|-------|
| admin | admin123 | Quản trị viên | Toàn quyền |
| bacsi1 | bacsi123 | Bác sĩ | Quản lý y tế |
| nhanvien1 | nv123 | Người dùng | Quản lý thú cưng của mình |

---

## 🎨 GIAO DIỆN

### Màu sắc chủ đạo:
- **Primary:** #2D89BA (Xanh dương)
- **Success:** #2ECC71 (Xanh lá)
- **Warning:** #F1C40F (Vàng)
- **Danger:** #E74C3C (Đỏ)

### Font chữ:
- **Segoe UI** - Font chính
- **Bold** cho tiêu đề
- **Plain** cho nội dung

### Đặc điểm:
- ✅ Giao diện hiện đại, thân thiện
- ✅ Màu sắc phân biệt chức năng
- ✅ Icon emoji trực quan
- ✅ Hover effect trên button
- ✅ Table với header màu xanh
- ✅ Responsive layout

---

## 📊 DỮ LIỆU MẪU

### Chủ sở hữu:
- CSH001: Nguyễn Văn An
- CSH002: Trần Thị Bình
- CSH003: Lê Văn Cường

### Thú cưng:
- TC001: Milu (Chó) - 3 tuổi
- TC002: Kitty (Mèo) - 2 tuổi
- TC003: Lucky (Chó) - 5 tuổi
- TC004: Tom (Mèo) - 1 tuổi

### Lịch hẹn:
- LH001: Khám định kỳ
- LH002: Tiêm phòng
- LH003: Khám bệnh

---

## 🔧 CÔNG NGHỆ SỬ DỤNG

### Backend:
- **Java** - Ngôn ngữ lập trình
- **JDBC** - Kết nối database
- **MySQL** - Cơ sở dữ liệu

### Frontend:
- **Swing** - Giao diện đồ họa
- **AWT** - Event handling
- **JTable** - Hiển thị dữ liệu

### Design Pattern:
- **DAO Pattern** - Truy xuất dữ liệu
- **MVC Pattern** - Tách biệt logic
- **Singleton** - DatabaseConnection

---

## 📝 CHỨC NĂNG CHI TIẾT

### Quản lý Thú Cưng:
- [x] Thêm thú cưng mới
- [x] Cập nhật thông tin
- [x] Xóa thú cưng
- [x] Tìm kiếm theo tên
- [x] Hiển thị danh sách
- [x] Click bảng để load dữ liệu

### Quản lý Chủ Sở Hữu:
- [x] Thêm chủ sở hữu
- [x] Cập nhật thông tin
- [x] Xóa chủ sở hữu
- [x] Hiển thị danh sách

### Quản lý Lịch Hẹn:
- [x] Đặt lịch khám
- [x] Cập nhật lịch hẹn
- [x] Xóa lịch hẹn
- [x] Hiển thị danh sách
- [x] Trạng thái lịch hẹn

### Quản lý Tài Khoản:
- [x] Đăng ký tài khoản
- [x] Đăng nhập
- [x] Phân quyền
- [x] Xóa tài khoản (Admin)

---

## 🎯 ĐIỂM NỔI BẬT

1. **Phân quyền rõ ràng** - 3 vai trò với quyền hạn khác nhau
2. **Giao diện đẹp** - Màu sắc hiện đại, dễ sử dụng
3. **Kết nối database** - Lưu trữ dữ liệu bền vững
4. **OOP chuẩn** - Áp dụng đầy đủ tính chất OOP
5. **Code sạch** - Dễ đọc, dễ bảo trì
6. **2 phiên bản** - GUI và Console

---

## 📚 TÀI LIỆU THAM KHẢO

- [Java Swing Tutorial](https://docs.oracle.com/javase/tutorial/uiswing/)
- [JDBC Tutorial](https://docs.oracle.com/javase/tutorial/jdbc/)
- [MySQL Documentation](https://dev.mysql.com/doc/)

---

## 👨‍💻 PHÁT TRIỂN BỞI

**Nhóm Sinh Viên**  
Môn: Lập trình Java  
Năm: 2026

---

## 📄 LICENSE

Dự án này được phát triển cho mục đích học tập.

---

## 🙏 LỜI CẢM ƠN

Cảm ơn bạn đã sử dụng hệ thống!  
Nếu có góp ý, vui lòng liên hệ.

---

**© 2026 Phòng Khám Thú Y - Hệ Thống Quản Lý**
