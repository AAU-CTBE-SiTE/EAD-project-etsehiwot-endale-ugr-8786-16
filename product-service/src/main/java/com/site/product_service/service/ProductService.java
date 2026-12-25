package com.site.product_service.service;

import com.site.product_service.dto.ProductRequestDTO;
import com.site.product_service.dto.ProductResponseDTO;
import com.site.product_service.model.Product;
import com.site.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;
import com.site.product_service.exception.ResourceNotFoundException;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public ProductResponseDTO addProduct(ProductRequestDTO productDTO) {
        Product product = new Product();
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setQuantity(productDTO.getQuantity());
        product.setCategoryId(productDTO.getCategoryId());
        product.setSupplierId(productDTO.getSupplierId());
        product.setSource(productDTO.getSource());
        product.setStatus(productDTO.getStatus());
        Product savedProduct = repository.save(product);

        return convertToDTO(savedProduct);
    }

    public List<ProductResponseDTO> getAllProducts() {
        return repository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public ProductResponseDTO getProductById(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found with ID: " + id));
        return convertToDTO(product);
    }

    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO productDTO) {
        Product existingProduct = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found with ID: " + id));
        existingProduct.setName(productDTO.getName());
        existingProduct.setDescription(productDTO.getDescription());
        existingProduct.setPrice(productDTO.getPrice());
        existingProduct.setQuantity(productDTO.getQuantity());
        existingProduct.setCategoryId(productDTO.getCategoryId());
        existingProduct.setSupplierId(productDTO.getSupplierId());
        existingProduct.setSource(productDTO.getSource());
        existingProduct.setStatus(productDTO.getStatus());
        Product updatedProduct = repository.save(existingProduct);

        return convertToDTO(updatedProduct);
    }

    public void deleteProduct(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    private ProductResponseDTO convertToDTO(Product product) {
        ProductResponseDTO responseDTO = new ProductResponseDTO();
        responseDTO.setId(product.getId());
        responseDTO.setName(product.getName());
        responseDTO.setDescription(product.getDescription());
        responseDTO.setPrice(product.getPrice());
        responseDTO.setQuantity(product.getQuantity());
        responseDTO.setCategoryId(product.getCategoryId());
        responseDTO.setSupplierId(product.getSupplierId());
        responseDTO.setSource(product.getSource());
        responseDTO.setStatus(product.getStatus());

        return responseDTO;
    }
}
