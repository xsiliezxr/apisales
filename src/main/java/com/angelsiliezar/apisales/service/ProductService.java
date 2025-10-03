package com.angelsiliezar.apisales.service;

import com.angelsiliezar.apisales.model.Product;
import com.angelsiliezar.apisales.repository.IProductRepository;
import com.angelsiliezar.apisales.util.BadFormatException;
import com.angelsiliezar.apisales.util.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService implements IProductService {

    @Autowired
    private CategoryService categoryService;
    @Autowired
    private SizeService sizeService;
    @Autowired
    private BrandService brandService;

    @Autowired
    private IProductRepository productRepository;

    @Override
    public List<Product> listProduct() {
        List<Product> products = productRepository.findAll();

        if (products.isEmpty() || products == null) {
            throw new ResourceNotFoundException("There are no products in the list yet.");
        }

        return products;

    }

    @Override
    public void setterProduct(Product product) {
        validateProduct(product);
        // Validar que existan las llaves foraneas
        categoryService.findCategoryById(product.getCategories().getId());
        sizeService.searchSizeById(product.getSizes().getId());
        brandService.searchBrandById(product.getBrands().getId());
        productRepository.save(product);
    }

    @Override
    public void updateProduct(Long id, Product newProduct) {
        Product oldProduct = productRepository.findById(id).orElse(null);

        if (oldProduct == null) {
            throw new ResourceNotFoundException("The product with ID: " + id + " does not exist.");
        }

        // Validar que no se modifiquen las llaves foraneas ni primarias
        if ((newProduct.getId() != null) ||
                (newProduct.getBrands().getId() != null) ||
                (newProduct.getCategories().getId() != null) ||
                (newProduct.getSizes().getId() != null)) {
            throw new BadFormatException("Primary and foreign keys cannot be modified.");
        }

        oldProduct.setDescription(newProduct.getDescription());
        oldProduct.setUnit_price(newProduct.getUnit_price());
        oldProduct.setDozen_price(newProduct.getDozen_price());
        oldProduct.setFleet_price(newProduct.getFleet_price());

        validateProduct(oldProduct);
        productRepository.save(oldProduct);
    }

    private void validateProduct(Product product) {
        // Validar que los precios tengan un valor por defecto
        if (product.getUnit_price() == null)
            product.setUnit_price(0.00f);
        if (product.getDozen_price() == null)
            product.setDozen_price(0.00f);
        if (product.getFleet_price() == null)
            product.setFleet_price(0.00f);

        validatePrice(product.getUnit_price(), "Unit price");
        validatePrice(product.getDozen_price(), "Dozen price");
        validatePrice(product.getFleet_price(), "Fleet price");
    }

    private void validatePrice(Float price, String priceString) {
        // Validar que no sea negativo
        if (price < 0) {
            throw new BadFormatException(priceString + " cannot be negative.");
        }

        // Validar que tenga solo 2 decimales
        BigDecimal priceDecimal = new BigDecimal(price.toString());
        if (priceDecimal.scale() > 2) {
            throw new BadFormatException(priceString + " can only have up to 2 decimal places.");
        }

    }

    @Override
    public Product searchProductById(Long id) {

        Product product = productRepository.findById(id).orElse(null);

        if (product == null) {
            throw new ResourceNotFoundException("The product with ID: " + id + " does not exist.");

        }

        return product;
    }

    @Override
    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id).orElse(null);

        if (product == null) {
            throw new ResourceNotFoundException("The product with ID: " + id + " does not exist.");
        }

        productRepository.delete(product);
    }
}
