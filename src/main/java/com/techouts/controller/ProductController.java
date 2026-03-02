package com.techouts.controller;

import com.techouts.model.Product;
import com.techouts.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ProductController {
    private final ProductService productService;
    private static final List<String> CATEGORIES = List.of("All", "Laptop", "Mobile", "Buds");

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public String home(@RequestParam(name = "category", defaultValue = "All") String category, Model model) {
        model.addAttribute("categories", CATEGORIES);
        model.addAttribute("currentCategory", category);
        if (category.equalsIgnoreCase("All")) {
            model.addAttribute("products", productService.getAllProducts());
        } else {
            model.addAttribute("products", productService.getAllProductsByCategory(category));
        }
        return "index";
    }

    @GetMapping("/products")
    public String getAllproducts() {
        return "redirect:/?category=All";
    }

    @GetMapping("/product/{productId}")
    public String productDetails(@PathVariable("productId") int id, Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        Product product = productService.getProductById(id);
        model.addAttribute("product", product);
        return "product-details";
    }
}
