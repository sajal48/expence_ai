package com.sajal.expence_tracker.repository;

import com.sajal.expence_tracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    
    // Find expenses by category
    List<Expense> findByCategory(String category);
    
    // Find expenses between dates
    List<Expense> findByDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    // Find expenses by category and date range
    List<Expense> findByCategoryAndDateBetween(String category, LocalDateTime startDate, LocalDateTime endDate);
    
    // Find expenses greater than amount
    List<Expense> findByAmountGreaterThan(BigDecimal amount);
    
    // Custom query to get total expenses by category
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.category = :category")
    BigDecimal getTotalByCategory(@Param("category") String category);
}

