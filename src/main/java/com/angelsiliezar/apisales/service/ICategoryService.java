package com.angelsiliezar.apisales.service;

import java.util.List;

import com.angelsiliezar.apisales.model.Category;

public interface ICategoryService {

    // Listar
    public List<Category> listCategories();

    // Agregar
    public void saveCategory(Category category);

    // Buscar
    public Category findCategoryById(Long id);

    // Editar
    public void updateCategory(Long id, Category newCategory);

    // Eliminar
    public void deleteCategory(Long id);
}
