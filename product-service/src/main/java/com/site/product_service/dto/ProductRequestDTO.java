package com.site.product_service.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProductRequestDTO {

    @NotBlank(message = "Product name is required")
    @Size(max = 100, message = "Product name cannot exceed 100 characters")
    private String name;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @NotNull(message = "Product price is required")
    @Positive(message = "Price must be greater than zero")
    private Double price;

    @NotNull(message = "Product quantity is required")
    @PositiveOrZero(message = "Quantity cannot be negative")
    private Integer quantity;

    @NotNull(message = "Category ID is required")
    @Positive(message = "Category ID must be greater than zero")
    private Long categoryId;

    @NotNull(message = "Supplier ID is required")
    @Positive(message = "Supplier ID must be greater than zero")
    private Long supplierId;

    @NotBlank(message = "Product source is required")
    private String source;

    @NotBlank(message = "Product status is required")
    private String status;
}
