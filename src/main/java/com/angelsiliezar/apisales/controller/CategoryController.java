package com.angelsiliezar.apisales.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.angelsiliezar.apisales.model.Category;
import com.angelsiliezar.apisales.service.CategoryService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
@RestController
@RequestMapping(value = "Category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;
    private final Map<String, String> response = new HashMap<>();

    // Listar
    @GetMapping("/")
    public List<Category> listCategories() {
        return categoryService.listCategories();
    }

    // Agregar
    @PostMapping("/")
    public ResponseEntity<Map<String, String>> saveCategory(@Valid @RequestBody Category category) {
        categoryService.saveCategory(category);
        response.put("message", "The category was created successfully.");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Buscar
    @GetMapping("/{id}")
    public Category findCategoryById(@PathVariable Long id) {
        return categoryService.findCategoryById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        response.put("message", "The category with ID " + id + " was deleted successfully.");
        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> editCategory(@PathVariable Long id,
            @Valid @RequestBody Category newCategory) {
        categoryService.updateCategory(id, newCategory);
        response.put("message", "The category with ID " + id + " was updated successfully.");
        return ResponseEntity.ok().body(response);
    }
}
