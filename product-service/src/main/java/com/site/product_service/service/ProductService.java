package com.site.product_service.service;

import com.site.product_service.dto.CategoryResponseDTO;
import com.site.product_service.dto.ProductRequestDTO;
import com.site.product_service.dto.ProductResponseDTO;
import com.site.product_service.dto.SupplierResponseDTO;
import com.site.product_service.exception.DependencyServiceException;
import com.site.product_service.model.Product;
import com.site.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import com.site.product_service.exception.ResourceNotFoundException;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;
    private final RestClient categoryRestClient;
    private final RestClient supplierRestClient;


    public ProductService(ProductRepository repository, @Qualifier("categoryRestClient") RestClient categoryRestClient, @Qualifier("supplierRestClient") RestClient supplierRestClient) {
        this.repository = repository;
        this.categoryRestClient = categoryRestClient;
        this.supplierRestClient = supplierRestClient;
    }

    public ProductResponseDTO addProduct(ProductRequestDTO productDTO) {

        validateReferences(
                productDTO.getCategoryId(),
                productDTO.getSupplierId());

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
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
        return convertToDTO(product);
    }

    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO productDTO) {
        Product existingProduct = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));

        validateReferences(
                productDTO.getCategoryId(),
                productDTO.getSupplierId());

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

    private void validateReferences(Long categoryId, Long supplierId) {
        try {
            categoryRestClient.get()
                    .uri("/categories/{id}", categoryId)
                    .retrieve()
                    .body(CategoryResponseDTO.class);

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Category not found with ID: " + categoryId);

        } catch (RestClientException ex) {
            throw new DependencyServiceException(
                    "Category Service is currently unavailable.");
        }

        try {
            supplierRestClient.get()
                    .uri("/suppliers/{id}", supplierId)
                    .retrieve()
                    .body(SupplierResponseDTO.class);

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Supplier not found with ID: " + supplierId);

        } catch (RestClientException ex) {
            throw new DependencyServiceException(
                    "Supplier Service is currently unavailable.");
        }
    }


    public ProductResponseDTO restockProduct(Long id, Integer quantity) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));

        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Restock quantity must be greater than zero.");
        }
        product.setQuantity(product.getQuantity() + quantity);

        return convertToDTO(repository.save(product));
    }


    public ProductResponseDTO recordSale(Long id, Integer quantity) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));

        if (!"Active".equalsIgnoreCase(product.getStatus())) {
            throw new IllegalArgumentException(
                    "Cannot sell an inactive product.");
        }
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException(
                    "Sale quantity must be greater than zero.");
        }
        if (product.getQuantity() < quantity) {
            throw new IllegalArgumentException(
                    "Insufficient stock available.");
        }
        product.setQuantity(product.getQuantity() - quantity);

        return convertToDTO(repository.save(product));
    }


    public ProductResponseDTO deactivateProduct(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
        product.setStatus("Inactive");

        return convertToDTO(repository.save(product));
    }

    public ProductResponseDTO activateProduct(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
        product.setStatus("Active");

        return convertToDTO(repository.save(product));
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
