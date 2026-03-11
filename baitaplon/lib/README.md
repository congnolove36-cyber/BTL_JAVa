# Thư mục Libraries

Thư mục này chứa các thư viện JAR cần thiết cho project.

## Thư viện cần thiết:

### 1. MySQL Connector/J (JDBC Driver)
**Bắt buộc** - Để kết nối với MySQL database

**Cách thêm vào NetBeans:**

#### Cách 1: Tải và thêm thủ công
1. Tải MySQL Connector/J từ: https://dev.mysql.com/downloads/connector/j/
2. Chọn phiên bản: **Platform Independent** (ZIP Archive)
3. Giải nén file ZIP
4. Copy file `mysql-connector-j-x.x.x.jar` vào thư mục `lib/` của project
5. Trong NetBeans:
   - Chuột phải vào **Libraries** trong project
   - Chọn **Add JAR/Folder**
   - Chọn file `mysql-connector-j-x.x.x.jar` vừa copy

#### Cách 2: Thêm trực tiếp trong NetBeans (Khuyến nghị)
1. Chuột phải vào **Libraries** trong project
2. Chọn **Add Library**
3. Chọn **MySQL JDBC Driver**
4. Click **Add Library**

## Kiểm tra đã thêm thành công:

Sau khi thêm, bạn sẽ thấy trong **Libraries** có:
- ✅ MySQL JDBC Driver (mysql-connector-j-x.x.x.jar)

## Lỗi thường gặp:

### Lỗi: ClassNotFoundException: com.mysql.cj.jdbc.Driver
**Nguyên nhân:** Chưa thêm MySQL JDBC Driver vào project

**Giải pháp:** Làm theo hướng dẫn ở trên để thêm thư viện

### Lỗi: Communications link failure
**Nguyên nhân:** 
- MySQL chưa chạy
- Sai thông tin kết nối (host, port, database name)
- Sai username/password

**Giải pháp:**
1. Kiểm tra MySQL đã chạy chưa
2. Kiểm tra file `DatabaseConnection.java`:
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/vetclinic";
   private static final String USER = "root";
   private static final String PASSWORD = ""; // Đổi thành mật khẩu MySQL của bạn
   ```
