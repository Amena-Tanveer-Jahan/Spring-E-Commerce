package com.techouts.repository;

import com.techouts.model.CartItem;
import com.techouts.model.Product;
import com.techouts.model.User;
import com.techouts.model.Cart;

import java.util.List;
import java.util.Optional;

public interface CartRepository {
    List<CartItem> getCartItems(User user);
    boolean addToCart(Cart cart, CartItem cartItem);
    Cart getCartByUser(User user);
    Optional<CartItem> findCartIteamByCartIdAndProductByid(int cartId, int productId);
    void updateCart(Cart cart);
    CartItem getCartItemById(int cartItemId);
    CartItem findCartItemByUserAndProductId(User user,int productId);
    void delete(CartItem item);
}
