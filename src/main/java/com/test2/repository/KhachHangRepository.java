package com.test2.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test2.model.KhachHang;

@Repository
public class KhachHangRepository implements IKhachHangRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    public List<KhachHang> findAll() {
        String sql = "SELECT * FROM KhachHang";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            KhachHang kh = new KhachHang();
            kh.setMaKH(rs.getString("MaKH"));
            kh.setTenKH(rs.getString("TenKH"));
            kh.setSoDienThoai(rs.getString("SoDienThoai"));
            kh.setDiaChi(rs.getString("DiaChi"));
            return kh;
        });
    }
    
    public KhachHang findById(String maKH) {
        String sql = "SELECT * FROM KhachHang WHERE MaKH = ?";
        List<KhachHang> results = jdbcTemplate.query(sql, (rs, rowNum) -> {
            KhachHang kh = new KhachHang();
            kh.setMaKH(rs.getString("MaKH"));
            kh.setTenKH(rs.getString("TenKH"));
            kh.setSoDienThoai(rs.getString("SoDienThoai"));
            kh.setDiaChi(rs.getString("DiaChi"));
            return kh;
        }, maKH);
        return results.isEmpty() ? null : results.get(0);
    }
}
