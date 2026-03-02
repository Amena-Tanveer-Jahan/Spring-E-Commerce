package com.techouts.repository_implementation;

import com.techouts.repository.ProductRepository;
import com.techouts.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class ProductRepositoryImpl implements ProductRepository {
    private SessionFactory sessionFactory;
    public ProductRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory=sessionFactory;
    }
    public Session getSession(){
        return  sessionFactory.getCurrentSession();
    }
    @Override
    public List<Product> findAll() {
        return getSession()
                .createQuery("from Product",Product.class)
                .list();
    }

    @Override
    public Product findById(int id) {
        return getSession().get(Product.class,id);
    }

    @Override
    public List<Product> findByCategory(String category) {
        return getSession()
                .createQuery("from Product where category=:category",Product.class)
                .setParameter("category",category)
                .list();

    }

}
