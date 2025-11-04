package com.sajal.expence_tracker.controller;

import com.sajal.expence_tracker.dto.ExpenseRequest;
import com.sajal.expence_tracker.dto.ExpenseResponse;
import com.sajal.expence_tracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private static final Logger logger = LoggerFactory.getLogger(ExpenseController.class);

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // Create a new expense
    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(@Valid @RequestBody ExpenseRequest request) {
        logger.info("POST /api/expenses - Creating new expense");
        ExpenseResponse response = expenseService.createExpense(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get all expenses
    @GetMapping
    public ResponseEntity<List<ExpenseResponse>> getAllExpenses() {
        logger.info("GET /api/expenses - Fetching all expenses");
        List<ExpenseResponse> expenses = expenseService.getAllExpenses();
        return ResponseEntity.ok(expenses);
    }

    // Get expense by ID
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getExpenseById(@PathVariable Long id) {
        logger.info("GET /api/expenses/{} - Fetching expense by ID", id);
        return expenseService.getExpenseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update expense
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRequest request) {
        logger.info("PUT /api/expenses/{} - Updating expense", id);
        return expenseService.updateExpense(id, request)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete expense
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        logger.info("DELETE /api/expenses/{} - Deleting expense", id);
        boolean deleted = expenseService.deleteExpense(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // Get expenses by category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ExpenseResponse>> getExpensesByCategory(@PathVariable String category) {
        logger.info("GET /api/expenses/category/{} - Fetching expenses by category", category);
        List<ExpenseResponse> expenses = expenseService.getExpensesByCategory(category);
        return ResponseEntity.ok(expenses);
    }

    // Get expenses by date range
    @GetMapping("/date-range")
    public ResponseEntity<List<ExpenseResponse>> getExpensesByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        logger.info("GET /api/expenses/date-range - Fetching expenses between {} and {}", startDate, endDate);
        List<ExpenseResponse> expenses = expenseService.getExpensesByDateRange(startDate, endDate);
        return ResponseEntity.ok(expenses);
    }

    // Get total expenses by category
    @GetMapping("/total/category/{category}")
    public ResponseEntity<BigDecimal> getTotalByCategory(@PathVariable String category) {
        logger.info("GET /api/expenses/total/category/{} - Calculating total for category", category);
        BigDecimal total = expenseService.getTotalByCategory(category);
        return ResponseEntity.ok(total);
    }

    // Get total of all expenses
    @GetMapping("/total")
    public ResponseEntity<BigDecimal> getTotalExpenses() {
        logger.info("GET /api/expenses/total - Calculating total of all expenses");
        BigDecimal total = expenseService.getTotalExpenses();
        return ResponseEntity.ok(total);
    }
}

