package com.test2.repository;

import java.util.List;
import com.test2.model.HoaDon;

public interface IHoaDonRepository {
    List<HoaDon> findAll();
    HoaDon findById(String maHD);
    int insert(HoaDon hoaDon);
    int delete(String maHD);
    List<HoaDon> searchByCustomer(String tenKH, String tenNV, String ngayThanhToan);
}
