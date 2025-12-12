package com.test2.model;

import java.util.Objects;

public class ChiTietHoaDon {
    private String maHD;
    private String maSP;
    private Integer soLuong;
    
    // Thông tin bổ sung từ join (không lưu DB)
    private String tenSP;
    private Double giaBan;
    private Double thanhTien;
    
    public ChiTietHoaDon() {
    }
    
    public ChiTietHoaDon(String maHD, String maSP, Integer soLuong) {
        this.maHD = maHD;
        this.maSP = maSP;
        this.soLuong = soLuong;
    }
    
    public String getMaHD() {
        return maHD;
    }
    
    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }
    
    public String getMaSP() {
        return maSP;
    }
    
    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }
    
    public Integer getSoLuong() {
        return soLuong;
    }
    
    public void setSoLuong(Integer soLuong) {
        this.soLuong = soLuong;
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
    
    public Double getThanhTien() {
        return thanhTien;
    }
    
    public void setThanhTien(Double thanhTien) {
        this.thanhTien = thanhTien;
    }
    
    public void calculateThanhTien() {
        if (giaBan != null && soLuong != null) {
            this.thanhTien = giaBan * soLuong;
        }
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChiTietHoaDon that = (ChiTietHoaDon) o;
        return Objects.equals(maHD, that.maHD) && Objects.equals(maSP, that.maSP);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(maHD, maSP);
    }
    
    @Override
    public String toString() {
        return "ChiTietHoaDon{" +
                "maHD='" + maHD + '\'' +
                ", maSP='" + maSP + '\'' +
                ", soLuong=" + soLuong +
                ", tenSP='" + tenSP + '\'' +
                ", giaBan=" + giaBan +
                ", thanhTien=" + thanhTien +
                '}';
    }
}
