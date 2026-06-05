package com.example.springmvcproductmanager.repository;

import com.example.springmvcproductmanager.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByNameContains(String keyword);
}
