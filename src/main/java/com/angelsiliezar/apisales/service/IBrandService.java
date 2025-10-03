package com.angelsiliezar.apisales.service;

import com.angelsiliezar.apisales.model.Brand;

import java.util.List;

public interface IBrandService {
    //Listar
    public List<Brand> brandList();

    // Agregar
    public Brand setterBrand(Brand brand);

    // Buscar
    public Brand searchBrandById(Long id);

    // Editar
    public Brand updateBrand(Long id, Brand newBrand);

    // Eliminar
    public void deleteBrand(Long id);
}
