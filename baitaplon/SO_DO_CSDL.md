# SỐ ĐỒ CƠ SỞ DỮ LIỆU - HỆ THỐNG QUẢN LÝ THÚ CƯNG

## 1. SƠ ĐỒ QUAN HỆ (ERD)

```
┌─────────────────────────────────────┐
│         CHUSOHUU (Chủ Sở Hữu)       │
├─────────────────────────────────────┤
│ PK  maChuSoHuu      VARCHAR(20)     │
│     hoTen           VARCHAR(100)    │
│     soDienThoai     VARCHAR(15)     │
│     diaChi          VARCHAR(200)    │
│     email           VARCHAR(100)    │
│     ngayTao         TIMESTAMP       │
└─────────────────────────────────────┘
                │
                │ 1
                │
                │ có nhiều
                │
                │ N
                ▼
┌─────────────────────────────────────┐
│         THUCUNG (Thú Cưng)          │
├─────────────────────────────────────┤
│ PK  maThuCung       VARCHAR(20)     │
│     tenThuCung      VARCHAR(100)    │
│     loai            VARCHAR(50)     │
│     tuoi            INT             │
│     gioiTinh        VARCHAR(10)     │
│ FK  maChuSoHuu      VARCHAR(20)     │
│     ngayTao         TIMESTAMP       │
└─────────────────────────────────────┘
                │
                │ 1
                │
                │ có nhiều
                │
                │ N
                ▼
┌─────────────────────────────────────┐
│         LICHHEN (Lịch Hẹn)          │
├─────────────────────────────────────┤
│ PK  maLichHen       VARCHAR(20)     │
│ FK  maThuCung       VARCHAR(20)     │
│     ngayGioHen      DATETIME        │
│     lyDoKham        TEXT            │
│     trangThai       VARCHAR(50)     │
│     ngayTao         TIMESTAMP       │
└─────────────────────────────────────┘
```

## 2. MÔ TẢ CÁC BẢNG

### Bảng CHUSOHUU (Chủ Sở Hữu)
- **Mục đích**: Lưu trữ thông tin chủ sở hữu thú cưng
- **Khóa chính**: maChuSoHuu
- **Quan hệ**: 1 chủ sở hữu có thể có nhiều thú cưng (1-N)

| Trường | Kiểu dữ liệu | Mô tả |
|--------|--------------|-------|
| maChuSoHuu | VARCHAR(20) | Mã định danh chủ sở hữu (PK) |
| hoTen | VARCHAR(100) | Họ và tên chủ sở hữu |
| soDienThoai | VARCHAR(15) | Số điện thoại liên lạc |
| diaChi | VARCHAR(200) | Địa chỉ cư trú |
| email | VARCHAR(100) | Email liên hệ |
| ngayTao | TIMESTAMP | Thời gian tạo bản ghi |

### Bảng THUCUNG (Thú Cưng)
- **Mục đích**: Lưu trữ thông tin thú cưng
- **Khóa chính**: maThuCung
- **Khóa ngoại**: maChuSoHuu → CHUSOHUU(maChuSoHuu)
- **Quan hệ**: 
  - N thú cưng thuộc về 1 chủ sở hữu (N-1)
  - 1 thú cưng có thể có nhiều lịch hẹn (1-N)

| Trường | Kiểu dữ liệu | Mô tả |
|--------|--------------|-------|
| maThuCung | VARCHAR(20) | Mã định danh thú cưng (PK) |
| tenThuCung | VARCHAR(100) | Tên thú cưng |
| loai | VARCHAR(50) | Loại thú cưng (chó, mèo, ...) |
| tuoi | INT | Tuổi của thú cưng |
| gioiTinh | VARCHAR(10) | Giới tính (Đực/Cái) |
| maChuSoHuu | VARCHAR(20) | Mã chủ sở hữu (FK) |
| ngayTao | TIMESTAMP | Thời gian tạo bản ghi |

### Bảng LICHHEN (Lịch Hẹn)
- **Mục đích**: Lưu trữ thông tin lịch hẹn khám
- **Khóa chính**: maLichHen
- **Khóa ngoại**: maThuCung → THUCUNG(maThuCung)
- **Quan hệ**: N lịch hẹn thuộc về 1 thú cưng (N-1)

| Trường | Kiểu dữ liệu | Mô tả |
|--------|--------------|-------|
| maLichHen | VARCHAR(20) | Mã định danh lịch hẹn (PK) |
| maThuCung | VARCHAR(20) | Mã thú cưng (FK) |
| ngayGioHen | DATETIME | Ngày giờ hẹn khám |
| lyDoKham | TEXT | Lý do đến khám |
| trangThai | VARCHAR(50) | Trạng thái lịch hẹn |
| ngayTao | TIMESTAMP | Thời gian tạo bản ghi |

## 3. RÀNG BUỘC TOÀN VẸN

### Khóa chính (Primary Key)
- CHUSOHUU: maChuSoHuu
- THUCUNG: maThuCung
- LICHHEN: maLichHen

### Khóa ngoại (Foreign Key)
- THUCUNG.maChuSoHuu → CHUSOHUU.maChuSoHuu
  - ON DELETE CASCADE: Xóa chủ sở hữu → xóa tất cả thú cưng của họ
  
- LICHHEN.maThuCung → THUCUNG.maThuCung
  - ON DELETE CASCADE: Xóa thú cưng → xóa tất cả lịch hẹn của nó

### Ràng buộc NOT NULL
- CHUSOHUU: hoTen, soDienThoai
- THUCUNG: tenThuCung, loai, tuoi
- LICHHEN: maThuCung, ngayGioHen

## 4. QUAN HỆ GIỮA CÁC BẢNG

```
CHUSOHUU (1) ──────< (N) THUCUNG (1) ──────< (N) LICHHEN

Giải thích:
- 1 chủ sở hữu có thể có nhiều thú cưng
- 1 thú cưng chỉ thuộc về 1 chủ sở hữu
- 1 thú cưng có thể có nhiều lịch hẹn
- 1 lịch hẹn chỉ dành cho 1 thú cưng
```

## 5. CÁC TRUY VẤN THƯỜNG DÙNG

### Lấy thông tin thú cưng kèm chủ sở hữu
```sql
SELECT t.*, c.hoTen, c.soDienThoai 
FROM thucung t 
JOIN chusohuu c ON t.maChuSoHuu = c.maChuSoHuu;
```

### Lấy lịch hẹn kèm thông tin đầy đủ
```sql
SELECT l.*, t.tenThuCung, t.loai, c.hoTen, c.soDienThoai
FROM lichhen l
JOIN thucung t ON l.maThuCung = t.maThuCung
JOIN chusohuu c ON t.maChuSoHuu = c.maChuSoHuu
ORDER BY l.ngayGioHen;
```

### Thống kê số thú cưng của mỗi chủ
```sql
SELECT c.maChuSoHuu, c.hoTen, COUNT(t.maThuCung) as soLuongThuCung
FROM chusohuu c
LEFT JOIN thucung t ON c.maChuSoHuu = t.maChuSoHuu
GROUP BY c.maChuSoHuu, c.hoTen;
```

## 6. CHỈ MỤC (INDEX)

Để tối ưu hiệu suất truy vấn, có thể tạo các index:

```sql
-- Index cho khóa ngoại
CREATE INDEX idx_thucung_maChuSoHuu ON thucung(maChuSoHuu);
CREATE INDEX idx_lichhen_maThuCung ON lichhen(maThuCung);

-- Index cho tìm kiếm
CREATE INDEX idx_chusohuu_soDienThoai ON chusohuu(soDienThoai);
CREATE INDEX idx_lichhen_ngayGioHen ON lichhen(ngayGioHen);
```

## 7. DỮ LIỆU MẪU

### Chủ sở hữu
- CSH001: Nguyễn Văn An
- CSH002: Trần Thị Bình
- CSH003: Lê Văn Cường

### Thú cưng
- TC001: Milu (Chó) - thuộc CSH001
- TC002: Kitty (Mèo) - thuộc CSH001
- TC003: Lucky (Chó) - thuộc CSH002
- TC004: Tom (Mèo) - thuộc CSH003

### Lịch hẹn
- LH001: TC001 - Khám định kỳ
- LH002: TC002 - Tiêm phòng
- LH003: TC003 - Khám bệnh
