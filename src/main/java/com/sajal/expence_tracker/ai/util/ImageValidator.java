package com.sajal.expence_tracker.ai.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * Utility class for validating and processing image files.
 * Provides validation for file size, type, and conversion to ByteArrayResource.
 */
public class ImageValidator {

    private static final Logger logger = LoggerFactory.getLogger(ImageValidator.class);
    
    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10MB
    private static final String IMAGE_CONTENT_TYPE_PREFIX = "image/";

    /**
     * Result of image validation containing either the processed image or an error message.
     */
    public record ValidationResult(
            boolean isValid,
            ByteArrayResource imageResource,
            String contentType,
            String errorMessage
    ) {
        public static ValidationResult success(ByteArrayResource imageResource, String contentType) {
            return new ValidationResult(true, imageResource, contentType, null);
        }

        public static ValidationResult error(String errorMessage) {
            return new ValidationResult(false, null, null, errorMessage);
        }
    }

    /**
     * Validates and processes an uploaded image file.
     * 
     * @param image The uploaded image file
     * @return ValidationResult containing either the processed image or error message
     */
    public static ValidationResult validateAndProcess(MultipartFile image) {
        try {
            // Check if file is empty
            if (image.isEmpty()) {
                logger.warn("Received empty image file");
                return ValidationResult.error("Image file is empty");
            }

            // Check file size
            if (image.getSize() > MAX_FILE_SIZE) {
                logger.warn("Image file too large: {} bytes (max: {} bytes)", 
                        image.getSize(), MAX_FILE_SIZE);
                return ValidationResult.error(
                        String.format("Image file too large. Maximum size is %dMB", MAX_FILE_SIZE / (1024 * 1024)));
            }

            // Validate content type
            String contentType = image.getContentType();
            if (contentType == null || !contentType.startsWith(IMAGE_CONTENT_TYPE_PREFIX)) {
                logger.warn("Invalid content type: {}", contentType);
                return ValidationResult.error("Invalid file type. Please upload an image file");
            }

            logger.info("Processing image: {} (size: {} bytes, type: {})",
                    image.getOriginalFilename(), image.getSize(), contentType);

            // Convert to ByteArrayResource
            byte[] imageBytes = image.getBytes();
            ByteArrayResource imageResource = new ByteArrayResource(imageBytes);

            return ValidationResult.success(imageResource, contentType);

        } catch (IOException e) {
            logger.error("Error reading image file: {}", image.getOriginalFilename(), e);
            return ValidationResult.error("Failed to read image file: " + e.getMessage());
        }
    }

    /**
     * Checks if the file is a valid image based on content type.
     * 
     * @param contentType The content type to check
     * @return true if valid image type, false otherwise
     */
    public static boolean isValidImageType(String contentType) {
        return contentType != null && contentType.startsWith(IMAGE_CONTENT_TYPE_PREFIX);
    }

    /**
     * Checks if the file size is within the allowed limit.
     * 
     * @param fileSize The file size in bytes
     * @return true if within limit, false otherwise
     */
    public static boolean isValidFileSize(long fileSize) {
        return fileSize > 0 && fileSize <= MAX_FILE_SIZE;
    }
}

