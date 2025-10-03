package com.angelsiliezar.apisales.service;

import com.angelsiliezar.apisales.model.Product;

import java.util.List;

public interface IProductService {

    // Listar
    public List<Product> listProduct();

    // Agregar
    public void setterProduct(Product product);

    // Buscar
    public Product searchProductById(Long id);

    // Editar
    public void updateProduct(Long id, Product newProduct);

    // Eliminar
    public void deleteProduct(Long id);

}
