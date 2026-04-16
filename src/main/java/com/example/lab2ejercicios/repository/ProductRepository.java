package com.example.lab2ejercicios.repository;
import com.example.lab2ejercicios.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByProductNameContainingIgnoreCase(String productName);
    List<Product> findByUnitPriceGreaterThan(Double unitPrice);
}
