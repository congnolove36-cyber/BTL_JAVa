-- =====================================================
-- HỆ THỐNG QUẢN LÝ THÚ CƯNG - PHÒNG KHÁM THÚ Y
-- =====================================================

-- Tạo database
CREATE DATABASE IF NOT EXISTS vetclinic;
USE vetclinic;

-- =====================================================
-- Bảng Chủ Sở Hữu
-- =====================================================
CREATE TABLE IF NOT EXISTS chusohuu (
    maChuSoHuu VARCHAR(20) PRIMARY KEY,
    hoTen VARCHAR(100) NOT NULL,
    soDienThoai VARCHAR(15) NOT NULL,
    diaChi VARCHAR(200),
    email VARCHAR(100),
    ngayTao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Bảng Thú Cưng
-- =====================================================
CREATE TABLE IF NOT EXISTS thucung (
    maThuCung VARCHAR(20) PRIMARY KEY,
    tenThuCung VARCHAR(100) NOT NULL,
    loai VARCHAR(50) NOT NULL,
    tuoi INT NOT NULL,
    gioiTinh VARCHAR(10),
    maChuSoHuu VARCHAR(20),
    ngayTao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (maChuSoHuu) REFERENCES chusohuu(maChuSoHuu) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Bảng Lịch Hẹn
-- =====================================================
CREATE TABLE IF NOT EXISTS lichhen (
    maLichHen VARCHAR(20) PRIMARY KEY,
    maThuCung VARCHAR(20) NOT NULL,
    ngayGioHen DATETIME NOT NULL,
    lyDoKham TEXT,
    trangThai VARCHAR(50) DEFAULT 'Chờ xác nhận',
    ngayTao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (maThuCung) REFERENCES thucung(maThuCung) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Bảng User (Tài khoản đăng nhập)
-- =====================================================
CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(255) NOT NULL,
    hoTen VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    vaiTro VARCHAR(20) DEFAULT 'user',
    ngayTao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Bảng Hồ Sơ Khám Bệnh
-- =====================================================
CREATE TABLE IF NOT EXISTS hosokhambenh (
    maHoSo VARCHAR(20) PRIMARY KEY,
    maThuCung VARCHAR(20) NOT NULL,
    ngayKham DATE NOT NULL,
    chuanDoan TEXT,
    dieuTri TEXT,
    thuoc VARCHAR(255),
    chiPhi DECIMAL(10,2) DEFAULT 0,
    ghiChu TEXT,
    ngayTao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (maThuCung) REFERENCES thucung(maThuCung) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =====================================================
-- Dữ liệu mẫu
-- =====================================================

-- Xóa dữ liệu cũ (nếu có)
DELETE FROM hosokhambenh;
DELETE FROM lichhen;
DELETE FROM thucung;
DELETE FROM chusohuu;
DELETE FROM users;

-- Thêm chủ sở hữu mẫu
INSERT INTO chusohuu (maChuSoHuu, hoTen, soDienThoai, diaChi, email) VALUES
('CSH001', 'Nguyễn Văn An', '0901234567', '123 Lê Lợi, Q1, TP.HCM', 'nguyenvanan@email.com'),
('CSH002', 'Trần Thị Bình', '0912345678', '456 Nguyễn Huệ, Q1, TP.HCM', 'tranthibinh@email.com'),
('CSH003', 'Lê Văn Cường', '0923456789', '789 Trần Hưng Đạo, Q5, TP.HCM', 'levancuong@email.com');

-- Thêm thú cưng mẫu
INSERT INTO thucung (maThuCung, tenThuCung, loai, tuoi, gioiTinh, maChuSoHuu) VALUES
('TC001', 'Milu', 'Chó', 3, 'Đực', 'CSH001'),
('TC002', 'Kitty', 'Mèo', 2, 'Cái', 'CSH001'),
('TC003', 'Lucky', 'Chó', 5, 'Đực', 'CSH002'),
('TC004', 'Tom', 'Mèo', 1, 'Đực', 'CSH003');

-- Thêm lịch hẹn mẫu
INSERT INTO lichhen (maLichHen, maThuCung, ngayGioHen, lyDoKham, trangThai) VALUES
('LH001', 'TC001', '2026-03-10 09:00:00', 'Khám định kỳ', 'Chờ xác nhận'),
('LH002', 'TC002', '2026-03-10 10:30:00', 'Tiêm phòng', 'Đã xác nhận'),
('LH003', 'TC003', '2026-03-11 14:00:00', 'Khám bệnh', 'Chờ xác nhận');

-- Thêm user mẫu (password: admin123)
INSERT INTO users (username, password, hoTen, email, vaiTro) VALUES
('admin', 'admin123', 'Quản trị viên', 'admin@vet.com', 'admin'),
('bacsi1', 'bacsi123', 'Bác sĩ Nguyễn Văn A', 'bacsi1@vet.com', 'doctor'),
('nhanvien1', 'nv123', 'Nhân viên Trần Thị B', 'nv1@vet.com', 'user');

-- Thêm hồ sơ khám bệnh mẫu
INSERT INTO hosokhambenh (maHoSo, maThuCung, ngayKham, chuanDoan, dieuTri, thuoc, chiPhi, ghiChu) VALUES
('HS001', 'TC001', '2026-03-01', 'Viêm da', 'Vệ sinh và bôi thuốc', 'Thuốc bôi da Vetoquinol', 250000, 'Tái khám sau 1 tuần'),
('HS002', 'TC002', '2026-03-02', 'Tiêm phòng dại', 'Tiêm vaccine', 'Vaccine Nobivac Rabies', 150000, 'Tiêm nhắc lại sau 1 năm'),
('HS003', 'TC003', '2026-03-05', 'Rụng lông', 'Bổ sung dinh dưỡng', 'Vitamin tổng hợp', 180000, 'Cho ăn thêm thức ăn giàu protein');

-- =====================================================
-- Các truy vấn hữu ích
-- =====================================================

-- Xem tất cả thú cưng kèm thông tin chủ sở hữu
-- SELECT t.*, c.hoTen, c.soDienThoai 
-- FROM thucung t 
-- JOIN chusohuu c ON t.maChuSoHuu = c.maChuSoHuu;

-- Xem lịch hẹn kèm thông tin thú cưng và chủ sở hữu
-- SELECT l.*, t.tenThuCung, t.loai, c.hoTen, c.soDienThoai
-- FROM lichhen l
-- JOIN thucung t ON l.maThuCung = t.maThuCung
-- JOIN chusohuu c ON t.maChuSoHuu = c.maChuSoHuu
-- ORDER BY l.ngayGioHen;

-- Đếm số thú cưng của mỗi chủ sở hữu
-- SELECT c.maChuSoHuu, c.hoTen, COUNT(t.maThuCung) as soLuongThuCung
-- FROM chusohuu c
-- LEFT JOIN thucung t ON c.maChuSoHuu = t.maChuSoHuu
-- GROUP BY c.maChuSoHuu, c.hoTen;
