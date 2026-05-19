package com.demo.ss5_b4.service;

import com.demo.ss5_b4.model.entity.Product;
import org.springframework.data.domain.Page;

public interface ProductService {
    Page<Product> getAllProducts(Integer page, Integer size);
    Product getProductById(Long proId);
    Product insertProduct(Product product);
    Product updateProduct(Long proId, Product productDetails);
    Product updatePartialProduct(Long proId, Product productDetails);
    boolean deleteProduct(Long proId);
}
