package com.test2.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test2.model.SanPham;

@Repository
public class SanPhamRepository implements ISanPhamRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @Override
    public List<SanPham> findAll() {
        String sql = "SELECT s.*, l.TenLoaiSanPham " +
                     "FROM SanPham s " +
                     "LEFT JOIN LoaiSanPham l ON s.MaLoaiSP = l.MaLoaiSP";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            SanPham sp = new SanPham();
            sp.setMaSP(rs.getString("MaSP"));
            sp.setMaLoaiSP(rs.getString("MaLoaiSP"));
            sp.setTenSP(rs.getString("TenSP"));
            sp.setGiaBan(rs.getDouble("GiaBan"));
            sp.setSoLuong(rs.getInt("SoLuong"));
            sp.setTenLoaiSanPham(rs.getString("TenLoaiSanPham"));
            return sp;
        });
    }
    
    @Override
    public SanPham findById(String maSP) {
        String sql = "SELECT s.*, l.TenLoaiSanPham " +
                     "FROM SanPham s " +
                     "LEFT JOIN LoaiSanPham l ON s.MaLoaiSP = l.MaLoaiSP " +
                     "WHERE s.MaSP = ?";
        List<SanPham> results = jdbcTemplate.query(sql, (rs, rowNum) -> {
            SanPham sp = new SanPham();
            sp.setMaSP(rs.getString("MaSP"));
            sp.setMaLoaiSP(rs.getString("MaLoaiSP"));
            sp.setTenSP(rs.getString("TenSP"));
            sp.setGiaBan(rs.getDouble("GiaBan"));
            sp.setSoLuong(rs.getInt("SoLuong"));
            sp.setTenLoaiSanPham(rs.getString("TenLoaiSanPham"));
            return sp;
        }, maSP);
        return results.isEmpty() ? null : results.get(0);
    }
    
    @Override
    public int updateStock(String maSP, int quantity) {
        String sql = "UPDATE SanPham SET SoLuong = SoLuong - ? WHERE MaSP = ?";
        return jdbcTemplate.update(sql, quantity, maSP);
    }
}
