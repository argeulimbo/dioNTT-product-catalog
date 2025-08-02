package com.dio.productCatalog.service;

import com.dio.productCatalog.model.Product;
import com.dio.productCatalog.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepository serviceRepository;

    public Product createProduct(Product product) {
        return serviceRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return serviceRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return serviceRepository.findById(id);
    }

    public Optional<Product> updateProduct(Long id, Product productDetails) {
        return serviceRepository.findById(id).map(product -> {
            product.setName(productDetails.getName());
            product.setDescription(productDetails.getDescription());
            product.setPrice(productDetails.getPrice());
            return serviceRepository.save(product);
        });
    }

    public boolean deleteProduct(Long id) {
        if (serviceRepository.existsById(id)) {
            serviceRepository.deleteById(id);
            return true;
        }
        else {
            return false;
        }
    }

}
