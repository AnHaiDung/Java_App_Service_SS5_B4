package com.demo.ss5_b4.repository;

import com.demo.ss5_b4.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
