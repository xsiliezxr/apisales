package com.angelsiliezar.apisales.controller;

import com.angelsiliezar.apisales.model.Product;
import com.angelsiliezar.apisales.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RestController
@RequestMapping("Product")
public class ProductController {

    @Autowired
    private ProductService productService;
    private final Map<String, String> response = new HashMap<>();

    // Listar
    @GetMapping("/")
    public List<Product> listProduct() {
        return productService.listProduct();
    }

    // Buscar
    @GetMapping("/{id}")
    public Product searchProductById(@PathVariable Long id) {
        return productService.searchProductById(id);
    }

    // Agregar
    @PostMapping("/")
    public ResponseEntity<Map<String, String>> addProduct(@Valid @RequestBody Product product) {
        productService.setterProduct(product);
        response.put("message", "Product added successfully.");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    // Editar
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> updateProduct(@PathVariable Long id,
            @Valid @RequestBody Product newProduct) {

        productService.updateProduct(id, newProduct);
        response.put("message", "Product with ID " + id + " updated successfully.");
        return ResponseEntity.ok().body(response);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        response.put("message", "Product with ID " + id + " deleted successfully.");
        return ResponseEntity.ok().body(response);

    }

}
