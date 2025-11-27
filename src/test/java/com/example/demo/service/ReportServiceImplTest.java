package com.example.demo.service;

import com.example.dto.CategorySpendDto;
import com.example.dto.MonthlySpendDto;
import com.example.repository.ExpenseRepository;
import com.example.serviceImpl.ReportServiceimpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class ReportServiceImplTest {
    @Mock
    private ExpenseRepository expenseRepository;

    @InjectMocks
    private ReportServiceimpl reportService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // ------------------- categorySpend() -----------------------

    @Test
    void testCategorySpend() {
        Long userId = 1L;

        List<CategorySpendDto> mockList = List.of(
                new CategorySpendDto("Food", BigDecimal.valueOf(1200)),
                new CategorySpendDto("Travel", BigDecimal.valueOf(800))
        );

        when(expenseRepository.categorySpend(userId)).thenReturn(mockList);

        List<CategorySpendDto> result = reportService.categorySpend(userId);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Food", result.getFirst().getCategory());
        assertEquals(BigDecimal.valueOf(1200), result.getFirst().getAmount());

        verify(expenseRepository, times(1)).categorySpend(userId);
    }

    // ------------------- getMonthlySpend() -----------------------

    @Test
    void testGetMonthlySpend() {
        Long userId = 1L;

        List<MonthlySpendDto> mockList = List.of(
                new MonthlySpendDto("2025-01", BigDecimal.valueOf(5000)),
                new MonthlySpendDto("2025-02", BigDecimal.valueOf(4500))
        );

        when(expenseRepository.monthlySpend(userId)).thenReturn(mockList);

        List<MonthlySpendDto> result = reportService.getMonthlySpend(userId);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("2025-01", result.getFirst().getYearMonth());
        assertEquals(BigDecimal.valueOf(5000), result.getFirst().getAmount());

        verify(expenseRepository, times(1)).monthlySpend(userId);
    }

    // ------------------- sumForCategoryAndUser() -----------------------

    @Test
    void testSumForCategoryAndUser() {
        Long userId = 1L;
        Long categoryId = 2L;
        LocalDateTime from = LocalDateTime.now().minusDays(10);
        LocalDateTime to = LocalDateTime.now();

        BigDecimal expectedTotal = BigDecimal.valueOf(2500);

        when(expenseRepository.sumForCategoryAndUser(userId, categoryId, from, to))
                .thenReturn(expectedTotal);

        BigDecimal result = reportService.sumForCategoryAndUser(userId, categoryId, from, to);

        assertNotNull(result);
        assertEquals(expectedTotal, result);

        verify(expenseRepository, times(1))
                .sumForCategoryAndUser(userId, categoryId, from, to);
    }








}
