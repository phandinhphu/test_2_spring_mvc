package com.test2.model;

import java.util.Date;
import java.util.Objects;

public class HoaDon {
    private String maHD;
    private String maKH;
    private String maNV;
    private Date ngayThanhToan;
    private String phuongThucThanhToan;
    
    // Thông tin bổ sung từ join (không lưu DB)
    private String tenKH;
    private String tenNV;
    
    public HoaDon() {
    }
    
    public HoaDon(String maHD, String maKH, String maNV, Date ngayThanhToan, String phuongThucThanhToan) {
        this.maHD = maHD;
        this.maKH = maKH;
        this.maNV = maNV;
        this.ngayThanhToan = ngayThanhToan;
        this.phuongThucThanhToan = phuongThucThanhToan;
    }
    
    public String getMaHD() {
        return maHD;
    }
    
    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }
    
    public String getMaKH() {
        return maKH;
    }
    
    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }
    
    public String getMaNV() {
        return maNV;
    }
    
    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
    
    public Date getNgayThanhToan() {
        return ngayThanhToan;
    }
    
    public void setNgayThanhToan(Date ngayThanhToan) {
        this.ngayThanhToan = ngayThanhToan;
    }
    
    public String getPhuongThucThanhToan() {
        return phuongThucThanhToan;
    }
    
    public void setPhuongThucThanhToan(String phuongThucThanhToan) {
        this.phuongThucThanhToan = phuongThucThanhToan;
    }
    
    public String getTenKH() {
        return tenKH;
    }
    
    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }
    
    public String getTenNV() {
        return tenNV;
    }
    
    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HoaDon hoaDon = (HoaDon) o;
        return Objects.equals(maHD, hoaDon.maHD);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(maHD);
    }
    
    @Override
    public String toString() {
        return "HoaDon{" +
                "maHD='" + maHD + '\'' +
                ", maKH='" + maKH + '\'' +
                ", maNV='" + maNV + '\'' +
                ", ngayThanhToan=" + ngayThanhToan +
                ", phuongThucThanhToan='" + phuongThucThanhToan + '\'' +
                '}';
    }
}
