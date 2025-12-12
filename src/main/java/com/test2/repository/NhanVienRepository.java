package com.test2.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test2.model.NhanVien;

@Repository
public class NhanVienRepository implements INhanVienRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    public List<NhanVien> findAll() {
        String sql = "SELECT * FROM NhanVien";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            NhanVien nv = new NhanVien();
            nv.setMaNV(rs.getString("MaNV"));
            nv.setTenNV(rs.getString("TenNV"));
            nv.setNgaySinh(rs.getString("NgaySinh"));
            nv.setDiaChi(rs.getString("DiaChi"));
            return nv;
        });
    }
    
    public NhanVien findById(String maNV) {
        String sql = "SELECT * FROM NhanVien WHERE MaNV = ?";
        List<NhanVien> results = jdbcTemplate.query(sql, (rs, rowNum) -> {
            NhanVien nv = new NhanVien();
            nv.setMaNV(rs.getString("MaNV"));
            nv.setTenNV(rs.getString("TenNV"));
            nv.setNgaySinh(rs.getString("NgaySinh"));
            nv.setDiaChi(rs.getString("DiaChi"));
            return nv;
        }, maNV);
        return results.isEmpty() ? null : results.get(0);
    }
}
