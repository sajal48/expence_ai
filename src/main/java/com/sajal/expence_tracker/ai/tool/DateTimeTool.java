package com.sajal.expence_tracker.ai.tool;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

/**
 * DateTime Tool for Spring AI to provide current date and time information.
 * This tool helps AI understand temporal context for expense operations.
 */
@Component
public class DateTimeTool {

    private static final Logger logger = LoggerFactory.getLogger(DateTimeTool.class);

    /**
     * Get current date and time in ISO-8601 format
     */
    @Tool(description = "Get the current date and time in ISO-8601 format. Use this when users mention 'today', 'now', or need current timestamp.")
    public String getCurrentDateTime() {
        logger.info("AI Tool: Getting current date and time");
        LocalDateTime now = LocalDateTime.now();
        String isoFormat = now.format(DateTimeFormatter.ISO_DATE_TIME);
        String readableFormat = now.format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy 'at' h:mm:ss a"));
        
        return String.format("Current date and time:\n- ISO format: %s\n- Readable: %s", 
                isoFormat, readableFormat);
    }

    /**
     * Get current date only
     */
    @Tool(description = "Get the current date (without time). Useful when users say 'today' for expense dates.")
    public String getCurrentDate() {
        logger.info("AI Tool: Getting current date");
        LocalDate today = LocalDate.now();
        String isoFormat = today.format(DateTimeFormatter.ISO_DATE);
        String dayOfWeek = today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        
        return String.format("Today is %s, %s (ISO format: %s)", 
                dayOfWeek, 
                today.format(DateTimeFormatter.ofPattern("MMMM d, yyyy")),
                isoFormat);
    }

    /**
     * Get current time only
     */
    @Tool(description = "Get the current time (without date)")
    public String getCurrentTime() {
        logger.info("AI Tool: Getting current time");
        LocalDateTime now = LocalDateTime.now();
        String time24h = now.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        String time12h = now.format(DateTimeFormatter.ofPattern("h:mm:ss a"));
        
        return String.format("Current time: %s (24-hour) / %s (12-hour)", time24h, time12h);
    }

    /**
     * Format a date string to ISO-8601 format
     */
    @Tool(description = "Convert a date description to ISO-8601 format for expense operations")
    public String formatDateToISO(
            @ToolParam(description = "Date description like 'today', 'yesterday', or a specific date") String dateDescription) {
        logger.info("AI Tool: Formatting date to ISO: {}", dateDescription);
        
        try {
            LocalDateTime dateTime = parseDateDescription(dateDescription);
            String isoFormat = dateTime.format(DateTimeFormatter.ISO_DATE_TIME);
            return String.format("ISO-8601 format: %s", isoFormat);
        } catch (Exception e) {
            logger.error("Error parsing date description: {}", dateDescription, e);
            return String.format("Error: Could not parse date '%s'. Please provide a valid date.", dateDescription);
        }
    }

    /**
     * Parse natural language date descriptions
     */
    private LocalDateTime parseDateDescription(String description) {
        String lower = description.toLowerCase().trim();
        LocalDateTime now = LocalDateTime.now();
        
        return switch (lower) {
            case "today", "now" -> now;
            case "yesterday" -> now.minusDays(1);
            case "tomorrow" -> now.plusDays(1);
            default -> {
                // Try to parse as ISO format
                try {
                    yield LocalDateTime.parse(description, DateTimeFormatter.ISO_DATE_TIME);
                } catch (Exception e) {
                    // Try date only
                    try {
                        LocalDate date = LocalDate.parse(description, DateTimeFormatter.ISO_DATE);
                        yield date.atStartOfDay();
                    } catch (Exception ex) {
                        throw new IllegalArgumentException("Cannot parse date: " + description);
                    }
                }
            }
        };
    }
}

