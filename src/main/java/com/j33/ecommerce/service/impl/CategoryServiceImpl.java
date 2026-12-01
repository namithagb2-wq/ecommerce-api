
package com.j33.ecommerce.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.j33.ecommerce.entity.Category;
import com.j33.ecommerce.repository.CategoryRepository;
import com.j33.ecommerce.service.CategoryService;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category createCategory(Category category) {

        if (category.getName() == null ||
                category.getName().trim().isEmpty()) {
            throw new RuntimeException("Category name is required");
        }

        String name = category.getName().trim();

        if (categoryRepository.existsByName(name)) {
            throw new RuntimeException("Category already exists");
        }

        category.setName(name);

        return categoryRepository.save(category);
    }

    @Override
    public List<Category> getAllCategories() {

        return categoryRepository.findAll();
    }

    @Override
    public Category getCategoryById(Long id) {

        return categoryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Category not found"));
    }

    @Override
    public Category updateCategory(Long id, Category category) {

        Category existingCategory = getCategoryById(id);

        if (category.getName() == null ||
                category.getName().trim().isEmpty()) {
            throw new RuntimeException("Category name is required");
        }

        String newName = category.getName().trim();

        if (!existingCategory.getName().equalsIgnoreCase(newName)
                && categoryRepository.existsByName(newName)) {
            throw new RuntimeException("Category name already exists");
        }

        existingCategory.setName(newName);
        existingCategory.setDescription(category.getDescription());

        return categoryRepository.save(existingCategory);
    }

    @Override
    public void deleteCategory(Long id) {

        Category category = getCategoryById(id);

        categoryRepository.delete(category);
    }
}
