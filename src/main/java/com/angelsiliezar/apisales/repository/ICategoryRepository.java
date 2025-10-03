package com.angelsiliezar.apisales.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.angelsiliezar.apisales.model.Category;

public interface ICategoryRepository extends JpaRepository<Category, Long> {
}
