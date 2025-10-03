package com.angelsiliezar.apisales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.angelsiliezar.apisales.model.Product;

public interface IProductRepository extends JpaRepository<Product, Long>{

}
