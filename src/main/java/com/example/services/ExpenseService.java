package com.example.services;

import com.example.entity.Expense;
import com.example.repository.ExpenseRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    public Expense save(Expense e){
        return expenseRepository.save(e);
    }
    public List<Expense> listForUser(Long userId){
        return expenseRepository.findByUserIdOrderByTimestampDesc(userId);
    }
}
