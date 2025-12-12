package com.test2.dto;

import java.util.List;

import com.test2.model.ChiTietHoaDon;

public class HoaDonRequest {
    private String maKH;
    private String maNV;
    private String phuongThucThanhToan;
    private List<ChiTietHoaDon> chiTietList;
    
    public HoaDonRequest() {
    }
    
    public HoaDonRequest(String maKH, String maNV, String phuongThucThanhToan, List<ChiTietHoaDon> chiTietList) {
        this.maKH = maKH;
        this.maNV = maNV;
        this.phuongThucThanhToan = phuongThucThanhToan;
        this.chiTietList = chiTietList;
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
    
    public String getPhuongThucThanhToan() {
        return phuongThucThanhToan;
    }
    
    public void setPhuongThucThanhToan(String phuongThucThanhToan) {
        this.phuongThucThanhToan = phuongThucThanhToan;
    }
    
    public List<ChiTietHoaDon> getChiTietList() {
        return chiTietList;
    }
    
    public void setChiTietList(List<ChiTietHoaDon> chiTietList) {
        this.chiTietList = chiTietList;
    }
    
    @Override
    public String toString() {
        return "HoaDonRequest{" +
                "maKH='" + maKH + '\'' +
                ", maNV='" + maNV + '\'' +
                ", phuongThucThanhToan='" + phuongThucThanhToan + '\'' +
                ", chiTietList=" + chiTietList +
                '}';
    }
}
