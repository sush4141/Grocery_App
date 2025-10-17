package com.example.grocery.service;

import com.example.grocery.model.Product;
import com.example.grocery.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> all() { return repo.findAll(); }
    public Product get(Long id) { return repo.findById(id).orElseThrow(); }
    public Product save(Product p) { return repo.save(p); }
}
