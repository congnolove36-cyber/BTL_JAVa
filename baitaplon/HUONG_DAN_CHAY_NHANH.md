# 🚀 HƯỚNG DẪN CHẠY NHANH

## Bước 1: Chuẩn bị Database

### Cách 1: Tạo database mới (Khuyến nghị)
```sql
-- Chạy file database.sql trong MySQL
mysql -u root -p < database.sql
```

### Cách 2: Cập nhật database hiện có
```sql
-- Chạy file database_update.sql
mysql -u root -p vetclinic < database_update.sql
```

## Bước 2: Cấu hình kết nối

Mở file `src/baitaplon/DatabaseConnection.java` và kiểm tra:

```java
private static final String URL = "jdbc:mysql://localhost:3306/vetclinic";
private static final String USER = "root";
private static final String PASSWORD = ""; // Đổi mật khẩu MySQL của bạn
```

## Bước 3: Chạy ứng dụng

### Chạy giao diện Swing (Khuyến nghị)
1. Mở NetBeans
2. Chạy file: `src/baitaplon/Baitaplon.java`
3. Đăng nhập với tài khoản:

**Admin:**
- Username: `admin`
- Password: `admin123`

**Bác sĩ:**
- Username: `bacsi1`
- Password: `bacsi123`

**Người dùng:**
- Username: `nhanvien1`
- Password: `nv123`

### Chạy Console Application
Chạy file: `src/baitaplon/VetClinicMain.java`

## Bước 4: Kiểm tra kết nối

Nếu gặp lỗi kết nối database:

1. Kiểm tra MySQL đã chạy chưa
2. Kiểm tra username/password trong DatabaseConnection.java
3. Chạy file test: `src/baitaplon/TestConnection.java`

## 📋 Tài khoản mặc định

| Vai trò | Username | Password | Quyền hạn |
|---------|----------|----------|-----------|
| Admin | admin | admin123 | Toàn quyền |
| Bác sĩ | bacsi1 | bacsi123 | Quản lý y tế |
| Người dùng | nhanvien1 | nv123 | Quản lý thú cưng của mình |

## 🎯 Chức năng chính

### Admin có thể:
- ✅ Quản lý thú cưng (CRUD)
- ✅ Quản lý chủ sở hữu (CRUD)
- ✅ Quản lý lịch hẹn (CRUD)
- ✅ Quản lý hồ sơ khám bệnh (CRUD)
- ✅ Quản lý tài khoản người dùng
- ✅ Xem thống kê chi tiết

### Bác sĩ có thể:
- ✅ Quản lý thú cưng
- ✅ Quản lý lịch hẹn
- ✅ Quản lý hồ sơ khám bệnh
- ✅ Xem danh sách chủ sở hữu
- ✅ Xem thống kê

### Người dùng có thể:
- ✅ Quản lý thú cưng của mình
- ✅ Đặt lịch khám
- ✅ Xem lịch hẹn của mình

## ⚠️ Lưu ý

1. **Định dạng ngày giờ:** `yyyy-MM-dd HH:mm` (VD: 2026-03-15 09:00)
2. **Mã thú cưng:** Phải thuộc về chủ sở hữu khi đặt lịch
3. **Xóa dữ liệu:** Cẩn thận khi xóa, không có chức năng hoàn tác

## 🐛 Gặp lỗi?

Xem file `TEST_CHECKLIST.md` để kiểm tra các vấn đề thường gặp.

## 📞 Hỗ trợ

Nếu cần hỗ trợ, vui lòng kiểm tra:
- `README.md` - Tổng quan dự án
- `HUONG_DAN_CAI_DAT.md` - Hướng dẫn cài đặt chi tiết
- `SO_DO_CSDL.md` - Sơ đồ cơ sở dữ liệu
- `TONG_KET_DU_AN.md` - Tổng kết dự án
