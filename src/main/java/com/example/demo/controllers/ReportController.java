package com.example.demo.controllers;

import com.example.demo.domain.Report;
import com.example.demo.domain.User;
import com.example.demo.repositories.UserRepository;
import com.example.demo.service.SaleService;
import com.example.demo.service.ProductPartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.security.Principal;
import java.time.LocalDate;
import java.time.Year;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Controller
public class ReportController {

    private final SaleService saleService;
    private final ProductPartService productPartService;

    private final UserRepository userRepository;

    @Autowired
    public ReportController(SaleService saleService, ProductPartService productPartService, UserRepository userRepository) {
        this.saleService = saleService;
        this.productPartService = productPartService;
        this.userRepository = userRepository;
    }

    @GetMapping("/report/daily")
    public String getDailyReport(Model model, Principal principal) {
        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        Report dailyReport = saleService.getDailySalesReport(LocalDate.now(), principal);
        model.addAttribute("report", dailyReport);

        List<Report> lastTenDaysReports = IntStream.range(0, 10)
                .mapToObj(i -> LocalDate.now().minusDays(i))
                .map(date -> saleService.getDailySalesReport(date, principal))
                .collect(Collectors.toList());
        model.addAttribute("lastTenDaysReports", lastTenDaysReports);

        return "reportdaily";
    }

    @GetMapping("/report/daily/example")
    public String getExampleDailyReport(Model model) {
        List<Integer> lastTenDays = IntStream.range(0, 10).boxed().collect(Collectors.toList());
        model.addAttribute("lastTenDays", lastTenDays);

        return "reportdailyexample";
    }

    @GetMapping("/report/weekly")
    public String getWeeklyReport(Model model, Principal principal) {
        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        Report weeklyReport = saleService.getWeeklySalesReport(LocalDate.now(), principal);
        model.addAttribute("report", weeklyReport);

        List<Report> lastTenWeeksReports = IntStream.range(0, 10)
                .mapToObj(i -> LocalDate.now().minusWeeks(i))
                .map(date -> saleService.getWeeklySalesReport(date, principal))
                .collect(Collectors.toList());
        model.addAttribute("lastTenWeeksReports", lastTenWeeksReports);

        return "reportweekly";
    }

    @GetMapping("/report/weekly/example")
    public String getExampleWeeklyReport(Model model) {
        List<Integer> lastTenWeeks = IntStream.range(0, 10).boxed().collect(Collectors.toList());
        model.addAttribute("lastTenWeeks", lastTenWeeks);

        return "reportweeklyexample";
    }

    @GetMapping("/report/monthly")
    public String getMonthlyReport(Model model, Principal principal) {
        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        Report monthlyReport = saleService.getMonthlySalesReport(YearMonth.now(), principal);
        model.addAttribute("report", monthlyReport);

        List<Report> lastTenMonthsReports = IntStream.range(0, 10)
                .mapToObj(i -> YearMonth.now().minusMonths(i))
                .map(yearMonth -> saleService.getMonthlySalesReport(yearMonth, principal))
                .collect(Collectors.toList());
        model.addAttribute("lastTenMonthsReports", lastTenMonthsReports);

        return "reportmonthly";
    }

    @GetMapping("/report/monthly/example")
    public String getExampleMonthlyReport(Model model) {
        List<Integer> lastTenMonths = IntStream.range(0, 10).boxed().collect(Collectors.toList());
        model.addAttribute("lastTenMonths", lastTenMonths);

        return "reportmonthlyexample";
    }

    @GetMapping("/report/yearly")
    public String getYearlyReport(Model model, Principal principal) {
        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        Report yearlyReport = saleService.getYearlySalesReport(Year.now(), principal);
        model.addAttribute("report", yearlyReport);

        List<Report> lastTenYearsReports = IntStream.range(0, 10)
                .mapToObj(i -> Year.now().minusYears(i))
                .map(year -> saleService.getYearlySalesReport(year, principal))
                .collect(Collectors.toList());
        model.addAttribute("lastTenYearsReports", lastTenYearsReports);

        return "reportyearly";
    }

    @GetMapping("/report/yearly/example")
    public String getExampleYearlyReport(Model model) {
        List<Integer> lastTenYears = IntStream.range(0, 10).boxed().collect(Collectors.toList());
        model.addAttribute("lastTenYears", lastTenYears);

        return "reportyearlyexample";
    }
}
