package com.example.demo.repositories;

import com.example.demo.domain.Product;
import com.example.demo.domain.ProductPart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductPartRepository extends JpaRepository<ProductPart, Long> {
    List<ProductPart> findByProductId(Long productId);
    ProductPart findByProductIdAndPartId(Long productId, Long partId);
    List<ProductPart> findByProduct(Product product);
}
