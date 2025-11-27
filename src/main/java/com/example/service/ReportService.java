package com.example.service;

import com.example.dto.CategorySpendDto;
import com.example.dto.MonthlySpendDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

public interface ReportService {


    List<CategorySpendDto> categorySpend(Long userId);

    List<MonthlySpendDto> getMonthlySpend(Long userId);

    BigDecimal sumForCategoryAndUser(Long userId, Long categoryId, LocalDateTime from, LocalDateTime to);


}
