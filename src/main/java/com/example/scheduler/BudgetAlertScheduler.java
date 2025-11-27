package com.example.scheduler;

import com.example.repository.BudgetRepository;
import com.example.repository.ExpenseRepository;
import com.example.services.AlertService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class BudgetAlertScheduler {
    private final BudgetRepository budgetRepository;
    private final ExpenseRepository expenseRepository;
    private final AlertService alertService;

    @Value("${app.alert.budget-threshold-percent:80}")
    private int thresholdPercent;

    @Scheduled(cron = "0 * * * * *")
    public void checkBudgets() {
        var budgets = budgetRepository.findAllActive();
        for (var b : budgets) {
            var month = b.getMonth();
            LocalDateTime start = month.atDay(1).atStartOfDay();
            LocalDateTime end = month.atEndOfMonth().atTime(LocalTime.MAX);
            BigDecimal spent = expenseRepository.sumForCategoryAndUser(b.getUser().getId(), b.getCategory().getId(), start, end);
            if (spent == null) spent = BigDecimal.ZERO;
            BigDecimal percent = BigDecimal.ZERO;
            if (b.getLimitAmount() != null && b.getLimitAmount().compareTo(BigDecimal.ZERO) > 0) {
                percent = spent.divide(b.getLimitAmount(), 2, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100));
            }
            if (percent.intValue() >= thresholdPercent) {
                String msg = String.format("You've used %s%% of your %s budget for %s.", percent.intValue(), b.getCategory().getName(), month);
                alertService.createAndSend(b.getUser().getId(), "BUDGET_THRESHOLD", msg);
                log.info("ALERT TRIGGERED → {}", msg);

            }
        }

    }
}
