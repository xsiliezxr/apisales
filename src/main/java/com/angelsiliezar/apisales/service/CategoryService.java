package com.angelsiliezar.apisales.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.angelsiliezar.apisales.model.Category;
import com.angelsiliezar.apisales.repository.ICategoryRepository;
import com.angelsiliezar.apisales.util.ResourceNotFoundException;

@Service
public class CategoryService implements ICategoryService {

    @Autowired
    private ICategoryRepository categoryRepository;

    @Override
    public List<Category> listCategories() {

        List<Category> categories = categoryRepository.findAll();

        if (categories.isEmpty() || categories == null) {
            throw new ResourceNotFoundException("There are no categories in the list yet.");

        }

        return categories;
    }

    @Override
    public void saveCategory(Category category) {
        categoryRepository.save(category);
    }

    @Override
    public void updateCategory(Long id, Category newCategory) {
        Category oldCategory = categoryRepository.findById(id).orElse(null);

        if (oldCategory == null) {
            throw new ResourceNotFoundException("The category with ID: " + id + " does not exist.");
        }

        oldCategory.setDescription(newCategory.getDescription());

        categoryRepository.save(oldCategory);
    }

    @Override
    public Category findCategoryById(Long id) {

        Category category = categoryRepository.findById(id).orElse(null);

        if (category == null) {
            throw new ResourceNotFoundException("The category with ID: " + id + " does not exist.");

        }

        return category;
    }

    @Override
    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id).orElse(null);

        if (category == null) {
            throw new ResourceNotFoundException("The category with ID: " + id + " does not exist.");
        }

        categoryRepository.delete(category);
    }

}
