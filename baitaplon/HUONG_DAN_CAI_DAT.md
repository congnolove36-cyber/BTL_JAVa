# HƯỚNG DẪN CÀI ĐẶT VÀ CHẠY ỨNG DỤNG

## 1. YÊU CẦU HỆ THỐNG

- Java JDK 8 trở lên
- MySQL Server 5.7 trở lên
- NetBeans IDE (hoặc IDE Java khác)
- MySQL Connector/J (JDBC Driver)

## 2. CÀI ĐẶT CƠ SỞ DỮ LIỆU

### Bước 1: Cài đặt MySQL
- Tải và cài đặt MySQL từ: https://dev.mysql.com/downloads/mysql/
- Hoặc cài XAMPP (đã bao gồm MySQL): https://www.apachefriends.org/

### Bước 2: Tạo Database
1. Mở MySQL Workbench hoặc phpMyAdmin
2. Chạy file `database.sql` để tạo database và bảng
3. Hoặc chạy từng lệnh SQL:

```sql
CREATE DATABASE quanlythucung;
USE quanlythucung;
-- (copy các lệnh CREATE TABLE từ file database.sql)
```

### Bước 3: Kiểm tra kết nối
- Host: localhost
- Port: 3306
- Database: quanlythucung
- Username: root
- Password: (để trống hoặc password của bạn)

## 3. CÀI ĐẶT MYSQL CONNECTOR

### Cách 1: Tải thủ công
1. Tải MySQL Connector/J từ: https://dev.mysql.com/downloads/connector/j/
2. Giải nén và lấy file `mysql-connector-java-x.x.xx.jar`
3. Trong NetBeans:
   - Chuột phải vào project → Properties
   - Libraries → Add JAR/Folder
   - Chọn file `mysql-connector-java-x.x.xx.jar`

### Cách 2: Sử dụng Maven (nếu dùng Maven project)
Thêm vào file `pom.xml`:
```xml
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>8.0.33</version>
</dependency>
```

## 4. CẤU HÌNH KẾT NỐI DATABASE

Mở file `DatabaseConnection.java` và chỉnh sửa thông tin kết nối:

```java
private static final String URL = "jdbc:mysql://localhost:3306/quanlythucung";
private static final String USER = "root";  // Đổi nếu cần
private static final String PASSWORD = "";  // Nhập password MySQL của bạn
```

## 5. CHẠY ỨNG DỤNG

1. Mở project trong NetBeans
2. Build project: F11 hoặc Run → Build Project
3. Chạy file `Baitaplon.java`: F6 hoặc Run → Run Project
4. Giao diện chương trình sẽ hiển thị

## 6. SỬ DỤNG CHƯƠNG TRÌNH

### Tab Quản Lý Thú Cưng:
- Nhập thông tin vào form
- Click "Thêm" để thêm thú cưng mới
- Chọn dòng trong bảng và click "Xóa" để xóa
- Nhập thông tin và click "Cập nhật" để sửa
- Click "Tìm kiếm" để tìm theo mã

### Tab Quản Lý Chủ Sở Hữu:
- Tương tự như quản lý thú cưng
- Thêm, xóa, cập nhật thông tin chủ sở hữu

### Tab Quản Lý Lịch Hẹn:
- Hiển thị danh sách lịch hẹn khám

## 7. XỬ LÝ LỖI THƯỜNG GẶP

### Lỗi: "No suitable driver found"
- Chưa thêm MySQL Connector vào project
- Giải pháp: Làm theo bước 3

### Lỗi: "Access denied for user"
- Sai username hoặc password MySQL
- Giải pháp: Kiểm tra lại thông tin trong DatabaseConnection.java

### Lỗi: "Unknown database 'quanlythucung'"
- Chưa tạo database
- Giải pháp: Chạy file database.sql

### Lỗi: "Communications link failure"
- MySQL Server chưa chạy
- Giải pháo: Khởi động MySQL Server (hoặc XAMPP)

## 8. CẤU TRÚC DỰ ÁN

```
baitaplon/
├── Baitaplon.java          # Main class
├── ThuCung.java            # Model thú cưng
├── ChuSoHuu.java           # Model chủ sở hữu
├── LichHen.java            # Model lịch hẹn
├── QuanLyThuCung.java      # Business logic
├── ThuCungDAO.java         # Data Access Object cho thú cưng
├── ChuSoHuuDAO.java        # Data Access Object cho chủ sở hữu
├── LichHenDAO.java         # Data Access Object cho lịch hẹn
├── DatabaseConnection.java # Quản lý kết nối DB
└── GiaoDienChinh.java      # Giao diện Swing
```

## 9. TÍNH NĂNG

✅ Quản lý thông tin thú cưng (CRUD)
✅ Quản lý thông tin chủ sở hữu (CRUD)
✅ Quản lý lịch hẹn khám
✅ Tìm kiếm thông tin
✅ Giao diện đồ họa trực quan
✅ Kết nối và lưu trữ dữ liệu MySQL
✅ Áp dụng OOP và DAO Pattern

## 10. LIÊN HỆ HỖ TRỢ

Nếu gặp vấn đề, kiểm tra:
1. MySQL Server đã chạy chưa
2. Database đã được tạo chưa
3. MySQL Connector đã được thêm vào project chưa
4. Thông tin kết nối trong DatabaseConnection.java có đúng không
