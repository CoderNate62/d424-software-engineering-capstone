package com.example.demo.service;

import com.example.demo.domain.Product;
import com.example.demo.domain.Sale;
import com.example.demo.repositories.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class SaleServiceImpl implements SaleService {

    private final SaleRepository saleRepository;

    @Autowired
    public SaleServiceImpl(SaleRepository saleRepository) {
        this.saleRepository = saleRepository;
    }

    @Override
    public List<Sale> getAllSales() {
        return StreamSupport.stream(saleRepository.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    @Override
    public Sale getSaleById(Long id) {
        return saleRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Sale saveSale(Sale sale) {
        return saleRepository.save(sale);
    }
}
