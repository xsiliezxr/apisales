package com.angelsiliezar.apisales.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
@Table(name = "Products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "The product description is required.")
    private String description;

    @Column(columnDefinition = "DECIMAL(10,2) DEFAULT 0.00 ")
    private Float unit_price;
    @Column(columnDefinition = "DECIMAL(10,2) DEFAULT 0.00")
    private Float dozen_price;
    @Column(columnDefinition = "DECIMAL(10,2) DEFAULT 0.00")
    private Float fleet_price;

    @NotNull(message = "The brand is required.")
    @ManyToOne
    private Brand brands;

    @NotNull(message = "The category is required.")
    @ManyToOne
    private Category categories;

    @NotNull(message = "The size is required.")
    @ManyToOne
    private Size sizes;

}
