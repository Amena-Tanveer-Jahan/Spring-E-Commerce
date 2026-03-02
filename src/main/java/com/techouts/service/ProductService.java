package com.techouts.service;

import com.techouts.model.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(int id);
    List<Product> getAllProductsByCategory(String category);
}
