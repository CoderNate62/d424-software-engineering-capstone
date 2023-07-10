package com.example.demo.service;

import com.example.demo.domain.ProductPart;
import com.example.demo.repositories.ProductPartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductPartService {

    private final ProductPartRepository productPartRepository;

    @Autowired
    public ProductPartService(ProductPartRepository productPartRepository) {
        this.productPartRepository = productPartRepository;
    }

    public ProductPart save(ProductPart productPart) {
        return productPartRepository.save(productPart);
    }

    public List<ProductPart> findByProductId(Long productId) {
        return productPartRepository.findByProductId(productId);
    }

    public ProductPart findByProductIdAndPartId(Long productId, Long partId) {
        return productPartRepository.findByProductIdAndPartId(productId, partId);
    }

    public ProductPart updateQuantity(Long productId, Long partId, Integer quantity) {
        ProductPart productPart = findByProductIdAndPartId(productId, partId);
        productPart.setQuantity(quantity);
        return productPartRepository.save(productPart);
    }


}
