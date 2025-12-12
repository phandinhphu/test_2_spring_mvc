package com.test2.repository;

import java.util.List;
import com.test2.model.SanPham;

public interface ISanPhamRepository {
    List<SanPham> findAll();
    SanPham findById(String maSP);
    int updateStock(String maSP, int quantity);
}
