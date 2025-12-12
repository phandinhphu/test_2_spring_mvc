package com.test2.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test2.model.LoaiSanPham;

@Repository
public class LoaiSanPhamRepository implements ILoaiSanPhamRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @Override
    public List<LoaiSanPham> findAll() {
        String sql = "SELECT * FROM LoaiSanPham";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            LoaiSanPham lsp = new LoaiSanPham();
            lsp.setMaLoaiSP(rs.getString("MaLoaiSP"));
            lsp.setTenLoaiSanPham(rs.getString("TenLoaiSanPham"));
            return lsp;
        });
    }
    
    @Override
    public LoaiSanPham findById(String maLoaiSP) {
        String sql = "SELECT * FROM LoaiSanPham WHERE MaLoaiSP = ?";
        List<LoaiSanPham> results = jdbcTemplate.query(sql, (rs, rowNum) -> {
            LoaiSanPham lsp = new LoaiSanPham();
            lsp.setMaLoaiSP(rs.getString("MaLoaiSP"));
            lsp.setTenLoaiSanPham(rs.getString("TenLoaiSanPham"));
            return lsp;
        }, maLoaiSP);
        return results.isEmpty() ? null : results.get(0);
    }
}
