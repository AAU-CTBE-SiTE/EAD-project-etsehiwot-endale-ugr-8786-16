package com.site.product_service.controller;

import com.site.product_service.dto.ProductRequestDTO;
import com.site.product_service.dto.ProductResponseDTO;
import com.site.product_service.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ProductResponseDTO addProduct(@Valid @RequestBody ProductRequestDTO productDTO) {
        return service.addProduct(productDTO);
    }

    @GetMapping
    public List<ProductResponseDTO> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductResponseDTO getProductById(@PathVariable Long id) {
        return service.getProductById(id);
    }

    @PutMapping("/{id}")
    public ProductResponseDTO updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO productDTO) {
        return service.updateProduct(id, productDTO);
    }

    @PutMapping("/{id}/restock")
    public ProductResponseDTO restockProduct(@PathVariable Long id, @RequestParam Integer quantity) {
        return service.restockProduct(id, quantity);
    }

    @PutMapping("/{id}/sell")
    public ProductResponseDTO recordSale(@PathVariable Long id, @RequestParam Integer quantity) {
        return service.recordSale(id, quantity);
    }

    @PutMapping("/{id}/deactivate")
    public ProductResponseDTO deactivateProduct(@PathVariable Long id) {
        return service.deactivateProduct(id);
    }

    @PutMapping("/{id}/activate")
    public ProductResponseDTO activateProduct(@PathVariable Long id) {
        return service.activateProduct(id);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }
}
