package com.example.events.dto;

import com.example.events.model.OrderStatus;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderDto {

    @Data
    public static class CreateRequest {
        @NotBlank(message = "customerId is required")
        private String customerId;

        @NotBlank(message = "productId is required")
        private String productId;

        @NotNull @Min(value = 1, message = "quantity must be at least 1")
        private Integer quantity;

        @NotNull @DecimalMin(value = "0.01", message = "totalAmount must be positive")
        private BigDecimal totalAmount;
    }

    @Data
    public static class UpdateStatusRequest {
        @NotNull(message = "status is required")
        private OrderStatus status;
    }

    @Data
    public static class Response {
        private String id;
        private String customerId;
        private String productId;
        private Integer quantity;
        private BigDecimal totalAmount;
        private OrderStatus status;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}
