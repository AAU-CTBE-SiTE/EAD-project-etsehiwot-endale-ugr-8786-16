package com.site.supplier_service.service;

import com.site.supplier_service.dto.SupplierRequestDTO;
import com.site.supplier_service.dto.SupplierResponseDTO;
import com.site.supplier_service.model.Supplier;
import com.site.supplier_service.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import com.site.supplier_service.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {
    private final SupplierRepository repository;

    public SupplierService(SupplierRepository repository) {
        this.repository = repository;
    }

    public SupplierResponseDTO addSupplier(SupplierRequestDTO supplierDTO) {
        Supplier supplier = new Supplier();
        supplier.setName(supplierDTO.getName());
        supplier.setEmail(supplierDTO.getEmail());
        supplier.setPhone(supplierDTO.getPhone());
        supplier.setAddress(supplierDTO.getAddress());
        supplier.setCountry(supplierDTO.getCountry());
        Supplier savedSupplier = repository.save(supplier);

        return convertToDTO(savedSupplier);
    }

    public List<SupplierResponseDTO> getAllSuppliers() {
        return repository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public SupplierResponseDTO getSupplierById(Long id) {
        Supplier supplier = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with ID: " + id));
        return convertToDTO(supplier);
    }

    public SupplierResponseDTO updateSupplier(Long id, SupplierRequestDTO supplierDTO) {
        Supplier existingSupplier = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with ID: " + id));
        existingSupplier.setName(supplierDTO.getName());
        existingSupplier.setEmail(supplierDTO.getEmail());
        existingSupplier.setPhone(supplierDTO.getPhone());
        existingSupplier.setAddress(supplierDTO.getAddress());
        existingSupplier.setCountry(supplierDTO.getCountry());
        Supplier updatedSupplier = repository.save(existingSupplier);

        return convertToDTO(updatedSupplier);
    }

    public void deleteSupplier(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Supplier not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    private SupplierResponseDTO convertToDTO(Supplier supplier) {
        SupplierResponseDTO responseDTO = new SupplierResponseDTO();
        responseDTO.setId(supplier.getId());
        responseDTO.setName(supplier.getName());
        responseDTO.setEmail(supplier.getEmail());
        responseDTO.setPhone(supplier.getPhone());
        responseDTO.setAddress(supplier.getAddress());
        responseDTO.setCountry(supplier.getCountry());

        return responseDTO;
    }
}
