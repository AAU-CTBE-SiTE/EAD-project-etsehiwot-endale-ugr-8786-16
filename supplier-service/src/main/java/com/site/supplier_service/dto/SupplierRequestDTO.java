package com.site.supplier_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SupplierRequestDTO {

    @NotBlank(message = "Supplier name is required")
    @Size(max = 100, message = "Supplier name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Supplier email is required")
    @Email(message = "Please provide a valid email address")
    private String email;

    @NotBlank(message = "Supplier phone is required")
    @Size(max = 20, message = "Phone number cannot exceed 20 characters")
    private String phone;

    @NotBlank(message = "Supplier address is required")
    @Size(max = 255, message = "Address cannot exceed 255 characters")
    private String address;

    @NotBlank(message = "Supplier country is required")
    @Size(max = 100, message = "Country cannot exceed 100 characters")
    private String country;
}
