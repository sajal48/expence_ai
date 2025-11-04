package com.sajal.expence_tracker.ai.controller;

import com.sajal.expence_tracker.ai.config.AIConfig;
import com.sajal.expence_tracker.ai.tool.DBTool;
import com.sajal.expence_tracker.ai.tool.DateTimeTool;
import com.sajal.expence_tracker.ai.util.ImageValidator;
import com.sajal.expence_tracker.dto.ExpenseRequests;
import com.sajal.expence_tracker.service.ExpenseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * AI-powered expense query controller using Spring AI.
 * Allows natural language queries about expenses using the DBTool and DateTimeTool.
 */
@RestController
@RequestMapping("/api/ai/expenses")
public class AIExpenseController {

    private static final Logger logger = LoggerFactory.getLogger(AIExpenseController.class);

    private final ChatClient chatClient;
    private final ChatClient visionChatClient;
    private final DBTool dbTool;
    private final DateTimeTool dateTimeTool;
    private final ExpenseService expenseService;

    @Value("${spring.ai.ollama.vision.model}")
    private String visionModelName;

    public AIExpenseController(@Qualifier("chatClient") ChatClient chatClient,
                               @Qualifier("visionChatClient") ChatClient visionChatClient,
                               DBTool dbTool,
                               DateTimeTool dateTimeTool,
                               ExpenseService expenseService) {
        this.chatClient = chatClient;
        this.visionChatClient = visionChatClient;
        this.dbTool = dbTool;
        this.dateTimeTool = dateTimeTool;
        this.expenseService = expenseService;
        logger.info("AI Expense Controller initialized with chat and vision clients");
    }

    /**
     * Chat endpoint for natural language expense queries and operations.
     * Examples:
     * - "What's today's date?"
     * - "Show me all my expenses"
     * - "What's my total spending?"
     * - "Show expenses in the Food category"
     * - "What's my total spending on Transport?"
     * - "Add a new expense for lunch at $25 in Food category today"
     * - "Update expense 1 to $30"
     * - "Delete expense with ID 5"
     */
    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> request) {
        String userMessage = request.get("message");
        logger.info("Received AI chat request: {}", userMessage);

        String response = chatClient
                .prompt()
                .user(userMessage)
                .tools(dbTool, dateTimeTool)
                .call()
                .content();

        logger.info("AI response generated successfully");
        return Map.of("response", response);
    }

    /**
     * Extract expense information from an image (receipt, bill, invoice) and add to database.
     * Uses AI vision model to analyze the image and extract expense details.
     *
     * @param image The image file (receipt, bill, invoice, etc.)
     * @return Response containing extracted expense information and database operation result
     */
    @PostMapping("/extract-from-image")
    public ResponseEntity<Map<String, Object>> extractExpenseFromImage(
            @RequestParam("image") MultipartFile image) {

        logger.info("Received image upload for expense extraction: {}", image.getOriginalFilename());

        // Validate and process image
        ImageValidator.ValidationResult validationResult = ImageValidator.validateAndProcess(image);

        if (!validationResult.isValid()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", validationResult.errorMessage()));
        }

        try {
            // Call vision model to extract expense information
            logger.info("Calling vision model ({}) to extract expense information...", visionModelName);
            ExpenseRequests expenseRequests = visionChatClient.prompt()
                    .user(u -> u
                            .text(AIConfig.VISION_PROMPT)
                            .media(MimeTypeUtils.parseMimeType(validationResult.contentType()),
                                   validationResult.imageResource())
                    )
                    .call()
                    .entity(ExpenseRequests.class);

            logger.info("Vision model response: {}", expenseRequests);

            if (expenseRequests == null || expenseRequests.expenseRequests() == null) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Failed to extract expense information from image"));
            }

            logger.info("Creating {} expense(s) from image", expenseRequests.expenseRequests().size());
            expenseRequests.expenseRequests().forEach(expenseService::createExpense);

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Expenses created successfully!",
                    "count", expenseRequests.expenseRequests().size()
            ));

        } catch (Exception e) {
            logger.error("Error processing image for expense extraction", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to process image: " + e.getMessage()));
        }
    }

}

