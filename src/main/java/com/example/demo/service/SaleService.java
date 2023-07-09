package com.example.demo.service;

import com.example.demo.domain.Sale;

import java.util.List;

public interface SaleService {
    List<Sale> getAllSales();
    Sale getSaleById(Long id);
    Sale saveSale(Sale sale);
}
