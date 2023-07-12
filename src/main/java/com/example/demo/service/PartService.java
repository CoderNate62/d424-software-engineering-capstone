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
public interface PartService {
    public List<Part> findAll();
    public Part findById(int theId);
    public void save (Part thePart);
    public void deleteById(int theId);

    public List<Part> listAll(String keyword);

    public List<Part> findByUserId(Long userId);

    void updateProductInv(Product product, int newInv);

    public List<Part> findByUserIdAndKeyword(Long userId, String keyword);
}
