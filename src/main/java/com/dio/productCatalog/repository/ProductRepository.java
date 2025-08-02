package com.dio.productCatalog.repository;

import com.dio.productCatalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    void findByCategory(String category);
}
