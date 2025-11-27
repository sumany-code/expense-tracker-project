package com.example.entity;

import com.example.converter.YearMonthConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.YearMonth;

@Entity
@Table(name = "budgets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Budget {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(optional = false)
    private User user;


    @ManyToOne(optional = false)
    private Category category;


    private BigDecimal limitAmount;
    @Convert(converter = YearMonthConverter.class)
    private YearMonth month;
    private boolean active = true;
}
