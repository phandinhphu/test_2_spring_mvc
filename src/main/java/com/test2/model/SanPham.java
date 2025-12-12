package com.test2.model;

import java.util.Objects;

public class SanPham {
    private String maSP;
    private String maLoaiSP;
    private String tenSP;
    private Double giaBan;
    private Integer soLuong;
    
    // Thông tin bổ sung từ join
    private String tenLoaiSanPham;
    
    public SanPham() {
    }
    
    public SanPham(String maSP, String maLoaiSP, String tenSP, Double giaBan, Integer soLuong) {
        this.maSP = maSP;
        this.maLoaiSP = maLoaiSP;
        this.tenSP = tenSP;
        this.giaBan = giaBan;
        this.soLuong = soLuong;
    }
    
    public String getMaSP() {
        return maSP;
    }
    
    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }
    
    public String getMaLoaiSP() {
        return maLoaiSP;
    }
    
    public void setMaLoaiSP(String maLoaiSP) {
        this.maLoaiSP = maLoaiSP;
    }
    
    public String getTenSP() {
        return tenSP;
    }
    
    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }
    
    public Double getGiaBan() {
        return giaBan;
    }
    
    public void setGiaBan(Double giaBan) {
        this.giaBan = giaBan;
    }
    
    public Integer getSoLuong() {
        return soLuong;
    }
    
    public void setSoLuong(Integer soLuong) {
        this.soLuong = soLuong;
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
        SanPham sanPham = (SanPham) o;
        return Objects.equals(maSP, sanPham.maSP);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(maSP);
    }
    
    @Override
    public String toString() {
        return "SanPham{" +
                "maSP='" + maSP + '\'' +
                ", maLoaiSP='" + maLoaiSP + '\'' +
                ", tenSP='" + tenSP + '\'' +
                ", giaBan=" + giaBan +
                ", soLuong=" + soLuong +
                '}';
    }
}
