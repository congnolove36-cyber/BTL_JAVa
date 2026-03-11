-- =====================================================
-- CẬP NHẬT DATABASE - THÊM BẢNG MỚI
-- Chạy file này nếu database đã có dữ liệu
-- =====================================================

USE quanlythucung;

-- Tạo bảng User (nếu chưa có)
CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(255) NOT NULL,
    hoTen VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    vaiTro VARCHAR(20) DEFAULT 'user',
    ngayTao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tạo bảng Hồ Sơ Khám Bệnh (nếu chưa có)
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

-- Thêm user mẫu (chỉ thêm nếu chưa tồn tại)
INSERT IGNORE INTO users (username, password, hoTen, email, vaiTro) VALUES
('admin', 'admin123', 'Quản trị viên', 'admin@vet.com', 'admin'),
('bacsi1', 'bacsi123', 'Bác sĩ Nguyễn Văn A', 'bacsi1@vet.com', 'doctor'),
('nhanvien1', 'nv123', 'Nhân viên Trần Thị B', 'nv1@vet.com', 'user');

-- Thêm hồ sơ khám bệnh mẫu (chỉ thêm nếu chưa tồn tại)
INSERT IGNORE INTO hosokhambenh (maHoSo, maThuCung, ngayKham, chuanDoan, dieuTri, thuoc, chiPhi, ghiChu) VALUES
('HS001', 'TC001', '2026-03-01', 'Viêm da', 'Vệ sinh và bôi thuốc', 'Thuốc bôi da Vetoquinol', 250000, 'Tái khám sau 1 tuần'),
('HS002', 'TC002', '2026-03-02', 'Tiêm phòng dại', 'Tiêm vaccine', 'Vaccine Nobivac Rabies', 150000, 'Tiêm nhắc lại sau 1 năm'),
('HS003', 'TC003', '2026-03-05', 'Rụng lông', 'Bổ sung dinh dưỡng', 'Vitamin tổng hợp', 180000, 'Cho ăn thêm thức ăn giàu protein');

SELECT 'Cập nhật database thành công!' as Message;
