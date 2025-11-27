package com.example.repository;

import com.example.dto.CategorySpendDto;
import com.example.dto.MonthlySpendDto;
import com.example.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense,Long> {
//    List<Expense> findByUserIdAndTimestampBetween(Long userId, LocalDateTime from, LocalDateTime to);
//    @Query("SELECT FUNCTION('date_trunc','month', e.timestamp) as month, SUM(e.amount) FROM Expense e WHERE e.user.id = :userId AND e.timestamp BETWEEN :from AND :to GROUP BY month ORDER BY month")
//    List<Object[]> sumByMonth(@Param("userId") Long userId, @Param("from") LocalDateTime from, @Param("to") LocalDateTime to);
//    @Query("SELECT e.category.name, SUM(e.amount) FROM Expense e WHERE e.user.id = :userId AND e.timestamp BETWEEN :from AND :to GROUP BY e.category.name")
//    List<Object[]>sumByCategory(@Param("userId")Long userId, @Param("from")LocalDateTime from,@Param("to")LocalDateTime to);
    List<Expense>findByUserIdOrderByTimestampDesc(Long userId);
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user.id = :userId AND e.category.id = :categoryId AND e.timestamp BETWEEN :from AND :to")
    BigDecimal sumForCategoryAndUser(@Param("userId")Long userId, @Param("categoryId")Long categoryId,
                                 @Param("from")LocalDateTime from, @Param("to")LocalDateTime to);
    @Query("""
    SELECT new com.example.dto.MonthlySpendDto(  \s
        '2025-11',
        SUM(e.amount)
    )
    FROM Expense e
    WHERE e.user.id = :userId
    GROUP BY FUNCTION('DATE_FORMAT', e.timestamp, '%Y-%m')
    ORDER BY FUNCTION('DATE_FORMAT', e.timestamp, '%Y-%m')
""")
    List<MonthlySpendDto>monthlySpend(@Param("userId")Long userId);
    @Query("SELECT new com.example.dto.CategorySpendDto(e.category.name, SUM(e.amount)) " +
            "FROM Expense e WHERE e.user.id = :userId GROUP BY e.category.name")
    List<CategorySpendDto>categorySpend(@Param("userId")Long userId);





//FUNCTION('DATE_FORMAT', e.timestamp, '%Y-%m'),

}
