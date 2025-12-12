-- Tạo database
CREATE DATABASE IF NOT EXISTS test2 CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE test2;

-- Bảng Nhân viên
CREATE TABLE IF NOT EXISTS NhanVien (
    MaNV VARCHAR(50) PRIMARY KEY,
    TenNV VARCHAR(100) NOT NULL,
    NgaySinh VARCHAR(20),
    DiaChi VARCHAR(200)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Bảng Khách hàng
CREATE TABLE IF NOT EXISTS KhachHang (
    MaKH VARCHAR(50) PRIMARY KEY,
    TenKH VARCHAR(100) NOT NULL,
    SoDienThoai VARCHAR(20),
    DiaChi VARCHAR(200)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Bảng Loại sản phẩm
CREATE TABLE IF NOT EXISTS LoaiSanPham (
    MaLoaiSP VARCHAR(50) PRIMARY KEY,
    TenLoaiSanPham VARCHAR(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Bảng Sản phẩm
CREATE TABLE IF NOT EXISTS SanPham (
    MaSP VARCHAR(50) PRIMARY KEY,
    MaLoaiSP VARCHAR(50),
    TenSP VARCHAR(100) NOT NULL,
    GiaBan DECIMAL(15, 2) NOT NULL,
    SoLuong INT NOT NULL DEFAULT 0,
    FOREIGN KEY (MaLoaiSP) REFERENCES LoaiSanPham(MaLoaiSP)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Bảng Hóa đơn
CREATE TABLE IF NOT EXISTS HoaDon (
    MaHD VARCHAR(50) PRIMARY KEY,
    MaKH VARCHAR(50) NOT NULL,
    MaNV VARCHAR(50) NOT NULL,
    NgayThanhToan DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PhuongThucThanhToan VARCHAR(50) NOT NULL,
    FOREIGN KEY (MaKH) REFERENCES KhachHang(MaKH),
    FOREIGN KEY (MaNV) REFERENCES NhanVien(MaNV)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Bảng Chi tiết hóa đơn
CREATE TABLE IF NOT EXISTS ChiTietHoaDon (
    MaHD VARCHAR(50) NOT NULL,
    MaSP VARCHAR(50) NOT NULL,
    SoLuong INT NOT NULL,
    PRIMARY KEY (MaHD, MaSP),
    FOREIGN KEY (MaHD) REFERENCES HoaDon(MaHD) ON DELETE CASCADE,
    FOREIGN KEY (MaSP) REFERENCES SanPham(MaSP)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Dữ liệu mẫu

-- Thêm nhân viên
INSERT INTO NhanVien (MaNV, TenNV, NgaySinh, DiaChi) VALUES
('NV001', 'Nguyễn Văn An', '1990-05-15', 'Hà Nội'),
('NV002', 'Trần Thị Bình', '1992-08-20', 'TP.HCM'),
('NV003', 'Lê Văn Cường', '1988-03-10', 'Đà Nẵng');

-- Thêm khách hàng
INSERT INTO KhachHang (MaKH, TenKH, SoDienThoai, DiaChi) VALUES
('KH001', 'Phạm Minh Đức', '0901234567', 'Hà Nội'),
('KH002', 'Hoàng Thị Em', '0912345678', 'TP.HCM'),
('KH003', 'Vũ Văn Phong', '0923456789', 'Hải Phòng'),
('KH004', 'Đỗ Thị Giang', '0934567890', 'Cần Thơ');

-- Thêm loại sản phẩm
INSERT INTO LoaiSanPham (MaLoaiSP, TenLoaiSanPham) VALUES
('LSP001', 'Điện tử'),
('LSP002', 'Thời trang'),
('LSP003', 'Thực phẩm'),
('LSP004', 'Văn phòng phẩm');

-- Thêm sản phẩm
INSERT INTO SanPham (MaSP, MaLoaiSP, TenSP, GiaBan, SoLuong) VALUES
('SP001', 'LSP001', 'Laptop Dell XPS 13', 25000000, 10),
('SP002', 'LSP001', 'iPhone 15 Pro', 30000000, 15),
('SP003', 'LSP002', 'Áo sơ mi nam', 350000, 50),
('SP004', 'LSP002', 'Quần jean nữ', 450000, 40),
('SP005', 'LSP003', 'Gạo ST25 5kg', 180000, 100),
('SP006', 'LSP003', 'Dầu ăn Neptune 2L', 85000, 80),
('SP007', 'LSP004', 'Bút bi Thiên Long', 5000, 200),
('SP008', 'LSP004', 'Vở kẻ ngang 200 trang', 25000, 150),
('SP009', 'LSP001', 'Tai nghe Sony WH-1000XM5', 8500000, 20),
('SP010', 'LSP001', 'Chuột Logitech MX Master 3', 2200000, 30);

-- Thêm hóa đơn mẫu
INSERT INTO HoaDon (MaHD, MaKH, MaNV, NgayThanhToan, PhuongThucThanhToan) VALUES
('HD001', 'KH001', 'NV001', '2024-12-01 10:30:00', 'Tiền mặt'),
('HD002', 'KH002', 'NV002', '2024-12-02 14:15:00', 'Chuyển khoản'),
('HD003', 'KH003', 'NV001', '2024-12-03 09:45:00', 'Thẻ tín dụng');

-- Thêm chi tiết hóa đơn mẫu
INSERT INTO ChiTietHoaDon (MaHD, MaSP, SoLuong) VALUES
('HD001', 'SP001', 1),
('HD001', 'SP009', 1),
('HD002', 'SP003', 2),
('HD002', 'SP004', 1),
('HD002', 'SP007', 5),
('HD003', 'SP005', 3),
('HD003', 'SP006', 2);

-- Cập nhật lại số lượng sản phẩm sau khi bán
UPDATE SanPham SET SoLuong = SoLuong - 1 WHERE MaSP = 'SP001';
UPDATE SanPham SET SoLuong = SoLuong - 1 WHERE MaSP = 'SP009';
UPDATE SanPham SET SoLuong = SoLuong - 2 WHERE MaSP = 'SP003';
UPDATE SanPham SET SoLuong = SoLuong - 1 WHERE MaSP = 'SP004';
UPDATE SanPham SET SoLuong = SoLuong - 5 WHERE MaSP = 'SP007';
UPDATE SanPham SET SoLuong = SoLuong - 3 WHERE MaSP = 'SP005';
UPDATE SanPham SET SoLuong = SoLuong - 2 WHERE MaSP = 'SP006';
