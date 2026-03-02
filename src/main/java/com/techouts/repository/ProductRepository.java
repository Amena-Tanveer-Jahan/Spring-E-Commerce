package com.techouts.repository;

import com.techouts.model.Product;

import java.util.List;

public interface ProductRepository {
    List<Product> findAll();
    Product findById(int id);
    List<Product> findByCategory(String category);
}
