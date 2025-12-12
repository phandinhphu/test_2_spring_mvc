package com.test2.service;

import java.util.List;

import com.test2.dto.HoaDonRequest;
import com.test2.model.ChiTietHoaDon;
import com.test2.model.HoaDon;
import com.test2.model.KhachHang;
import com.test2.model.NhanVien;
import com.test2.model.SanPham;

public interface IHoaDonService {
    
    List<HoaDon> getAllHoaDon();
    
    HoaDon getHoaDonById(String maHD);
    
    List<ChiTietHoaDon> getChiTietHoaDon(String maHD);
    
    boolean createHoaDon(HoaDonRequest request);
    
    boolean deleteHoaDon(String maHD);
    
    List<HoaDon> searchHoaDon(String tenKH, String tenNV, String ngayThanhToan);
    
    List<KhachHang> getAllKhachHang();
    
    List<NhanVien> getAllNhanVien();
    
    List<SanPham> getAllSanPham();
}
