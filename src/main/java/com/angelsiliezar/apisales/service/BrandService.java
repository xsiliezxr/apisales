package com.angelsiliezar.apisales.service;

import com.angelsiliezar.apisales.model.Brand;
import com.angelsiliezar.apisales.repository.IBrandRepository;
import com.angelsiliezar.apisales.util.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandService implements IBrandService {

    @Autowired
    IBrandRepository brandRepository;

    @Override
    public List<Brand> brandList() {

        List<Brand> brands = brandRepository.findAll();

        if (brands.isEmpty() || brands == null) {
            throw new ResourceNotFoundException("There are no brands in the list yet.");

        }

        return brands;
    }

    @Override
    public Brand setterBrand(Brand brand) {
        return brandRepository.save(brand);
    }

    @Override
    public Brand updateBrand(Long id, Brand newBrand) {
        Brand oldBrand = brandRepository.findById(id).orElse(null);

        if (oldBrand == null) {
            throw new ResourceNotFoundException("The brand with ID: " + id + " does not exist.");

        }

        oldBrand.setDescription(newBrand.getDescription());

        return brandRepository.save(oldBrand);
    }

    @Override
    public Brand searchBrandById(Long id) {

        Brand brand = brandRepository.findById(id).orElse(null);

        if (brand == null) {
            throw new ResourceNotFoundException("The brand with ID: " + id + " does not exist.");

        }
        return brand;
    }

    @Override
    public void deleteBrand(Long id) {

        Brand brand = brandRepository.findById(id).orElse(null);

        if (brand == null) {
            throw new ResourceNotFoundException("The brand with ID: " + id + " does not exist.");
        }

        brandRepository.delete(brand);
    }
}
