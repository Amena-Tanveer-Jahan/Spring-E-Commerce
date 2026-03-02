package com.techouts.repository_implementation;

import com.techouts.model.Cart;
import com.techouts.repository.UserRepository;
import com.techouts.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private final SessionFactory sessionFactory;
    public UserRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Session getSession(){
        return sessionFactory.getCurrentSession();
    }
    @Override
    public void save(User user) {
        Cart cart = new Cart();
        cart.setUsers(user);
        user.setCart(cart);
        getSession().persist(user);
    }

    @Override
    public void update(User user) {
        getSession().merge(user);
    }

    @Override
    public User findById(int id) {
        return getSession().get(User.class, id);
    }

    @Override
    public User findByEmail(String email) {
        return getSession().createQuery("from User where email = :email", User.class)
                .setParameter("email", email)
                .uniqueResult();
    }

    @Override
    public User findByPhnNumber(long phnNumber) {
        return getSession().createQuery("from User where phnNumber = :phnNumber", User.class)
                .setParameter("phnNumber", phnNumber)
                .uniqueResult();
    }
}
