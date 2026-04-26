package com.re.session15_bai4.controller;

import com.re.session15_bai4.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/discount")
    public String showForm() {
        return "discount-form";
    }

    @PostMapping("/discount")
    public String applyDiscount(@RequestParam String categoryName,
                                @RequestParam double discount,
                                Model model) {
        try {
            String message = productService.applyDiscount(categoryName, discount);
            model.addAttribute("success", message);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "discount-form";
    }
}