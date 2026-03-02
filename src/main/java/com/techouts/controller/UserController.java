package com.techouts.controller;

import com.techouts.model.User;
import com.techouts.service.ProductService;
import com.techouts.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;

@Controller
public class UserController {
    private final UserService userService;
    private final ProductService productService;
    private static final List<String> CATEGORIES = List.of("All", "Laptop", "Mobile", "Buds");

    public UserController(UserService userService,ProductService productService) {
        this.userService = userService;
        this.productService = productService;
    }
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(User user, BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors() || user.getPhnNumber() <= 0) {
            redirectAttributes.addFlashAttribute("error", "Enter a valid phone number using digits only.");
            return "redirect:/register";
        }
        if (userService.saveUser(user)) {
            redirectAttributes.addFlashAttribute("message", "Registration successful. Please log in.");
            return "redirect:/login";
        }
        redirectAttributes.addFlashAttribute("error", "Email or phone number already exists.");
        return "redirect:/register";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
/*
    @PostMapping("/login")
    public String login(@RequestParam("email") String email,
                        @RequestParam("password") String password,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {
        User user = userService.authenticate(email, password);
        if (user != null) {
            session.setAttribute("user", user);
            return "redirect:/home";
        }
        redirectAttributes.addFlashAttribute("error", "Invalid email or password");
        return "redirect:/login";
    }*/
    @RequestMapping("/home")
    public String home(@RequestParam(name = "category", required = false, defaultValue = "All") String category,
                       HttpSession session,
                       Principal principal,
                       Model model) {
        if (session.getAttribute("user") == null) {
            if (principal == null) {
                return "redirect:/login";
            }
            User user = userService.findByEmail(principal.getName());
            if (user == null) {
                session.invalidate();
                return "redirect:/login";
            }
            session.setAttribute("user", user);
        }
        model.addAttribute("categories", CATEGORIES);
        model.addAttribute("currentCategory", category);
        if (category.equalsIgnoreCase("All")) {
            model.addAttribute("products", productService.getAllProducts());
        } else {
            model.addAttribute("products", productService.getAllProductsByCategory(category));
        }
        return "home";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        User sessionUser = (User) session.getAttribute("user");
        if (sessionUser == null) {
            return "redirect:/login";
        }
        User user = userService.getUserById(sessionUser.getUserId());
        model.addAttribute("profileUser", user);
        return "profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@RequestParam("userName") String userName,
                                @RequestParam("email") String email,
                                @RequestParam("phnNumber") long phnNumber,
                                @RequestParam(value = "address", required = false) String address,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        User sessionUser = (User) session.getAttribute("user");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        String result = userService.updateProfile(sessionUser.getUserId(), userName, email, phnNumber, address);
        if ("SUCCESS".equals(result)) {
            User updatedUser = userService.getUserById(sessionUser.getUserId());
            session.setAttribute("user", updatedUser);
            redirectAttributes.addFlashAttribute("message", "Profile updated successfully.");
        } else {
            redirectAttributes.addFlashAttribute("error", result);
        }
        return "redirect:/profile";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, HttpServletResponse response){ // invalidate the session
        session.invalidate();
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);
        return "redirect:/login";

    }
}
