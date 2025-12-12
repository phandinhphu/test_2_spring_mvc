package com.test2.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test2.model.HoaDon;

@Repository
public class HoaDonRepository implements IHoaDonRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @Override
    public List<HoaDon> findAll() {
        String sql = "SELECT h.*, k.TenKH, n.TenNV " +
                     "FROM HoaDon h " +
                     "LEFT JOIN KhachHang k ON h.MaKH = k.MaKH " +
                     "LEFT JOIN NhanVien n ON h.MaNV = n.MaNV " +
                     "ORDER BY h.NgayThanhToan DESC";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            HoaDon hd = new HoaDon();
            hd.setMaHD(rs.getString("MaHD"));
            hd.setMaKH(rs.getString("MaKH"));
            hd.setMaNV(rs.getString("MaNV"));
            hd.setNgayThanhToan(rs.getTimestamp("NgayThanhToan"));
            hd.setPhuongThucThanhToan(rs.getString("PhuongThucThanhToan"));
            hd.setTenKH(rs.getString("TenKH"));
            hd.setTenNV(rs.getString("TenNV"));
            return hd;
        });
    }
    
    @Override
    public HoaDon findById(String maHD) {
        String sql = "SELECT h.*, k.TenKH, n.TenNV " +
                     "FROM HoaDon h " +
                     "LEFT JOIN KhachHang k ON h.MaKH = k.MaKH " +
                     "LEFT JOIN NhanVien n ON h.MaNV = n.MaNV " +
                     "WHERE h.MaHD = ?";
        List<HoaDon> results = jdbcTemplate.query(sql, (rs, rowNum) -> {
            HoaDon hd = new HoaDon();
            hd.setMaHD(rs.getString("MaHD"));
            hd.setMaKH(rs.getString("MaKH"));
            hd.setMaNV(rs.getString("MaNV"));
            hd.setNgayThanhToan(rs.getTimestamp("NgayThanhToan"));
            hd.setPhuongThucThanhToan(rs.getString("PhuongThucThanhToan"));
            hd.setTenKH(rs.getString("TenKH"));
            hd.setTenNV(rs.getString("TenNV"));
            return hd;
        }, maHD);
        return results.isEmpty() ? null : results.get(0);
    }
    
    @Override
    public int insert(HoaDon hoaDon) {
        String sql = "INSERT INTO HoaDon (MaHD, MaKH, MaNV, NgayThanhToan, PhuongThucThanhToan) " +
                     "VALUES (?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, 
            hoaDon.getMaHD(),
            hoaDon.getMaKH(),
            hoaDon.getMaNV(),
            hoaDon.getNgayThanhToan(),
            hoaDon.getPhuongThucThanhToan()
        );
    }
    
    @Override
    public int delete(String maHD) {
        String sql = "DELETE FROM HoaDon WHERE MaHD = ?";
        return jdbcTemplate.update(sql, maHD);
    }
    
    @Override
    public List<HoaDon> searchByCustomer(String tenKH, String tenNV, String ngayThanhToan) {
        StringBuilder sql = new StringBuilder(
            "SELECT h.*, k.TenKH, n.TenNV " +
            "FROM HoaDon h " +
            "LEFT JOIN KhachHang k ON h.MaKH = k.MaKH " +
            "LEFT JOIN NhanVien n ON h.MaNV = n.MaNV " +
            "WHERE 1=1"
        );
        
        if (tenKH != null && !tenKH.trim().isEmpty()) {
            sql.append(" AND k.TenKH LIKE '%").append(tenKH).append("%'");
        }
        if (tenNV != null && !tenNV.trim().isEmpty()) {
            sql.append(" AND n.TenNV LIKE '%").append(tenNV).append("%'");
        }
        if (ngayThanhToan != null && !ngayThanhToan.trim().isEmpty()) {
            sql.append(" AND DATE(h.NgayThanhToan) = '").append(ngayThanhToan).append("'");
        }
        
        sql.append(" ORDER BY h.NgayThanhToan DESC");
        
        return jdbcTemplate.query(sql.toString(), (rs, rowNum) -> {
            HoaDon hd = new HoaDon();
            hd.setMaHD(rs.getString("MaHD"));
            hd.setMaKH(rs.getString("MaKH"));
            hd.setMaNV(rs.getString("MaNV"));
            hd.setNgayThanhToan(rs.getTimestamp("NgayThanhToan"));
            hd.setPhuongThucThanhToan(rs.getString("PhuongThucThanhToan"));
            hd.setTenKH(rs.getString("TenKH"));
            hd.setTenNV(rs.getString("TenNV"));
            return hd;
        });
    }
}
