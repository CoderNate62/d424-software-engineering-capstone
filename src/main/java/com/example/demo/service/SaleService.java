package com.example.demo.service;

import com.example.demo.domain.Sale;
import com.example.demo.domain.Report;
import com.example.demo.domain.User;

import java.security.Principal;
import java.time.LocalDate;
import java.time.Year;
import java.time.YearMonth;
import java.util.List;

public interface SaleService {
    List<Sale> getAllSales();
    Sale getSaleById(Long id);
    Sale saveSale(Sale sale);
    boolean productHasSales(Long productId);

    Report getDailySalesReport(LocalDate date, Principal principal);
    Report getWeeklySalesReport(LocalDate weekStart, Principal principal);
    Report getMonthlySalesReport(YearMonth month, Principal principal);
    Report getYearlySalesReport(Year year, Principal principal);

}
