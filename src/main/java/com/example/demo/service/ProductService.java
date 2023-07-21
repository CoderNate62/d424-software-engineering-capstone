package com.example.demo.service;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;

import java.util.List;

/**
 *
 *
 *
 *
 */
public interface ProductService {
    public List<Product> findAll();
    public Product findById(int theId);
    public void save (Product theProduct);
    public void deleteById(int theId) throws IllegalStateException;
    public List<Product> listAll(String keyword);
    public List<Product> findByUserId(Long userId);

    public List<Product> findByUserIdAndKeyword(Long userId, String keyword);

}
