package com.example.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MonthlySpendDto {
    private String yearMonth; // e.g. 2025-11
    private BigDecimal amount;
}
