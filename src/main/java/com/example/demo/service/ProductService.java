package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    ProductRepository repo;

    public Product saveProduct(Product p) {
        return repo.save(p);
    }

    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<Product> filterPrice(double min,double max) {
        return repo.findByPriceBetween(min,max);
    }

    public List<Product> sortedProducts() {
        return repo.sortByPrice();
    }

    public List<Product> expensiveProducts(double price) {
        return repo.findExpensiveProducts(price);
    }
}