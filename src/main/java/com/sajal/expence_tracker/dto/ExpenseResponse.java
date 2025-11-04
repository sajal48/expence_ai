package com.sajal.expence_tracker.dto;

import com.sajal.expence_tracker.model.Expense;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ExpenseResponse(
        Long id,
        String description,
        BigDecimal amount,
        String category,
        LocalDateTime date,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    // Factory method to create response from entity
    public static ExpenseResponse from(Expense expense) {
        return new ExpenseResponse(
                expense.getId(),
                expense.getDescription(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getDate(),
                expense.getCreatedAt(),
                expense.getUpdatedAt()
        );
    }
}

