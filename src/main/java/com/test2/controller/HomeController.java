package com.test2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.test2.service.IHoaDonService;

@Controller
public class HomeController {
    
    private final IHoaDonService hoaDonService;
    
    @Autowired
    public HomeController(IHoaDonService hoaDonService) {
        this.hoaDonService = hoaDonService;
    }
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("hoaDonList", hoaDonService.getAllHoaDon());
        return "index";
    }
}
