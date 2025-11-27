package com.example.controller;

import com.example.dto.CategorySpendDto;
import com.example.dto.MonthlySpendDto;
import com.example.service.ReportService;
import com.example.serviceImpl.ReportServiceimpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/expense/track")
@RequiredArgsConstructor
@Slf4j
public class ReportController {
    private final ReportServiceimpl reportServiceimpl;

    @GetMapping("/category")
    public List<CategorySpendDto> getCategoryWiseReport(@RequestParam Long userId) {
        log.info("Fetching category-wise spend for user={}", userId);
        return reportServiceimpl.categorySpend(userId);
    }

    @GetMapping("/monthly")
     public List<MonthlySpendDto>getMonthlyWiseSpend(@RequestParam Long userId){
        log.info("Fetching monthly-wise spend for user={}", userId);
        return reportServiceimpl.getMonthlySpend(userId);
        }

    @GetMapping("/totalsum")
        public BigDecimal getTotalSumForCategoryAndUser(
                @RequestParam Long userId, @RequestParam Long categoryId, @RequestParam LocalDateTime from, @RequestParam LocalDateTime to){
        log.info("total sum for user={},category={}",userId,categoryId);
        return reportServiceimpl.sumForCategoryAndUser(userId,categoryId,from,to);

    }
}
