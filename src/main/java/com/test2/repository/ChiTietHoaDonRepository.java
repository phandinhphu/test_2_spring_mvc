package com.test2.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test2.model.ChiTietHoaDon;

@Repository
public class ChiTietHoaDonRepository implements IChiTietHoaDonRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @Override
    public List<ChiTietHoaDon> findByMaHD(String maHD) {
        String sql = "SELECT c.*, s.TenSP, s.GiaBan " +
                     "FROM ChiTietHoaDon c " +
                     "INNER JOIN SanPham s ON c.MaSP = s.MaSP " +
                     "WHERE c.MaHD = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            ChiTietHoaDon ct = new ChiTietHoaDon();
            ct.setMaHD(rs.getString("MaHD"));
            ct.setMaSP(rs.getString("MaSP"));
            ct.setSoLuong(rs.getInt("SoLuong"));
            ct.setTenSP(rs.getString("TenSP"));
            ct.setGiaBan(rs.getDouble("GiaBan"));
            ct.calculateThanhTien();
            return ct;
        }, maHD);
    }
    
    @Override
    public int insert(ChiTietHoaDon chiTiet) {
        String sql = "INSERT INTO ChiTietHoaDon (MaHD, MaSP, SoLuong) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, 
            chiTiet.getMaHD(),
            chiTiet.getMaSP(),
            chiTiet.getSoLuong()
        );
    }
    
    @Override
    public int deleteByMaHD(String maHD) {
        String sql = "DELETE FROM ChiTietHoaDon WHERE MaHD = ?";
        return jdbcTemplate.update(sql, maHD);
    }
}
