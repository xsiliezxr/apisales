package com.angelsiliezar.apisales.controller;

import com.angelsiliezar.apisales.model.Brand;
import com.angelsiliezar.apisales.service.BrandService;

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
@RequestMapping(value = "/Brand")
public class BrandController {

    @Autowired
    BrandService brandService;
    private final Map<String, String> response = new HashMap<>();

    // Listar
    @GetMapping("/")
    public List<Brand> brandList() {
        return brandService.brandList();
    }

    // Agregar
    @PostMapping("/")
    public ResponseEntity<Map<String, String>> addBrand(@Valid @RequestBody Brand brand) {

        brandService.setterBrand(brand);

        response.put("message", "The brand added successfully.");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Buscar
    @GetMapping("/{id}")
    public Brand searchBrandById(@PathVariable Long id) {
        return brandService.searchBrandById(id);
    }

    // Editar
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> editBrand(@PathVariable Long id, @Valid @RequestBody Brand newBrand) {
        brandService.updateBrand(id, newBrand);
        response.put("message", "Brand with ID " + id + " updated successfully.");
        return ResponseEntity.ok().body(response);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteBrand(@PathVariable Long id) {
        brandService.deleteBrand(id);
        response.put("message", "Brand with ID " + id + " deleted successfully.");
        return ResponseEntity.ok().body(response);
    }

}
