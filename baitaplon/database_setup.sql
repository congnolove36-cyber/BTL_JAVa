-- Script tạo cơ sở dữ liệu cho Hệ thống Quản lý Thú cưng Phòng khám Thú y
-- Chạy script này trong MySQL để tạo database và các bảng

CREATE DATABASE IF NOT EXISTS quanlythucung CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE quanlythucung;

-- Bảng Chủ sở hữu
CREATE TABLE IF NOT EXISTS chusohuu (
    maChuSoHuu VARCHAR(20) PRIMARY KEY,
    hoTen VARCHAR(100) NOT NULL,
    soDienThoai VARCHAR(15) NOT NULL,
    diaChi VARCHAR(200),
    email VARCHAR(100),
    ngayTao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Bảng Thú cưng
CREATE TABLE IF NOT EXISTS thucung (
    maThuCung VARCHAR(20) PRIMARY KEY,
    tenThuCung VARCHAR(100) NOT NULL,
    loai VARCHAR(50) NOT NULL,
    tuoi INT NOT NULL,
    gioiTinh VARCHAR(10),
    maChuSoHuu VARCHAR(20),
    ngayTao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (maChuSoHuu) REFERENCES chusohuu(maChuSoHuu) ON DELETE CASCADE
);

-- Bảng Lịch hẹn
CREATE TABLE IF NOT EXISTS lichhen (
    maLichHen VARCHAR(20) PRIMARY KEY,
    maThuCung VARCHAR(20) NOT NULL,
    ngayGioHen DATETIME NOT NULL,
    lyDoKham TEXT,
    trangThai VARCHAR(50) DEFAULT 'Chờ xác nhận',
    ngayTao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (maThuCung) REFERENCES thucung(maThuCung) ON DELETE CASCADE
);

-- Thêm dữ liệu mẫu
INSERT INTO chusohuu (maChuSoHuu, hoTen, soDienThoai, diaChi, email) VALUES
('CSH001', 'Nguyễn Văn An', '0901234567', 'Hà Nội', 'nguyenvanan@email.com'),
('CSH002', 'Trần Thị Bình', '0912345678', 'Hồ Chí Minh', 'tranthibinh@email.com'),
('CSH003', 'Lê Văn Cường', '0923456789', 'Đà Nẵng', 'levancuong@email.com');

INSERT INTO thucung (maThuCung, tenThuCung, loai, tuoi, gioiTinh, maChuSoHuu) VALUES
('TC001', 'Milu', 'Chó', 3, 'Đực', 'CSH001'),
('TC002', 'Kitty', 'Mèo', 2, 'Cái', 'CSH002'),
('TC003', 'Lucky', 'Chó', 5, 'Đực', 'CSH001'),
('TC004', 'Tom', 'Mèo', 1, 'Đực', 'CSH003');

INSERT INTO lichhen (maLichHen, maThuCung, ngayGioHen, lyDoKham, trangThai) VALUES
('LH001', 'TC001', '2026-03-10 09:00:00', 'Khám định kỳ', 'Chờ xác nhận'),
('LH002', 'TC002', '2026-03-11 14:00:00', 'Tiêm phòng', 'Đã xác nhận'),
('LH003', 'TC003', '2026-03-12 10:30:00', 'Khám bệnh', 'Chờ xác nhận');
