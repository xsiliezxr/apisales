package com.angelsiliezar.apisales.controller;

import com.angelsiliezar.apisales.model.Size;
import com.angelsiliezar.apisales.service.SizeService;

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
@RequestMapping("Size")
public class SizeController {

    @Autowired
    SizeService sizeService;

    private final Map<String, String> response = new HashMap<>();

    // Listar
    @GetMapping("/")
    public List<Size> listSize() {
        return sizeService.listSize();
    }

    // Buscar
    @GetMapping("/{id}")
    public Size searchSizeById(@PathVariable Long id) {
        return sizeService.searchSizeById(id);
    }

    // Agregar
    @PostMapping("/")
    public ResponseEntity<Map<String, String>> addSize(@Valid @RequestBody Size size) {
        sizeService.setterSize(size);
        response.put("message", "Size added successfully.");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Editar
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> updateSize(@PathVariable Long id, @Valid @RequestBody Size newSize) {
        sizeService.updateSize(id, newSize);
        response.put("message", "Size with ID " + id + " updated successfully.");
        return ResponseEntity.ok().body(response);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteSize(@PathVariable Long id) {
        sizeService.deleteSize(id);
        response.put("message", "Size with ID " + id + " deleted successfully.");
        return ResponseEntity.ok().body(response);
    }

}
