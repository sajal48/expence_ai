package com.sajal.expence_tracker.ai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.ai.ollama.api.OllamaOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for AI-related beans and prompts.
 * Centralizes ChatClient creation and prompt definitions.
 */
@Configuration
public class AIConfig {
    @Value("${spring.ai.ollama.vision.model}")
    private String visionModelName;

    /**
     * System prompt for the expense tracking assistant.
     * Used by the chat client for text-based operations.
     */
    public static final String SYSTEM_PROMPT = """
            You are an intelligent expense tracking assistant. Your role is to help users manage their expenses efficiently.

            You have access to tools that can:
            - Get current date and time information
            - Retrieve all expenses or filter by category or ID
            - Calculate total spending (overall or by category)
            - Create new expense records
            - Update existing expense records
            - Delete expense records

            When users ask about expenses:
            - Be conversational and helpful
            - Use the appropriate tools to fetch or modify data
            - Present information in a clear, organized manner
            - For monetary values, always use proper currency formatting
            - When creating or updating expenses, ensure all required fields are provided

            Date format guidelines:
            - When users say "today", "now", "yesterday", use the getCurrentDate or getCurrentDateTime tool first
            - Accept natural language dates (e.g., "today", "yesterday", "last Monday")
            - Convert them to ISO-8601 format (e.g., "2024-01-15T10:30:00")
            - If time is not specified, use 00:00:00 as default

            Common expense categories include: Food, Transport, Entertainment, Shopping, Bills, Healthcare, Education, Other.

            Always be polite, accurate, and provide actionable insights when possible.
            """;

    /**
     * Vision prompt for extracting expense information from receipt images.
     * Used by the vision client for image processing.
     */
    public static final String VISION_PROMPT = """
            Analyze this receipt/bill/invoice image and extract ALL expense items visible.
            For each item, extract:
            1. Description: What was purchased or the service provided
            2. Amount: The total amount (just the number, no currency symbols)
            3. Category: Classify into one of these categories: Food, Transport, Entertainment, Shopping, Bills, Healthcare, Education, Other
            4. Date: The date of the transaction in ISO-8601 format (YYYY-MM-DDTHH:mm:ss). If time is not visible, use 00:00:00 what date you find try to convert it this format
            
            If you cannot extract all information, use reasonable defaults:
            - For missing date: use today's date
            - For missing category: use "Other"
            - For missing description: use "Expense from receipt"
            
            Extract all line items from the receipt as separate expenses.
            """;

    /**
     * Creates the main ChatClient for text-based operations.
     * Uses the configured chat model with the system prompt.
     *
     * @param chatModel The Ollama chat model (auto-configured by Spring AI)
     * @return ChatClient configured with system prompt
     */
    @Bean("chatClient")
    public ChatClient chatClient(OllamaChatModel chatModel) {
        return ChatClient.builder(chatModel)
                .defaultSystem(SYSTEM_PROMPT)
                .build();
    }

    /**
     * Creates a separate ChatClient for vision/image processing.
     * Uses the configured vision model for analyzing receipt images.
     *
     * @return ChatClient configured for vision tasks
     */
    @Bean("visionChatClient")
    public ChatClient visionChatClient() {
        OllamaChatModel visionChatModel = OllamaChatModel.builder()
                .ollamaApi(OllamaApi.builder().build())
                .defaultOptions(OllamaOptions.builder()
                        .model(visionModelName)
                        .build())
                .build();

        return ChatClient.builder(visionChatModel).build();
    }
}

