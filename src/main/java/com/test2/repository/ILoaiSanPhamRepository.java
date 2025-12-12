package com.test2.repository;

import java.util.List;
import com.test2.model.LoaiSanPham;

public interface ILoaiSanPhamRepository {
    List<LoaiSanPham> findAll();
    LoaiSanPham findById(String maLoaiSP);
}
