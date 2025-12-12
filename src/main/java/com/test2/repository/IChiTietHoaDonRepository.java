package com.test2.repository;

import java.util.List;
import com.test2.model.ChiTietHoaDon;

public interface IChiTietHoaDonRepository {
    List<ChiTietHoaDon> findByMaHD(String maHD);
    int insert(ChiTietHoaDon chiTiet);
    int deleteByMaHD(String maHD);
}
