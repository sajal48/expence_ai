package com.sajal.expence_tracker.ai.tool;

import com.sajal.expence_tracker.dto.ExpenseRequest;
import com.sajal.expence_tracker.dto.ExpenseResponse;
import com.sajal.expence_tracker.service.ExpenseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Database Tool for Spring AI to manage expense data in the database.
 * This tool provides AI-powered CRUD operations for expenses using functional programming.
 */
@Component
public class DBTool {

    private static final Logger logger = LoggerFactory.getLogger(DBTool.class);

    private final ExpenseService expenseService;

    public DBTool(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    /**
     * Get all expenses from the database
     */
    @Tool(description = "Get all expenses from the database")
    public String getAllExpenses() {
        logger.info("AI Tool: Getting all expenses");
        return getAllExpensesResponse();
    }

    /**
     * Get expenses by category
     */
    @Tool(description = "Get expenses filtered by category")
    public String getExpensesByCategory(
            @ToolParam(description = "The category to filter by (e.g., 'Food', 'Transport', 'Entertainment')") String category) {
        logger.info("AI Tool: Getting expenses by category: {}", category);
        return getExpensesByCategoryResponse(category);
    }

    /**
     * Get a specific expense by ID
     */
    @Tool(description = "Get a specific expense by its ID")
    public String getExpenseById(
            @ToolParam(description = "The ID of the expense to retrieve") Long expenseId) {
        logger.info("AI Tool: Getting expense by ID: {}", expenseId);
        return getExpenseByIdResponse(expenseId);
    }

    /**
     * Get total of all expenses
     */
    @Tool(description = "Calculate the total amount of all expenses")
    public String getTotalExpenses() {
        logger.info("AI Tool: Calculating total expenses");
        return getTotalExpensesResponse();
    }

    /**
     * Get total expenses by category
     */
    @Tool(description = "Calculate the total amount of expenses for a specific category")
    public String getTotalByCategory(
            @ToolParam(description = "The category to calculate total for") String category) {
        logger.info("AI Tool: Calculating total for category: {}", category);
        return getTotalByCategoryResponse(category);
    }

    /**
     * Create a new expense
     */
    @Tool(description = "Create a new expense in the database")
    public String createExpense(
            @ToolParam(description = "Description of the expense") String description,
            @ToolParam(description = "Amount of the expense (positive number)") BigDecimal amount,
            @ToolParam(description = "Category of the expense (e.g., 'Food', 'Transport')") String category,
            @ToolParam(description = "Date of the expense in ISO-8601 format (e.g., '2024-01-15T10:30:00')") String date) {
        logger.info("AI Tool: Creating expense - {}, {}, {}, {}", description, amount, category, date);
        return createExpenseResponse(description, amount, category, date);
    }

    /**
     * Update an existing expense
     */
    @Tool(description = "Update an existing expense in the database")
    public String updateExpense(
            @ToolParam(description = "ID of the expense to update") Long expenseId,
            @ToolParam(description = "New description of the expense") String description,
            @ToolParam(description = "New amount of the expense") BigDecimal amount,
            @ToolParam(description = "New category of the expense") String category,
            @ToolParam(description = "New date of the expense in ISO-8601 format") String date) {
        logger.info("AI Tool: Updating expense ID {} - {}, {}, {}, {}", expenseId, description, amount, category, date);
        return updateExpenseResponse(expenseId, description, amount, category, date);
    }

    /**
     * Delete an expense
     */
    @Tool(description = "Delete an expense from the database")
    public String deleteExpense(
            @ToolParam(description = "ID of the expense to delete") Long expenseId) {
        logger.info("AI Tool: Deleting expense ID: {}", expenseId);
        return deleteExpenseResponse(expenseId);
    }

    /**
     * Get all expenses using functional approach
     */
    private String getAllExpensesResponse() {
        logger.debug("Fetching all expenses for AI");
        
        return expenseService.getAllExpenses()
                .stream()
                .map(this::formatExpenseResponse)
                .collect(Collectors.joining("\n", 
                        "All Expenses:\n", 
                        "\nTotal count: " + expenseService.getAllExpenses().size()));
    }

    /**
     * Get expenses by category using functional approach
     */
    private String getExpensesByCategoryResponse(String category) {
        if (category == null || category.isBlank()) {
            return "Error: Category is required for 'by_category' query type";
        }

        logger.debug("Fetching expenses for category: {}", category);
        
        List<ExpenseResponse> expenses = expenseService.getExpensesByCategory(category);
        
        if (expenses.isEmpty()) {
            return String.format("No expenses found for category: %s", category);
        }

        return expenses.stream()
                .map(this::formatExpenseResponse)
                .collect(Collectors.joining("\n", 
                        String.format("Expenses in category '%s':\n", category), 
                        String.format("\nTotal count: %d", expenses.size())));
    }

    /**
     * Get expense by ID using functional approach
     */
    private String getExpenseByIdResponse(Long expenseId) {
        if (expenseId == null) {
            return "Error: Expense ID is required for 'by_id' query type";
        }

        logger.debug("Fetching expense with ID: {}", expenseId);
        
        return expenseService.getExpenseById(expenseId)
                .map(expense -> "Expense Details:\n" + formatExpenseResponse(expense))
                .orElse(String.format("No expense found with ID: %d", expenseId));
    }

    /**
     * Get total of all expenses using functional approach
     */
    private String getTotalExpensesResponse() {
        logger.debug("Calculating total expenses for AI");
        
        BigDecimal total = expenseService.getTotalExpenses();
        long count = expenseService.getAllExpenses().size();
        
        return String.format("Total Expenses: $%.2f across %d expense(s)", total, count);
    }

    /**
     * Get total by category using functional approach
     */
    private String getTotalByCategoryResponse(String category) {
        if (category == null || category.isBlank()) {
            return "Error: Category is required for 'total_by_category' query type";
        }

        logger.debug("Calculating total for category: {}", category);
        
        BigDecimal total = expenseService.getTotalByCategory(category);
        long count = expenseService.getExpensesByCategory(category).size();
        
        return String.format("Total for category '%s': $%.2f across %d expense(s)", 
                category, total, count);
    }

    /**
     * Create a new expense using functional approach
     */
    private String createExpenseResponse(String description, BigDecimal amount, String category, String date) {
        logger.debug("Creating new expense via AI tool");

        // Validate required fields
        if (description == null || description.isBlank()) {
            return "Error: Description is required to create an expense";
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return "Error: Valid positive amount is required to create an expense";
        }
        if (category == null || category.isBlank()) {
            return "Error: Category is required to create an expense";
        }
        if (date == null || date.isBlank()) {
            return "Error: Date is required to create an expense";
        }

        try {
            LocalDateTime expenseDate = parseDate(date);
            ExpenseRequest expenseRequest = new ExpenseRequest(
                    description,
                    amount,
                    category,
                    expenseDate
            );

            ExpenseResponse response = expenseService.createExpense(expenseRequest);
            return String.format("✓ Expense created successfully!\n%s", formatExpenseResponse(response));
        } catch (DateTimeParseException e) {
            logger.error("Invalid date format: {}", date, e);
            return String.format("Error: Invalid date format '%s'. Please use ISO format like '2024-01-15T10:30:00'", date);
        } catch (Exception e) {
            logger.error("Error creating expense", e);
            return "Error: Failed to create expense - " + e.getMessage();
        }
    }

    /**
     * Update an existing expense using functional approach
     */
    private String updateExpenseResponse(Long expenseId, String description, BigDecimal amount, String category, String date) {
        logger.debug("Updating expense via AI tool");

        if (expenseId == null) {
            return "Error: Expense ID is required to update an expense";
        }

        // Validate required fields
        if (description == null || description.isBlank()) {
            return "Error: Description is required to update an expense";
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return "Error: Valid positive amount is required to update an expense";
        }
        if (category == null || category.isBlank()) {
            return "Error: Category is required to update an expense";
        }
        if (date == null || date.isBlank()) {
            return "Error: Date is required to update an expense";
        }

        try {
            LocalDateTime expenseDate = parseDate(date);
            ExpenseRequest expenseRequest = new ExpenseRequest(
                    description,
                    amount,
                    category,
                    expenseDate
            );

            return expenseService.updateExpense(expenseId, expenseRequest)
                    .map(response -> String.format("✓ Expense updated successfully!\n%s", formatExpenseResponse(response)))
                    .orElse(String.format("Error: Expense not found with ID: %d", expenseId));
        } catch (DateTimeParseException e) {
            logger.error("Invalid date format: {}", date, e);
            return String.format("Error: Invalid date format '%s'. Please use ISO format like '2024-01-15T10:30:00'", date);
        } catch (Exception e) {
            logger.error("Error updating expense", e);
            return "Error: Failed to update expense - " + e.getMessage();
        }
    }

    /**
     * Delete an expense using functional approach
     */
    private String deleteExpenseResponse(Long expenseId) {
        if (expenseId == null) {
            return "Error: Expense ID is required to delete an expense";
        }

        logger.debug("Deleting expense with ID: {}", expenseId);

        boolean deleted = expenseService.deleteExpense(expenseId);
        return deleted
                ? String.format("✓ Expense with ID %d deleted successfully!", expenseId)
                : String.format("Error: Expense not found with ID: %d", expenseId);
    }

    /**
     * Parse date string to LocalDateTime
     */
    private LocalDateTime parseDate(String dateStr) {
        try {
            return LocalDateTime.parse(dateStr, DateTimeFormatter.ISO_DATE_TIME);
        } catch (DateTimeParseException e) {
            // Try parsing as date only and add default time
            return LocalDateTime.parse(dateStr + "T00:00:00", DateTimeFormatter.ISO_DATE_TIME);
        }
    }

    /**
     * Format a single expense response using functional approach
     */
    private String formatExpenseResponse(ExpenseResponse expense) {
        return String.format(
                "ID: %d | Description: %s | Amount: $%.2f | Category: %s | Date: %s",
                expense.id(),
                expense.description(),
                expense.amount(),
                expense.category(),
                expense.date()
        );
    }
}

