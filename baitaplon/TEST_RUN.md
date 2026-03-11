# 🧪 HƯỚNG DẪN TEST VÀ CHẠY CHƯƠNG TRÌNH

## Bước 1: Kiểm tra MySQL đã chạy chưa

### Windows (XAMPP):
1. Mở **XAMPP Control Panel**
2. Click **Start** ở dòng **MySQL**
3. Đảm bảo có chữ màu xanh lá

### Windows (MySQL Workbench):
1. Mở **MySQL Workbench**
2. Kết nối vào **Local instance MySQL**
3. Nếu kết nối được = MySQL đang chạy

## Bước 2: Tạo database

### Cách 1: Dùng MySQL Workbench
1. Mở **MySQL Workbench**
2. Kết nối vào server
3. Mở file `database.sql`
4. Click icon **⚡ Execute** (hoặc Ctrl+Shift+Enter)
5. Kiểm tra: `SHOW DATABASES;` → phải thấy `vetclinic`

### Cách 2: Dùng Command Line
```bash
mysql -u root -p < database.sql
```

## Bước 3: Kiểm tra kết nối database

### Test 1: Chạy TestConnection.java
1. Mở file `src/baitaplon/TestConnection.java`
2. Chuột phải → **Run File**
3. Kết quả mong đợi:
   ```
   ✅ Kết nối database thành công!
   Database: vetclinic
   ```

### Test 2: Kiểm tra bảng
Trong MySQL Workbench, chạy:
```sql
USE vetclinic;
SHOW TABLES;
```
Phải thấy 5 bảng:
- chusohuu
- hosokhambenh
- lichhen
- thucung
- users

## Bước 4: Kiểm tra thư viện

### Trong NetBeans:
1. Mở project **baitaplon**
2. Xem mục **Libraries** trong project tree
3. Phải có: **MySQL JDBC Driver**

### Nếu thiếu:
1. Chuột phải vào **Libraries**
2. Chọn **Add Library...**
3. Chọn **MySQL JDBC Driver**
4. Click **Add Library**

## Bước 5: Clean and Build

1. Chuột phải vào project **baitaplon**
2. Chọn **Clean and Build**
3. Đợi build xong (không có lỗi)

## Bước 6: Chạy chương trình

### Chạy GUI:
1. Mở file `src/baitaplon/Baitaplon.java`
2. Chuột phải → **Run File** (hoặc Shift+F6)
3. Màn hình đăng nhập sẽ hiện ra

### Chạy Console:
1. Mở file `src/baitaplon/VetClinicMain.java`
2. Chuột phải → **Run File**

## Bước 7: Đăng nhập

Dùng tài khoản mặc định:

| Username | Password | Vai trò |
|----------|----------|---------|
| admin | admin123 | Admin |
| bacsi1 | bacsi123 | Bác sĩ |
| nhanvien1 | nv123 | Người dùng |

## ⚠️ Xử lý lỗi thường gặp

### Lỗi 1: ExceptionInInitializerError
**Nguyên nhân:** Lỗi khi khởi tạo class (thường do database)

**Giải pháp:**
1. Kiểm tra MySQL đã chạy chưa
2. Kiểm tra file `DatabaseConnection.java`:
   - URL: `jdbc:mysql://localhost:3306/vetclinic`
   - USER: `root`
   - PASSWORD: `""` (hoặc mật khẩu MySQL của bạn)
3. Chạy `TestConnection.java` để test

### Lỗi 2: ClassNotFoundException: com.mysql.cj.jdbc.Driver
**Nguyên nhân:** Thiếu MySQL JDBC Driver

**Giải pháp:**
- Thêm thư viện MySQL JDBC Driver vào Libraries (xem Bước 4)

### Lỗi 3: Communications link failure
**Nguyên nhân:** Không kết nối được MySQL

**Giải pháp:**
1. Kiểm tra MySQL đã chạy
2. Kiểm tra port 3306 có bị chiếm không
3. Thử kết nối bằng MySQL Workbench trước

### Lỗi 4: Access denied for user 'root'@'localhost'
**Nguyên nhân:** Sai mật khẩu MySQL

**Giải pháp:**
- Sửa file `DatabaseConnection.java`, dòng:
  ```java
  private static final String PASSWORD = "your_password_here";
  ```

### Lỗi 5: Unknown database 'vetclinic'
**Nguyên nhân:** Chưa tạo database

**Giải pháp:**
- Chạy file `database.sql` (xem Bước 2)

## 📝 Checklist trước khi chạy

- [ ] MySQL đã chạy
- [ ] Database `vetclinic` đã tạo
- [ ] 5 bảng đã có dữ liệu mẫu
- [ ] MySQL JDBC Driver đã thêm vào Libraries
- [ ] Project đã Clean and Build thành công
- [ ] TestConnection.java chạy thành công

## 🎯 Nếu tất cả đều OK

Chương trình sẽ chạy mượt mà và hiển thị màn hình đăng nhập đẹp!

## 📞 Cần hỗ trợ thêm?

Xem các file:
- `HUONG_DAN_CAI_DAT.md` - Hướng dẫn cài đặt chi tiết
- `HUONG_DAN_CHAY_NHANH.md` - Hướng dẫn chạy nhanh
- `TEST_CHECKLIST.md` - Danh sách kiểm tra
- `lib/README.md` - Hướng dẫn thêm thư viện
