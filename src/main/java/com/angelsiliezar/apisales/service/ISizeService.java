package com.angelsiliezar.apisales.service;

import com.angelsiliezar.apisales.model.Size;

import java.util.List;

public interface ISizeService {

    // Listar
    public List<Size> listSize();

    // Agregar
    public void setterSize(Size size);

    // Buscar
    public Size searchSizeById(Long id);

    // Editar
    public void updateSize(Long id, Size newSize);

    // Eliminar
    public void deleteSize(Long id);


}
