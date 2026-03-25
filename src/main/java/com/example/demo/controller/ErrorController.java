package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ErrorController {

    @GetMapping("/error")
    public String error(Model model) {
        model.addAttribute("message", "Trang bạn tìm không tồn tại.");
        return "error";
    }
}