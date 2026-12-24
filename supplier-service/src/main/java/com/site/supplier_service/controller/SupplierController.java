package com.site.supplier_service.controller;

import com.site.supplier_service.dto.SupplierRequestDTO;
import com.site.supplier_service.dto.SupplierResponseDTO;
import com.site.supplier_service.model.Supplier;
import com.site.supplier_service.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/suppliers")
public class SupplierController {
    private final SupplierService service;

    public SupplierController(SupplierService service) {
        this.service = service;
    }

    @PostMapping
    public SupplierResponseDTO addSupplier(@Valid @RequestBody SupplierRequestDTO supplierDTO) {
        return service.addSupplier(supplierDTO);
    }

    @GetMapping
    public List<SupplierResponseDTO> getAllSuppliers() {
        return service.getAllSuppliers();
    }

    @GetMapping("/{id}")
    public SupplierResponseDTO getSupplierById(@PathVariable Long id) {
        return service.getSupplierById(id);
    }

    @PutMapping("/{id}")
    public SupplierResponseDTO updateSupplier(@PathVariable Long id, @Valid @RequestBody SupplierRequestDTO supplierDTO) {
        return service.updateSupplier(id, supplierDTO);
    }

    @DeleteMapping("/{id}")
    public String deleteSupplier(@PathVariable Long id) {
        service.deleteSupplier(id);
        return "Supplier deleted successfully";
    }
}
