package com.site.category_service.service;

import com.site.category_service.dto.CategoryRequestDTO;
import com.site.category_service.dto.CategoryResponseDTO;
import com.site.category_service.model.Category;
import com.site.category_service.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import com.site.category_service.exception.ResourceNotFoundException;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public CategoryResponseDTO addCategory(CategoryRequestDTO categoryDTO) {
        Category category = new Category();
        category.setName(categoryDTO.getName());
        category.setDescription(categoryDTO.getDescription());
        Category savedCategory = repository.save(category);
        return convertToDTO(savedCategory);
    }

    public List<CategoryResponseDTO> getAllCategories() {
        return repository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public CategoryResponseDTO getCategoryById(Long id) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
        return convertToDTO(category);

    }

    public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO categoryDTO) {
        Category existingCategory = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
        existingCategory.setName(categoryDTO.getName());
        existingCategory.setDescription(categoryDTO.getDescription());
        Category updatedCategory = repository.save(existingCategory);

        return convertToDTO(updatedCategory);

    }

    public void deleteCategory(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Category not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    private CategoryResponseDTO convertToDTO(Category category) {
        CategoryResponseDTO responseDTO = new CategoryResponseDTO();
        responseDTO.setId(category.getId());
        responseDTO.setName(category.getName());
        responseDTO.setDescription(category.getDescription());

        return responseDTO;
    }
}
