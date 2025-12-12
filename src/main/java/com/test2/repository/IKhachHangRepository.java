package com.test2.repository;

import java.util.List;
import com.test2.model.KhachHang;

public interface IKhachHangRepository {
    List<KhachHang> findAll();
    KhachHang findById(String maKH);
}
