package com.example.demo.repositories;

import com.example.demo.domain.Sale;
import com.example.demo.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    boolean existsByProduct_Id(Long productId);

    // Find all sales within a specific date range
    @Query("SELECT s FROM Sale s WHERE s.saleDateTime BETWEEN :startDate AND :endDate")
    List<Sale> findAllBetweenDates(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    // Find all sales for a specific product within a specific date range
    @Query("SELECT s FROM Sale s WHERE s.product.id = :productId AND s.saleDateTime BETWEEN :startDate AND :endDate")
    List<Sale> findAllByProductBetweenDates(@Param("productId") Long productId, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    // Find all sales within a specific date range for a specific user
    List<Sale> findAllBySaleDateTimeBetweenAndUser(LocalDateTime start, LocalDateTime end, User user);

    // Find all sales for a specific product
    List<Sale> findAllByProduct_Id(Long productId);
}

