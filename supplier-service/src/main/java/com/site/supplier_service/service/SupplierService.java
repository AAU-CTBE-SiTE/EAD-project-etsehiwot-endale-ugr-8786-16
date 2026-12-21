package com.site.supplier_service.service;

import com.site.supplier_service.model.Supplier;
import com.site.supplier_service.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {

    private final SupplierRepository repository;

    public SupplierService(SupplierRepository repository) {
        this.repository = repository;
    }

    public Supplier addSupplier(Supplier supplier) {
        return repository.save(supplier);
    }

    public List<Supplier> getAllSuppliers() {
        return repository.findAll();
    }

    public Optional<Supplier> getSupplierById(Long id) {
        return repository.findById(id);
    }

    public Supplier updateSupplier(Long id, Supplier supplier) {
        Supplier existingSupplier = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
        existingSupplier.setName(supplier.getName());
        existingSupplier.setEmail(supplier.getEmail());
        existingSupplier.setPhone(supplier.getPhone());
        existingSupplier.setAddress(supplier.getAddress());
        existingSupplier.setCountry(supplier.getCountry());

        return repository.save(existingSupplier);
    }

    public void deleteSupplier(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Supplier not found");
        }
        repository.deleteById(id);
    }
}
