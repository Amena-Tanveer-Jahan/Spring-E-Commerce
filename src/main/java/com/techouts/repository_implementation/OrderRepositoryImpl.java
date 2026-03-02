package com.techouts.repository_implementation;

import com.techouts.model.Orders;
import com.techouts.model.User;
import com.techouts.repository.OrderRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    private final SessionFactory sessionFactory;

    public OrderRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public void save(Orders order) {
        getSession().persist(order);
    }

    @Override
    public List<Orders> findByUser(User user) {
        return getSession().createQuery(
                        "select distinct o from Orders o " +
                                "left join fetch o.items i " +
                                "left join fetch i.product " +
                                "where o.users = :user " +
                                "order by o.orderDate desc", Orders.class)
                .setParameter("user", user)
                .getResultList();
    }
}
