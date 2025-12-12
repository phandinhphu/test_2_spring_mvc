package com.test2.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.test2.dto.HoaDonRequest;
import com.test2.model.ChiTietHoaDon;
import com.test2.model.HoaDon;
import com.test2.model.KhachHang;
import com.test2.model.NhanVien;
import com.test2.model.SanPham;
import com.test2.service.IHoaDonService;

@Controller
@RequestMapping("/hoadon")
public class HoaDonController {
    
    private final IHoaDonService hoaDonService;
    
    @Autowired
    public HoaDonController(IHoaDonService hoaDonService) {
        this.hoaDonService = hoaDonService;
    }
    
    // Hiển thị form tạo hóa đơn
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        List<KhachHang> khachHangList = hoaDonService.getAllKhachHang();
        List<NhanVien> nhanVienList = hoaDonService.getAllNhanVien();
        List<SanPham> sanPhamList = hoaDonService.getAllSanPham();
        
        model.addAttribute("khachHangList", khachHangList);
        model.addAttribute("nhanVienList", nhanVienList);
        model.addAttribute("sanPhamList", sanPhamList);
        
        return "hoadon-form";
    }
    
    // Xử lý tạo hóa đơn
    @PostMapping("/create")
    public String createHoaDon(
            @RequestParam String maKH,
            @RequestParam String maNV,
            @RequestParam String phuongThucThanhToan,
            @RequestParam(value = "tenSanPham", required = false) List<String> tenSanPhamList,
            @RequestParam(value = "soLuong", required = false) List<String> soLuongList,
            RedirectAttributes redirectAttributes) {
        
        try {
            // Validate input
            if (maKH == null || maKH.trim().isEmpty() ||
                maNV == null || maNV.trim().isEmpty() ||
                phuongThucThanhToan == null || phuongThucThanhToan.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Vui lòng điền đầy đủ thông tin!");
                return "redirect:/hoadon/create";
            }
            
            if (tenSanPhamList == null || tenSanPhamList.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Vui lòng chọn ít nhất 1 sản phẩm!");
                return "redirect:/hoadon/create";
            }
            
            // Tạo danh sách chi tiết hóa đơn
            List<ChiTietHoaDon> chiTietList = new ArrayList<>();
            for (int i = 0; i < tenSanPhamList.size(); i++) {
                String maSP = tenSanPhamList.get(i);
                if (maSP != null && !maSP.trim().isEmpty()) {
                    int soLuong = Integer.parseInt(soLuongList.get(i));
                    
                    if (soLuong > 0) {
                        ChiTietHoaDon ct = new ChiTietHoaDon();
                        ct.setMaSP(maSP);
                        ct.setSoLuong(soLuong);
                        chiTietList.add(ct);
                    }
                }
            }
            
            if (chiTietList.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Vui lòng chọn ít nhất 1 sản phẩm với số lượng > 0!");
                return "redirect:/hoadon/create";
            }
            
            // Tạo DTO
            HoaDonRequest request = new HoaDonRequest(maKH, maNV, phuongThucThanhToan, chiTietList);
            
            // Tạo hóa đơn
            boolean success = hoaDonService.createHoaDon(request);
            
            if (success) {
                redirectAttributes.addFlashAttribute("success", "Tạo hóa đơn thành công!");
                return "redirect:/";
            } else {
                redirectAttributes.addFlashAttribute("error", "Không thể tạo hóa đơn. Vui lòng kiểm tra lại số lượng sản phẩm!");
                return "redirect:/hoadon/create";
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            return "redirect:/hoadon/create";
        }
    }
    
    // Xem chi tiết hóa đơn
    @GetMapping("/detail")
    public String viewDetail(@RequestParam String maHD, Model model) {
        HoaDon hoaDon = hoaDonService.getHoaDonById(maHD);
        List<ChiTietHoaDon> chiTietList = hoaDonService.getChiTietHoaDon(maHD);
        
        // Tính tổng tiền
        double tongTien = 0;
        for (ChiTietHoaDon ct : chiTietList) {
            tongTien += ct.getThanhTien();
        }
        
        model.addAttribute("hoaDon", hoaDon);
        model.addAttribute("chiTietList", chiTietList);
        model.addAttribute("tongTien", tongTien);
        
        return "hoadon-detail";
    }
    
    // Xóa hóa đơn
    @PostMapping("/delete")
    public String deleteHoaDon(@RequestParam String maHD, RedirectAttributes redirectAttributes) {
        boolean success = hoaDonService.deleteHoaDon(maHD);
        
        if (success) {
            redirectAttributes.addFlashAttribute("success", "Xóa hóa đơn thành công!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Không thể xóa hóa đơn!");
        }
        
        return "redirect:/";
    }
}
