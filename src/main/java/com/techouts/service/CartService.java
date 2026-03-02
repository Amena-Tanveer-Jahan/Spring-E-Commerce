package com.techouts.service;

import com.techouts.model.Cart;
import com.techouts.model.CartItem;
import com.techouts.model.Product;
import com.techouts.model.User;

import java.util.List;

public interface CartService {
 List<CartItem> getCartItems(User user);
 void addToCart(User user, Product product);
 void updateQuantity(User user,int itemId, String action);
 Cart getCartByUser(User user);
 double getTotalPrice(User user);
 void removeFromCart(User user, int productId);
}
