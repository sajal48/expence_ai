package com.sajal.expence_tracker.service;

import com.sajal.expence_tracker.dto.ExpenseRequest;
import com.sajal.expence_tracker.dto.ExpenseResponse;
import com.sajal.expence_tracker.model.Expense;
import com.sajal.expence_tracker.repository.ExpenseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
@Transactional
public class ExpenseService {

    private static final Logger logger = LoggerFactory.getLogger(ExpenseService.class);

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    // Functional mapper from request to entity
    private final Function<ExpenseRequest, Expense> requestToExpense = request ->
            Expense.create(
                    request.description(),
                    request.amount(),
                    request.category(),
                    request.date()
            );

    // Functional mapper from entity to response
    private final Function<Expense, ExpenseResponse> expenseToResponse = ExpenseResponse::from;

    // Create expense using functional approach
    public ExpenseResponse createExpense(ExpenseRequest request) {
        logger.debug("Creating new expense: {}", request);
        
        return Optional.of(request)
                .map(requestToExpense)
                .map(expenseRepository::save)
                .map(expenseToResponse)
                .map(response -> {
                    logger.info("Expense created successfully with ID: {}", response.id());
                    return response;
                })
                .orElseThrow(() -> new RuntimeException("Failed to create expense"));
    }

    // Get all expenses using functional approach
    @Transactional(readOnly = true)
    public List<ExpenseResponse> getAllExpenses() {
        logger.debug("Fetching all expenses");
        
        return expenseRepository.findAll()
                .stream()
                .map(expenseToResponse)
                .peek(response -> logger.debug("Retrieved expense: {}", response.id()))
                .collect(Collectors.toList());
    }

    // Get expense by ID using functional approach
    @Transactional(readOnly = true)
    public Optional<ExpenseResponse> getExpenseById(Long id) {
        logger.debug("Fetching expense with ID: {}", id);
        
        return expenseRepository.findById(id)
                .map(expenseToResponse)
                .map(response -> {
                    logger.info("Found expense with ID: {}", id);
                    return response;
                })
                .or(() -> {
                    logger.warn("Expense not found with ID: {}", id);
                    return Optional.empty();
                });
    }

    // Update expense using functional approach
    public Optional<ExpenseResponse> updateExpense(Long id, ExpenseRequest request) {
        logger.debug("Updating expense with ID: {}", id);
        
        return expenseRepository.findById(id)
                .map(existingExpense -> existingExpense.withUpdates(
                        request.description(),
                        request.amount(),
                        request.category(),
                        request.date()
                ))
                .map(expenseRepository::save)
                .map(expenseToResponse)
                .map(response -> {
                    logger.info("Expense updated successfully with ID: {}", id);
                    return response;
                })
                .or(() -> {
                    logger.warn("Cannot update - expense not found with ID: {}", id);
                    return Optional.empty();
                });
    }

    // Delete expense
    public boolean deleteExpense(Long id) {
        logger.debug("Deleting expense with ID: {}", id);
        
        return expenseRepository.findById(id)
                .map(expense -> {
                    expenseRepository.delete(expense);
                    logger.info("Expense deleted successfully with ID: {}", id);
                    return true;
                })
                .orElseGet(() -> {
                    logger.warn("Cannot delete - expense not found with ID: {}", id);
                    return false;
                });
    }

    // Get expenses by category using functional approach
    @Transactional(readOnly = true)
    public List<ExpenseResponse> getExpensesByCategory(String category) {
        logger.debug("Fetching expenses for category: {}", category);
        
        return expenseRepository.findByCategory(category)
                .stream()
                .map(expenseToResponse)
                .collect(Collectors.toList());
    }

    // Get expenses by date range using functional approach
    @Transactional(readOnly = true)
    public List<ExpenseResponse> getExpensesByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        logger.debug("Fetching expenses between {} and {}", startDate, endDate);
        
        return expenseRepository.findByDateBetween(startDate, endDate)
                .stream()
                .map(expenseToResponse)
                .collect(Collectors.toList());
    }

    // Filter expenses using predicate (functional approach)
    @Transactional(readOnly = true)
    public List<ExpenseResponse> filterExpenses(Predicate<Expense> predicate) {
        logger.debug("Filtering expenses with custom predicate");
        
        return expenseRepository.findAll()
                .stream()
                .filter(predicate)
                .map(expenseToResponse)
                .collect(Collectors.toList());
    }

    // Get total expenses by category
    @Transactional(readOnly = true)
    public BigDecimal getTotalByCategory(String category) {
        logger.debug("Calculating total expenses for category: {}", category);
        
        return Optional.ofNullable(expenseRepository.getTotalByCategory(category))
                .orElse(BigDecimal.ZERO);
    }

    // Get total of all expenses using functional approach
    @Transactional(readOnly = true)
    public BigDecimal getTotalExpenses() {
        logger.debug("Calculating total of all expenses");

        return expenseRepository.findAll()
                .stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

