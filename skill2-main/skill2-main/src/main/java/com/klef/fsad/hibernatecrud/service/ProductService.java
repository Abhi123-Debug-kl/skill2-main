package com.klef.fsad.hibernatecrud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.hibernatecrud.model.Product;
import com.klef.fsad.hibernatecrud.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public Product addProduct(Product p) {
        return repo.save(p);
    }

    public Product getProduct(int id) {
        return repo.findById(id).orElse(null);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product updateProduct(Product p) {
        return repo.save(p);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }
}