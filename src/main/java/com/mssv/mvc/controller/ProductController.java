package com.mssv.mvc.controller;

import com.mssv.mvc.entity.Product;
import com.mssv.mvc.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.server.servlet.Session;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public String getAllProducts(Model model) {
        List<Product> productList = productService.getProducts();
        model.addAttribute("productList", productList);
        return "product";
    }
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("product", new Product());
        return "product-form";
    }
    @PostMapping("/save")
    public String saveProduct(Product product, HttpSession session) {
        session.removeAttribute("message");
        session.removeAttribute("error");
        try {
            String message = productService.addProduct(product);
            session.setAttribute("message", message);
            return "redirect:/product/add";
        }
        catch (Exception e) {
            session.setAttribute("error", e.getMessage());
            return "redirect:/product/add";
        }
    }
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id, HttpSession session) {
        session.removeAttribute("message");
        session.removeAttribute("error");
        try {
            productService.deleteProduct(id);
            session.setAttribute("message", "Product deleted successfully");
            return "redirect:/product";
        }
        catch (Exception e) {
            session.setAttribute("error", e.getMessage());
            return "redirect:/product";
        }
    }
    @GetMapping("edit/{id}")
    public String showForm(Model model, @PathVariable int id) {
        model.addAttribute("product", productService.getProduct(id));
        return "product-form-edit";
    }
    @PostMapping("/save-update")
    public String saveProductUpdate(Product product, HttpSession session) {
        session.removeAttribute("message");
        session.removeAttribute("error");
        try {
            productService.addProduct(product);
            session.setAttribute("message", "Update successfully");
            return "redirect:/product";
        }
        catch (Exception e) {
            session.setAttribute("error", e.getMessage());
            return "redirect:/product";
        }
    }
    @GetMapping("view/{id}")
    public String showProduct(Model model, @PathVariable int id) {
        model.addAttribute("product", productService.getProduct(id));
        return "product-form-view";
    }
}
