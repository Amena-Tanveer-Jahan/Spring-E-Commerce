package com.techouts.service_implementation;

import com.techouts.repository.ProductRepository;
import com.techouts.model.Product;
import com.techouts.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@Transactional
public class ProductServiceImpl implements ProductService {
    private ProductRepository productRepository;
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository=productRepository;
    }
    @Override
    public List<Product> getAllProducts() {
       return productRepository.findAll();
    }

    @Override
    public Product getProductById(int id) {
        return productRepository.findById(id);
    }

    @Override
    public List<Product> getAllProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }
}
