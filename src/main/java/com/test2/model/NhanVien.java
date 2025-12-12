package com.test2.model;

import java.util.Objects;

public class NhanVien {
    private String maNV;
    private String tenNV;
    private String ngaySinh;
    private String diaChi;
    
    public NhanVien() {
    }
    
    public NhanVien(String maNV, String tenNV, String ngaySinh, String diaChi) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
    }
    
    public String getMaNV() {
        return maNV;
    }
    
    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
    
    public String getTenNV() {
        return tenNV;
    }
    
    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }
    
    public String getNgaySinh() {
        return ngaySinh;
    }
    
    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }
    
    public String getDiaChi() {
        return diaChi;
    }
    
    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NhanVien nhanVien = (NhanVien) o;
        return Objects.equals(maNV, nhanVien.maNV);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(maNV);
    }
    
    @Override
    public String toString() {
        return "NhanVien{" +
                "maNV='" + maNV + '\'' +
                ", tenNV='" + tenNV + '\'' +
                ", ngaySinh='" + ngaySinh + '\'' +
                ", diaChi='" + diaChi + '\'' +
                '}';
    }
}
