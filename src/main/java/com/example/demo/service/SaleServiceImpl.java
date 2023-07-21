package com.example.demo.service;

import com.example.demo.domain.*;
import com.example.demo.repositories.ProductPartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.repositories.SaleRepository;
import com.example.demo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class SaleServiceImpl implements SaleService {

    @Autowired
    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;
    private final ProductPartRepository productPartRepository;

    @Autowired
    public SaleServiceImpl(SaleRepository saleRepository, ProductRepository productRepository, ProductPartRepository productPartRepository) {
        this.saleRepository = saleRepository;
        this.productRepository = productRepository;
        this.productPartRepository = productPartRepository;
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

    @Override
    public boolean productHasSales(Long productId) {
        // Check SaleRepository to see if there are sales for this product. True or False.

        List<Sale> sales = saleRepository.findAllByProduct_Id(productId);
        return !sales.isEmpty();
    }


    @Override
    public Report getDailySalesReport(LocalDate date, Principal principal) {
        User user = userRepository.findByUsername(principal.getName());
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.plusDays(1).atStartOfDay();
        return generateReport(startOfDay, endOfDay, user);
    }


    public Report getWeeklySalesReport(LocalDate weekEnd, Principal principal) {
        User user = userRepository.findByUsername(principal.getName());
        LocalDateTime endOfWeek = weekEnd.plusDays(1).atStartOfDay();  // adding 1 to include today in the report
        LocalDateTime startOfWeek = weekEnd.minusDays(6).atStartOfDay();
        return generateReport(startOfWeek, endOfWeek, user);
    }


    @Override
    public Report getMonthlySalesReport(YearMonth month, Principal principal) {
        User user = userRepository.findByUsername(principal.getName());
        LocalDateTime startOfMonth = month.atDay(1).atStartOfDay();
        LocalDateTime endOfMonth = month.plusMonths(1).atDay(1).atStartOfDay();
        return generateReport(startOfMonth, endOfMonth, user);
    }

    @Override
    public Report getYearlySalesReport(Year year, Principal principal) {
        User user = userRepository.findByUsername(principal.getName());
        LocalDateTime startOfYear = year.atDay(1).atStartOfDay();
        LocalDateTime endOfYear = year.plusYears(1).atDay(1).atStartOfDay();
        return generateReport(startOfYear, endOfYear, user);
    }

    private Report generateReport(LocalDateTime start, LocalDateTime end, User user) {
        Report report = new Report();
        report.setStartTime(start);
        report.setEndTime(end);

        List<Sale> sales = saleRepository.findAllBySaleDateTimeBetweenAndUser(start, end, user);
        report.setSales(sales);

        Map<Product, Long> productCounts = sales.stream()
                .collect(Collectors.groupingBy(Sale::getProduct, Collectors.counting()));
        report.setProductCounts(productCounts);

        Map<Product, Double> productSales = productCounts.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getKey().getPrice() * entry.getValue()));
        report.setProductSales(productSales);

        double totalSales = productSales.values().stream().mapToDouble(Double::doubleValue).sum();
        report.setTotalSales(totalSales);

        // Calculate total quantity sold
        long totalQuantitySold = productCounts.values().stream().mapToLong(Long::longValue).sum();
        report.setTotalQuantitySold(totalQuantitySold);

        // Calculate total parts used
        Map<Part, Integer> totalPartsUsed = new HashMap<>();

        // For each product sold in the specified timeframe:
        for (Map.Entry<Product, Long> productSale : productCounts.entrySet()) {
            Product product = productSale.getKey();
            long quantitySold = productSale.getValue();

            // Get associated parts from the product_part table
            List<ProductPart> productParts = productPartRepository.findByProduct(product);

            // For each associated part in the product:
            for (ProductPart productPart : productParts) {
                Part part = productPart.getPart();
                int existingQuantity = totalPartsUsed.getOrDefault(part, 0);
                int additionalQuantity = (int) (quantitySold * productPart.getQuantity());
                totalPartsUsed.put(part, existingQuantity + additionalQuantity);
            }
        }

        report.setTotalPartsUsed(totalPartsUsed);

        return report;
    }

}

