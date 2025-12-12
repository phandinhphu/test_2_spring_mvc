package com.test2.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.test2.dto.HoaDonRequest;
import com.test2.model.ChiTietHoaDon;
import com.test2.model.HoaDon;
import com.test2.model.KhachHang;
import com.test2.model.NhanVien;
import com.test2.model.SanPham;
import com.test2.repository.IChiTietHoaDonRepository;
import com.test2.repository.IHoaDonRepository;
import com.test2.repository.IKhachHangRepository;
import com.test2.repository.INhanVienRepository;
import com.test2.repository.ISanPhamRepository;

@Service
@Transactional
public class HoaDonService implements IHoaDonService {
    
    private final IHoaDonRepository hoaDonRepository;
    private final IChiTietHoaDonRepository chiTietHoaDonRepository;
    private final IKhachHangRepository khachHangRepository;
    private final INhanVienRepository nhanVienRepository;
    private final ISanPhamRepository sanPhamRepository;
    
    @Autowired
    public HoaDonService(IHoaDonRepository hoaDonRepository,
                         IChiTietHoaDonRepository chiTietHoaDonRepository,
                         IKhachHangRepository khachHangRepository,
                         INhanVienRepository nhanVienRepository,
                         ISanPhamRepository sanPhamRepository) {
        this.hoaDonRepository = hoaDonRepository;
        this.chiTietHoaDonRepository = chiTietHoaDonRepository;
        this.khachHangRepository = khachHangRepository;
        this.nhanVienRepository = nhanVienRepository;
        this.sanPhamRepository = sanPhamRepository;
    }
    
    @Override
    public List<HoaDon> getAllHoaDon() {
        return hoaDonRepository.findAll();
    }
    
    @Override
    public HoaDon getHoaDonById(String maHD) {
        return hoaDonRepository.findById(maHD);
    }
    
    @Override
    public List<ChiTietHoaDon> getChiTietHoaDon(String maHD) {
        return chiTietHoaDonRepository.findByMaHD(maHD);
    }
    
    @Override
    public boolean createHoaDon(HoaDonRequest request) {
        try {
            // Validate
            if (request == null) {
                return false;
            }
            if (request.getMaKH() == null || request.getMaKH().trim().isEmpty()) {
                return false;
            }
            if (request.getMaNV() == null || request.getMaNV().trim().isEmpty()) {
                return false;
            }
            if (request.getPhuongThucThanhToan() == null || request.getPhuongThucThanhToan().trim().isEmpty()) {
                return false;
            }
            if (request.getChiTietList() == null || request.getChiTietList().isEmpty()) {
                return false;
            }
            
            // Kiểm tra số lượng sản phẩm
            for (ChiTietHoaDon ct : request.getChiTietList()) {
                SanPham sp = sanPhamRepository.findById(ct.getMaSP());
                if (sp == null || sp.getSoLuong() < ct.getSoLuong() || ct.getSoLuong() <= 0) {
                    return false;
                }
            }
            
            // Generate mã hóa đơn
            String maHD = "HD" + System.currentTimeMillis();
            
            // Tạo hóa đơn
            HoaDon hoaDon = new HoaDon();
            hoaDon.setMaHD(maHD);
            hoaDon.setMaKH(request.getMaKH());
            hoaDon.setMaNV(request.getMaNV());
            hoaDon.setNgayThanhToan(new Date());
            hoaDon.setPhuongThucThanhToan(request.getPhuongThucThanhToan());
            
            hoaDonRepository.insert(hoaDon);
            
            // Thêm chi tiết hóa đơn và cập nhật số lượng sản phẩm
            for (ChiTietHoaDon ct : request.getChiTietList()) {
                ct.setMaHD(maHD);
                chiTietHoaDonRepository.insert(ct);
                sanPhamRepository.updateStock(ct.getMaSP(), ct.getSoLuong());
            }
            
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Lỗi khi tạo hóa đơn: " + e.getMessage());
        }
    }
    
    @Override
    public boolean deleteHoaDon(String maHD) {
        try {
            // Xóa chi tiết trước
            chiTietHoaDonRepository.deleteByMaHD(maHD);
            // Xóa hóa đơn
            hoaDonRepository.delete(maHD);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public List<HoaDon> searchHoaDon(String tenKH, String tenNV, String ngayThanhToan) {
        return hoaDonRepository.searchByCustomer(tenKH, tenNV, ngayThanhToan);
    }
    
    @Override
    public List<KhachHang> getAllKhachHang() {
        return khachHangRepository.findAll();
    }
    
    @Override
    public List<NhanVien> getAllNhanVien() {
        return nhanVienRepository.findAll();
    }
    
    @Override
    public List<SanPham> getAllSanPham() {
        return sanPhamRepository.findAll();
    }
}
