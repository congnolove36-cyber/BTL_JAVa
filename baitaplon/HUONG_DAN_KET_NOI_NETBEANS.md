# HƯỚNG DẪN KẾT NỐI NETBEANS VỚI MYSQL - CHI TIẾT TỪNG BƯỚC

## BƯỚC 1: CÀI ĐẶT MYSQL

### Cách 1: Cài XAMPP (Đơn giản nhất - Khuyên dùng)
1. Tải XAMPP: https://www.apachefriends.org/download.html
2. Cài đặt XAMPP
3. Mở XAMPP Control Panel
4. Click "Start" ở MySQL
5. Click "Admin" ở MySQL → Mở phpMyAdmin

### Cách 2: Cài MySQL Server
1. Tải MySQL: https://dev.mysql.com/downloads/mysql/
2. Cài đặt và nhớ password root
3. Khởi động MySQL Server

## BƯỚC 2: TẠO DATABASE

### Nếu dùng XAMPP:
1. Mở phpMyAdmin (http://localhost/phpmyadmin)
2. Click tab "SQL"
3. Copy toàn bộ nội dung file `database.sql`
4. Paste vào ô SQL và click "Go"
5. Xong! Database đã được tạo

### Nếu dùng MySQL Workbench:
1. Mở MySQL Workbench
2. Kết nối đến localhost
3. File → Open SQL Script → Chọn file `database.sql`
4. Click biểu tượng sét (Execute) để chạy
5. Xong! Database đã được tạo

## BƯỚC 3: TẢI MYSQL CONNECTOR/J

### Tải file JAR:
1. Vào: https://dev.mysql.com/downloads/connector/j/
2. Chọn "Platform Independent"
3. Tải file ZIP
4. Giải nén → Tìm file `mysql-connector-j-8.x.xx.jar`
5. Copy file này vào thư mục dễ tìm (VD: Desktop)

### Hoặc tải trực tiếp:
- Link trực tiếp: https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.0.33/mysql-connector-j-8.0.33.jar

## BƯỚC 4: THÊM MYSQL CONNECTOR VÀO NETBEANS

### Cách thêm vào Project:
1. Mở NetBeans
2. Mở project của bạn
3. Trong cửa sổ Projects, tìm thư mục "Libraries"
4. Chuột phải vào "Libraries" → Chọn "Add JAR/Folder..."
5. Tìm và chọn file `mysql-connector-j-8.x.xx.jar` đã tải
6. Click "Open"
7. Xong! Thư viện đã được thêm

### Kiểm tra:
- Mở rộng thư mục "Libraries"
- Bạn sẽ thấy `mysql-connector-j-8.x.xx.jar` trong danh sách

## BƯỚC 5: CẤU HÌNH KẾT NỐI

Mở file `DatabaseConnection.java` và kiểm tra:

```java
private static final String URL = "jdbc:mysql://localhost:3306/quanlythucung";
private static final String USER = "root";
private static final String PASSWORD = "";  // Để trống nếu dùng XAMPP
```

### Nếu dùng XAMPP:
- USER: "root"
- PASSWORD: "" (để trống)

### Nếu dùng MySQL Server:
- USER: "root"
- PASSWORD: "password_của_bạn" (password bạn đặt khi cài MySQL)

## BƯỚC 6: CHẠY CHƯƠNG TRÌNH

1. Đảm bảo MySQL đang chạy (XAMPP hoặc MySQL Server)
2. Trong NetBeans, chuột phải vào file `Baitaplon.java`
3. Chọn "Run File" hoặc nhấn Shift+F6
4. Chương trình sẽ mở và hiển thị giao diện

## BƯỚC 7: KIỂM TRA KẾT NỐI

### Khi chạy chương trình:
- Nếu kết nối thành công: Console sẽ hiện "Kết nối database thành công!"
- Nếu lỗi: Console sẽ hiện thông báo lỗi

### Các lỗi thường gặp:

#### Lỗi 1: "No suitable driver found"
**Nguyên nhân**: Chưa thêm MySQL Connector
**Giải pháp**: Làm lại BƯỚC 3 và 4

#### Lỗi 2: "Access denied for user 'root'@'localhost'"
**Nguyên nhân**: Sai password MySQL
**Giải pháp**: 
- Nếu dùng XAMPP: PASSWORD = ""
- Nếu dùng MySQL Server: Nhập đúng password

#### Lỗi 3: "Unknown database 'quanlythucung'"
**Nguyên nhân**: Chưa tạo database
**Giải pháp**: Làm lại BƯỚC 2

#### Lỗi 4: "Communications link failure"
**Nguyên nhân**: MySQL Server chưa chạy
**Giải pháo**: 
- Nếu dùng XAMPP: Mở XAMPP Control Panel → Start MySQL
- Nếu dùng MySQL Server: Khởi động MySQL Service

## BƯỚC 8: TEST CHỨC NĂNG

1. Mở tab "Quản Lý Chủ Sở Hữu"
2. Nhập thông tin:
   - Mã: CSH004
   - Họ tên: Nguyễn Văn Test
   - SĐT: 0999999999
   - Địa chỉ: Test
   - Email: test@test.com
3. Click "Thêm"
4. Nếu thấy "Thêm thành công!" → Kết nối OK!
5. Kiểm tra trong phpMyAdmin → Bảng chusohuu có dữ liệu mới

## TÓM TẮT NHANH

```
1. Cài XAMPP → Start MySQL
2. Mở phpMyAdmin → Chạy file database.sql
3. Tải mysql-connector-j-8.x.xx.jar
4. NetBeans → Libraries → Add JAR/Folder → Chọn file JAR
5. Chạy Baitaplon.java
6. Test thêm dữ liệu
```

## HỖ TRỢ

Nếu vẫn gặp lỗi, gửi cho tôi:
1. Thông báo lỗi trong Console
2. Bạn đang dùng XAMPP hay MySQL Server?
3. Screenshot lỗi (nếu có)
