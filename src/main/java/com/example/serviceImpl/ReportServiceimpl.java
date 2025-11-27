package com.example.serviceImpl;

import com.example.dto.CategorySpendDto;
import com.example.dto.MonthlySpendDto;
import com.example.repository.ExpenseRepository;
import com.example.service.ReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReportServiceimpl implements ReportService {
    private final ExpenseRepository expenseRepository;

    @Override
    public List<CategorySpendDto> categorySpend(Long userId) {
        log.info("Generating category-wise report for user={}", userId);
        return expenseRepository.categorySpend(userId);
    }

    @Override
    public List<MonthlySpendDto> getMonthlySpend(Long userId) {
        log.info("Generating monthly spend report for user={}", userId);
        return expenseRepository.monthlySpend(userId);

    }

    @Override
    public BigDecimal sumForCategoryAndUser(Long userId, Long categoryId, LocalDateTime from, LocalDateTime to) {
        return expenseRepository.sumForCategoryAndUser(userId,categoryId,from,to);

    }


}
