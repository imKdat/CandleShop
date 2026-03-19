package com.example.demo.controller;

import com.example.demo.entity.Products;
import com.example.demo.service.ProductsService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    ProductsService productsService;

    public AdminController(ProductsService productsService) {
        this.productsService = productsService;
    }
    @GetMapping("/add-product")
    public String addProduct(Model model) {
        Products product = new Products();
        model.addAttribute("product", product);
        return "admin/add-product";
    }
    @PostMapping("/save")
    public String saveOrUpdateProduct(@ModelAttribute @Valid Products product, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            if (product.getId()!= 0) {
                return "admin/update"; // Nếu có ID, quay lại trang cập nhật
            }
            return "admin/add-product"; // Nếu không có ID, quay lại trang thêm mới
        }

        productsService.save(product);

        return "redirect:/admin/home"; // Chuyển hướng về danh sách sản phẩm sau khi lưu
    }

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("productsList", productsService.findAll());
        return "admin/product-list";
    }
    @GetMapping("/delete")
    public String delete(@RequestParam int id) {
        productsService.delete(id);
        return "redirect:/admin/home";
    }
    @GetMapping("/update")
    public String updateProduct(@RequestParam int id,Model model) {
        Products product = productsService.findById(id);
        model.addAttribute("product", product);
        return "admin/update-product";
    }
}
