# Ứng dụng Quản lý Hóa đơn Mua hàng

Ứng dụng Java Web sử dụng Spring MVC để quản lý hóa đơn mua hàng của cửa hàng.

## Công nghệ sử dụng

- **Backend**: Spring MVC 5.3.30
- **View**: JSP + JSTL
- **Database**: MySQL 8.0
- **Connection Pool**: HikariCP
- **Build Tool**: Maven
- **Server**: Apache Tomcat 9.0+

## Kiến trúc ứng dụng

```
Controller → Service → Repository → Database
```

### Áp dụng SOLID Principles:

#### 1. **Single Responsibility Principle (SRP)**
- Mỗi class có một trách nhiệm duy nhất
- Repository: Chỉ xử lý database operations
- Service: Chỉ xử lý business logic
- Controller: Chỉ xử lý HTTP requests/responses

#### 2. **Open/Closed Principle (OCP)**
- Sử dụng interface để mở rộng chức năng mà không sửa code cũ
- Dễ dàng thêm implementation mới (ví dụ: MongoDB repository)

#### 3. **Liskov Substitution Principle (LSP)**
- Có thể thay thế implementation bất kỳ mà không ảnh hưởng hệ thống
- Test dễ dàng với mock objects

#### 4. **Interface Segregation Principle (ISP)**
- Interface nhỏ gọn, tập trung vào chức năng cụ thể
- Không ép implement methods không cần thiết

#### 5. **Dependency Inversion Principle (DIP)**
- Controller phụ thuộc vào IHoaDonService (interface), không phải HoaDonService (concrete class)
- Service phụ thuộc vào IRepository (interface), không phải Repository (concrete class)
- Dependency Injection qua Constructor
- Dễ dàng thay đổi implementation

### Cấu trúc chi tiết:

- **Model**: Các entity (NhanVien, KhachHang, SanPham, LoaiSanPham, HoaDon, ChiTietHoaDon)
- **Repository Interface**: IKhachHangRepository, INhanVienRepository, ISanPhamRepository, IHoaDonRepository, IChiTietHoaDonRepository, ILoaiSanPhamRepository
- **Repository Implementation**: Xử lý truy vấn database với JdbcTemplate
- **Service Interface**: IHoaDonService
- **Service Implementation**: Business logic và transaction management
- **Controller**: Xử lý HTTP request/response (dependency injection via constructor)
- **View**: JSP files với thiết kế đơn giản, responsive

## Cấu trúc thư mục

```
src/
├── main/
│   ├── java/
│   │   └── com/test2/
│   │       ├── config/          # Cấu hình Spring
│   │       ├── controller/      # Controllers (DI via constructor)
│   │       ├── model/           # Entities
│   │       ├── repository/      # Interfaces + Implementations
│   │       │   ├── I*Repository.java      # Repository interfaces
│   │       │   └── *Repository.java       # Repository implementations
│   │       └── service/         # Interfaces + Implementations
│   │           ├── IHoaDonService.java    # Service interface
│   │           └── HoaDonService.java     # Service implementation
│   ├── resources/
│   │   └── db.properties        # Database config
│   └── webapp/
│       └── WEB-INF/
│           └── views/           # JSP files
└── test/                        # Test files
```

## Cài đặt và chạy ứng dụng

### 1. Yêu cầu

- JDK 11 hoặc cao hơn
- MySQL Server 8.0+
- Apache Tomcat 9.0+
- Maven 3.6+

### 2. Cấu hình Database

**Bước 1**: Tạo database và import dữ liệu

```bash
mysql -u root -p < database.sql
```

Hoặc chạy lệnh SQL trong MySQL Workbench/phpMyAdmin:
- Mở file `database.sql`
- Execute toàn bộ script

**Bước 2**: Cập nhật thông tin kết nối

Mở file `src/main/resources/db.properties` và cập nhật:

```properties
db.url=jdbc:mysql://localhost:3306/test2?useUnicode=true&characterEncoding=UTF-8&characterSetResults=UTF-8&useSSL=false&serverTimezone=UTC
db.username=root
db.password=your_password_here
```

### 3. Build ứng dụng

```bash
cd d:\workspace\java\test2
mvn clean package
```

### 4. Deploy lên Tomcat

**Cách 1**: Deploy thủ công
- Copy file `target/test2-0.0.1-SNAPSHOT.war` vào thư mục `webapps` của Tomcat
- Start Tomcat server
- Truy cập: http://localhost:8080/test2

**Cách 2**: Sử dụng Maven Tomcat plugin

```bash
mvn tomcat7:run
```

Truy cập: http://localhost:8080/

### 5. Chạy trực tiếp với Maven (khuyến nghị cho development)

```bash
mvn clean package
mvn tomcat7:run
```

## Tính năng ứng dụng

### Yêu cầu 1: Cơ sở dữ liệu (1 điểm)
✅ Database với 6 bảng: NhanVien, KhachHang, SanPham, LoaiSanPham, HoaDon, ChiTietHoaDon

### Yêu cầu 2: Form nhập hóa đơn (4.5 điểm)
✅ Form nhập thông tin hóa đơn với:
- ComboBox/SelectList cho Nhân viên (MaNV, TenNV) - 0.5 điểm
- ComboBox/SelectList cho Khách hàng (MaKH, TenKH) - 0.5 điểm
- DatePicker cho Ngày thanh toán (tự động) - 0.25 điểm
- TextBox cho Phương thức thanh toán (ComboBox) - 0.25 điểm
- Validation đầy đủ các trường - 1 điểm
- Kiểm tra số lượng sản phẩm - 0.5 điểm
- Lưu vào 2 bảng HoaDon và ChiTietHoaDon - 2 điểm

### Yêu cầu 3: Trang tìm kiếm (2.5 điểm)
✅ Form tìm kiếm hóa đơn theo:
- Tên khách hàng (TenKH) - 0.5 điểm
- Tên nhân viên (TenNV) - 0.5 điểm
- Ngày thanh toán - 0.5 điểm
- Hiển thị kết quả đầy đủ - 0.5 điểm
- Nút Delete để xóa hóa đơn (xóa cả 2 bảng) - 0.5 điểm

### Yêu cầu 4: Sử dụng MVC (2 điểm)
✅ Sử dụng Spring MVC - 1 điểm
✅ Code theo Java conventions, clean code - 1 điểm

## Các trang chính

### 1. Trang chủ (/)
- Hiển thị danh sách tất cả hóa đơn
- Nút "Thêm hóa đơn mới"
- Nút "Tìm kiếm hóa đơn"
- Xem chi tiết và xóa hóa đơn

### 2. Trang thêm hóa đơn (/hoadon/create)
- Form nhập thông tin hóa đơn
- Chọn khách hàng, nhân viên
- Thêm nhiều sản phẩm với số lượng
- Validation đầy đủ

### 3. Trang chi tiết hóa đơn (/hoadon/detail)
- Hiển thị thông tin hóa đơn
- Danh sách sản phẩm đã mua
- Tổng tiền

### 4. Trang tìm kiếm (/search)
- Form tìm kiếm theo nhiều tiêu chí
- Hiển thị kết quả tìm kiếm

## Database Schema

### Bảng NhanVien
- MaNV (PK)
- TenNV
- NgaySinh
- DiaChi

### Bảng KhachHang
- MaKH (PK)
- TenKH
- SoDienThoai
- DiaChi

### Bảng SanPham
- MaSP (PK)
- MaLoaiSP (FK)
- TenSP
- GiaBan
- SoLuong

### Bảng LoaiSanPham
- MaLoaiSP (PK)
- TenLoaiSanPham

### Bảng HoaDon
- MaHD (PK)
- MaKH (FK)
- MaNV (FK)
- NgayThanhToan
- PhuongThucThanhToan

### Bảng ChiTietHoaDon
- MaHD (PK, FK)
- MaSP (PK, FK)
- SoLuong

## Ghi chú

### Thiết kế và Code Quality:
- **SOLID Principles**: Áp dụng đầy đủ 5 nguyên tắc SOLID
  - Interface cho tất cả Repository và Service
  - Dependency Injection qua Constructor
  - Loose coupling, high cohesion
- **Design Patterns**: 
  - Dependency Injection (Spring Container)
  - Repository Pattern
  - Service Layer Pattern
- Giao diện được thiết kế đơn giản, clean, responsive
- Sử dụng inline CSS để dễ maintain
- Validation ở cả client-side (HTML5) và server-side (Java)
- Transaction management cho các thao tác thêm/xóa hóa đơn
- Tự động cập nhật số lượng sản phẩm khi tạo hóa đơn
- Mã hóa đơn được tự động generate theo timestamp
- Code tuân thủ Java Naming Conventions
- Clean Code practices

## Xử lý lỗi

- Kiểm tra null/empty cho các trường bắt buộc
- Validation số lượng sản phẩm với tồn kho
- Try-catch cho database operations
- Flash messages để thông báo thành công/lỗi

## Tác giả

Dự án Java Web - Quản lý hóa đơn mua hàng
