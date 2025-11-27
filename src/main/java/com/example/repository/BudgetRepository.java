package com.example.repository;

import com.example.entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BudgetRepository extends JpaRepository<Budget,Long> {

    @Query("SELECT b FROM Budget b WHERE b.active = true")
    List<Budget> findAllActive();
     }
