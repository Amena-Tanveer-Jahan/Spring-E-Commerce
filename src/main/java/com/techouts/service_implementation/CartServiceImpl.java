package com.techouts.service_implementation;

import com.techouts.model.Cart;
import com.techouts.model.CartItem;
import com.techouts.model.Product;
import com.techouts.model.User;
import com.techouts.repository.CartRepository;
import com.techouts.repository.ProductRepository;
import com.techouts.repository.UserRepository;
import com.techouts.service.CartService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    public CartServiceImpl(CartRepository cartRepository, UserRepository userRepository,ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.userRepository=userRepository;
        this.productRepository=productRepository;
    }
    @Override
    public List<CartItem> getCartItems(User user) {
        return cartRepository.getCartItems(user);
    }

    @Override
    public void  addToCart(User user, Product product) {
        Cart cart=cartRepository.getCartByUser(user);
        if(cart==null || user==null)return;
        Optional<CartItem> existingItem=cartRepository.findCartIteamByCartIdAndProductByid(cart.getCartId(),product.getProductId());
        if(existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + 1);
            cartRepository.updateCart(cart);
        }else{
            CartItem newItem=new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(1);
            cart.getItems().add(newItem);
            cartRepository.addToCart(cart,newItem);
        }
    }

    @Override
    public void updateQuantity(User user, int itemId,String action) {
        Cart cart = cartRepository.getCartByUser(user);
        CartItem item=cartRepository.getCartItemById(itemId);
        if (cart == null && item==null) return ;
        if(action.equals("increase")){
            item.setQuantity(item.getQuantity() + 1);
            cartRepository.updateCart(cart);
        }else if(action.equals("decrease")&&item.getQuantity()>1){
            item.setQuantity(item.getQuantity() - 1);
            cartRepository.updateCart(cart);
        } else if (action.equals("decrease")&&item.getQuantity()==1){
            removeFromCart(user, item.getProduct().getProductId());

        }
    }
    @Override
    public Cart getCartByUser(User user) {
        return cartRepository.getCartByUser(user);
    }
    @Override
    public double getTotalPrice(User user){
        List<CartItem> items = getCartItems(user);
        return items.stream()
                .mapToDouble(i -> i.getProduct().getPrice() * i.getQuantity())
                .sum();
    }

    @Override
    public void removeFromCart(User user, int productId) {
        CartItem item = cartRepository.findCartItemByUserAndProductId(user,productId);
        if (item != null) {
            cartRepository.delete(item);
        }
    }
}

