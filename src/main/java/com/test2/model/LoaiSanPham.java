package com.test2.model;

import java.util.Objects;

public class LoaiSanPham {
    private String maLoaiSP;
    private String tenLoaiSanPham;
    
    public LoaiSanPham() {
    }
    
    public LoaiSanPham(String maLoaiSP, String tenLoaiSanPham) {
        this.maLoaiSP = maLoaiSP;
        this.tenLoaiSanPham = tenLoaiSanPham;
    }
    
    public String getMaLoaiSP() {
        return maLoaiSP;
    }
    
    public void setMaLoaiSP(String maLoaiSP) {
        this.maLoaiSP = maLoaiSP;
    }
    
    public String getTenLoaiSanPham() {
        return tenLoaiSanPham;
    }
    
    public void setTenLoaiSanPham(String tenLoaiSanPham) {
        this.tenLoaiSanPham = tenLoaiSanPham;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LoaiSanPham that = (LoaiSanPham) o;
        return Objects.equals(maLoaiSP, that.maLoaiSP);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(maLoaiSP);
    }
    
    @Override
    public String toString() {
        return "LoaiSanPham{" +
                "maLoaiSP='" + maLoaiSP + '\'' +
                ", tenLoaiSanPham='" + tenLoaiSanPham + '\'' +
                '}';
    }
}
