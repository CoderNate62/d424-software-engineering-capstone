package com.example.demo.domain;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class Report {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private List<Sale> sales;
    private Map<Product, Long> productCounts;
    private Map<Product, Double> productSales;
    private double totalSales;
    private long totalQuantitySold;
    private Map<Part, Integer> totalPartsUsed;

    // Getters and setters for all fields

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public List<Sale> getSales() {
        return sales;
    }

    public void setSales(List<Sale> sales) {
        this.sales = sales;
    }

    public Map<Product, Long> getProductCounts() {
        return productCounts;
    }

    public void setProductCounts(Map<Product, Long> productCounts) {
        this.productCounts = productCounts;
    }

    public Map<Product, Double> getProductSales() {
        return productSales;
    }

    public void setProductSales(Map<Product, Double> productSales) {
        this.productSales = productSales;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(double totalSales) {
        this.totalSales = totalSales;
    }

    public long getTotalQuantitySold() {
        return totalQuantitySold;
    }

    public void setTotalQuantitySold(long totalQuantitySold) {
        this.totalQuantitySold = totalQuantitySold;
    }

    public Map<Part, Integer> getTotalPartsUsed() {
        return totalPartsUsed;
    }

    public void setTotalPartsUsed(Map<Part, Integer> totalPartsUsed) {
        this.totalPartsUsed = totalPartsUsed;
    }
}

