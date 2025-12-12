package com.test2.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.test2.model.HoaDon;
import com.test2.service.IHoaDonService;

@Controller
@RequestMapping("/search")
public class SearchController {
    
    private final IHoaDonService hoaDonService;
    
    @Autowired
    public SearchController(IHoaDonService hoaDonService) {
        this.hoaDonService = hoaDonService;
    }
    
    @GetMapping
    public String showSearchForm(Model model) {
        return "search";
    }
    
    @GetMapping("/result")
    public String searchHoaDon(
            @RequestParam(required = false) String tenKH,
            @RequestParam(required = false) String tenNV,
            @RequestParam(required = false) String ngayThanhToan,
            Model model) {
        
        List<HoaDon> results = hoaDonService.searchHoaDon(tenKH, tenNV, ngayThanhToan);
        
        model.addAttribute("hoaDonList", results);
        model.addAttribute("tenKH", tenKH);
        model.addAttribute("tenNV", tenNV);
        model.addAttribute("ngayThanhToan", ngayThanhToan);
        
        return "search";
    }
}
