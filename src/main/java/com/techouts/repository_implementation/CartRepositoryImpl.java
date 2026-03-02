package com.techouts.repository_implementation;

import com.techouts.model.Cart;
import com.techouts.model.CartItem;
import com.techouts.model.User;
import com.techouts.repository.CartRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CartRepositoryImpl implements CartRepository {
    private SessionFactory sessionFactory;

    public CartRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public List<CartItem> getCartItems(User user) {
        Cart cart = user.getCart();
        return getSession()
                .createQuery("from CartItem c where c.cart=:cart ORDER by c.product.productId", CartItem.class)
                .setParameter("cart", cart)
                .getResultList();
    }

    @Override
    public boolean addToCart(Cart cart, CartItem cartItem) {
        cart.getItems().add(cartItem);
        getSession().merge(cart);
        return true;
    }

    @Override
    public Cart getCartByUser(User user) {
        return getSession().createQuery("from Cart c where c.users=:user", Cart.class)
                .setParameter("user", user)
                .uniqueResult();
    }

    @Override
    public Optional<CartItem> findCartIteamByCartIdAndProductByid(int cartId, int productId) {
        return getSession().createQuery("SELECT ci FROM CartItem ci WHERE ci.cart.cartId = :cartId AND ci.product.productId = :productId", CartItem.class)
                .setParameter("cartId", cartId)
                .setParameter("productId", productId)
                .uniqueResultOptional();
    }
    @Override
    public void updateCart(Cart cart) {
        getSession().merge(cart);
    }
    @Override
    public CartItem getCartItemById(int cartItemId) {
        return getSession().get(CartItem.class, cartItemId);
    }

    @Override
    public CartItem findCartItemByUserAndProductId(User user, int productId) {
        return getSession().createQuery("SELECT ci FROM CartItem ci WHERE ci.cart.users = :user AND ci.product.productId = :productId", CartItem.class)
                .setParameter("user", user)
                .setParameter("productId", productId)
                .uniqueResult();
    }

    @Override
    public void delete(CartItem item) {
        getSession().remove(item);

    }
}
