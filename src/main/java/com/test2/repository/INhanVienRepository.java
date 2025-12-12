package com.test2.repository;

import java.util.List;
import com.test2.model.NhanVien;

public interface INhanVienRepository {
    List<NhanVien> findAll();
    NhanVien findById(String maNV);
}
