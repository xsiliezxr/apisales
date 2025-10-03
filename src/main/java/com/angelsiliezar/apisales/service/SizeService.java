package com.angelsiliezar.apisales.service;

import com.angelsiliezar.apisales.model.Size;
import com.angelsiliezar.apisales.repository.ISizeRepository;
import com.angelsiliezar.apisales.util.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SizeService implements ISizeService {

    @Autowired
    ISizeRepository sizeRepository;

    @Override
    public List<Size> listSize() {

        List<Size> sizes = sizeRepository.findAll();

        if (sizes.isEmpty() || sizes == null) {
            throw new ResourceNotFoundException("There are no sizes in the list yet.");

        }

        return sizes;
    }

    @Override
    public void setterSize(Size size) {
        sizeRepository.save(size);
    }

    @Override
    public void updateSize(Long id, Size newSize) {
        Size oldSize = sizeRepository.findById(id).orElse(null);

        if (oldSize == null) {
            throw new ResourceNotFoundException("The size with ID: " + id + " does not exist.");

        }

        oldSize.setDescription(newSize.getDescription());

        sizeRepository.save(oldSize);
    }

    @Override
    public Size searchSizeById(Long id) {
        Size size = sizeRepository.findById(id).orElse(null);

        if (size == null) {
            throw new ResourceNotFoundException("The size with ID: " + id + " does not exist.");

        }

        return size;
    }

    @Override
    public void deleteSize(Long id) {
        Size size = sizeRepository.findById(id).orElse(null);

        if (size == null) {
            throw new ResourceNotFoundException("The size with ID: " + id + " does not exist.");

        }
        sizeRepository.delete(size);
    }
}
