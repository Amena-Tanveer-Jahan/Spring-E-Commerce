package com.techouts.controller;

import com.techouts.model.Cart;
import com.techouts.model.CartItem;
import com.techouts.model.Product;
import com.techouts.model.User;
import com.techouts.service.CartService;
import com.techouts.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {
    private ProductService productService;
    private CartService cartService;
    public CartController(ProductService productService, CartService cartService) {
        this.productService = productService;
        this.cartService=cartService;
    }

    @GetMapping("/cart")
        public String viewCart(HttpSession session, Model model) {
            User user = (User) session.getAttribute("user");
            if(user != null) {
                List<CartItem> items = cartService.getCartItems(user);
                double totalPrice = cartService.getTotalPrice(user);
                model.addAttribute("cartItems", items);
                model.addAttribute("totalPrice", totalPrice);
                model.addAttribute("user", user);
            }
            return "cart";
        }
        //  Add To Cart
        @PostMapping("/cart/add")
        public String addToCart(@RequestParam("productId") int productId, HttpSession session, RedirectAttributes redirectAttributes) {
        Product product = productService.getProductById(productId);
        User user = (User) session.getAttribute("user");
            if (user == null) {
                return "redirect:/login";
            }
            cartService.addToCart(user, product);
            redirectAttributes.addFlashAttribute("message", "Product added to cart successfully!");
            return "redirect:/home";

        }
        @PostMapping("/updateQuantity")
        public String updateQuantity(@RequestParam("item") int cartItemId, @RequestParam("action") String action,HttpSession session) {
            User user = (User) session.getAttribute("user");
            cartService.updateQuantity(user, cartItemId,action);
            return "redirect:/cart";
        }
        // Remove Item From Cart
        @GetMapping("/removeFromCart")
        public String removeFromCart(@RequestParam("productId") int productId, HttpSession session) {
            User user = (User) session.getAttribute("user");
            if (user  != null) {
               cartService.removeFromCart(user, productId);
            }
            return "redirect:/cart";
        }

        // Clear Cart
        @GetMapping("/clear")
        public String clearCart(HttpSession session) {
            session.removeAttribute("cart");
            return "redirect:/cart";
        }
    }

