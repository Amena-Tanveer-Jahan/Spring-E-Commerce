package com.techouts.controller;

import com.techouts.model.CartItem;
import com.techouts.model.Orders;
import com.techouts.model.Product;
import com.techouts.model.User;
import com.techouts.service.CartService;
import com.techouts.service.OrderService;
import com.techouts.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class OrderController {
    private final ProductService productService;
    private final OrderService orderService;
    private final CartService cartService;

    public OrderController(ProductService productService, OrderService orderService, CartService cartService) {
        this.productService = productService;
        this.orderService = orderService;
        this.cartService = cartService;
    }

    @PostMapping("/buyNow")
    public String buyNow(@RequestParam("productId") int productId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        Product product = productService.getProductById(productId);
        if (product == null) {
            return "redirect:/home";
        }
        session.setAttribute("checkoutType", "single");
        session.setAttribute("checkoutProductId", productId);
        return "redirect:/checkout";
    }

    @PostMapping("/checkoutCart")
    public String checkoutCart(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        List<CartItem> cartItems = cartService.getCartItems(user);
        if (cartItems == null || cartItems.isEmpty()) {
            return "redirect:/cart";
        }
        session.setAttribute("checkoutType", "cart");
        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String showCheckout(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        String type = (String) session.getAttribute("checkoutType");
        if (type == null) {
            return "redirect:/cart";
        }

        if ("single".equals(type)) {
            Integer productId = (Integer) session.getAttribute("checkoutProductId");
            if (productId == null) {
                return "redirect:/home";
            }
            Product product = productService.getProductById(productId);
            if (product == null) {
                return "redirect:/home";
            }
            model.addAttribute("checkoutType", type);
            model.addAttribute("product", product);
        } else if ("cart".equals(type)) {
            List<CartItem> cartItems = cartService.getCartItems(user);
            if (cartItems == null || cartItems.isEmpty()) {
                return "redirect:/cart";
            }
            model.addAttribute("checkoutType", type);
            model.addAttribute("cartItems", cartItems);
        } else {
            return "redirect:/home";
        }
        model.addAttribute("savedAddress", user.getAddress());
        return "placeOrder";
    }

    @PostMapping("/confirmOrder")
    public String confirmOrder(
            @RequestParam("address") String address,
            @RequestParam("paymentMethod") String paymentMethod,
            @RequestParam("productIds") int[] productIds,
            @RequestParam("quantities") int[] quantities,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        if (productIds == null || quantities == null || productIds.length == 0 || quantities.length == 0) {
            return "redirect:/checkout";
        }
        String type = (String) session.getAttribute("checkoutType");
        if ("single".equals(type)) {
            Product product = productService.getProductById(productIds[0]);
            if (product != null) {
                orderService.placeSingleProductOrder(user, product, quantities[0], address, paymentMethod);
            }
        } else if ("cart".equals(type)) {
            orderService.placeOrderFromCart(user, address, paymentMethod, productIds, quantities);
        } else {
            return "redirect:/home";
        }

        session.removeAttribute("checkoutType");
        session.removeAttribute("checkoutProductId");
        redirectAttributes.addFlashAttribute("message", "Order placed successfully.");
        return "redirect:/my-orders";
    }

    @GetMapping("/my-orders")
    public String myOrders(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        List<Orders> orders = orderService.getOrdersByUser(user);
        model.addAttribute("orders", orders);
        return "my-orders";
    }
}
