package com.site.supplier_service.dto;

import lombok.Data;

@Data
public class SupplierResponseDTO {
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String address;
    private String country;
}
