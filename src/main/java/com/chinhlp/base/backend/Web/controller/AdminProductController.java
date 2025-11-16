package com.chinhlp.base.backend.Web.controller;

import com.chinhlp.base.backend.dto.DeleteProductRequest;
import com.chinhlp.base.backend.dto.PostProductRequest;
import com.chinhlp.base.backend.dto.ProductForm;
import com.chinhlp.base.backend.entitys.Product;
import com.chinhlp.base.backend.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    private final ProductService service;

    public AdminProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        List<Product> products = service.getAll();
        model.addAttribute("products", products);
        model.addAttribute("form", new ProductForm());
        return "admin/products"; // Trỏ đến templates/admin/products.html
    }

    @PostMapping
    public String create(@ModelAttribute("form") ProductForm form) {
        Product p = new Product();
        p.setName(form.getName());
        p.setPrice(form.getPrice());
        service.create(p);
        return "redirect:/admin/products";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.deleteItem(id);
        return "redirect:/admin/products";
    }
}