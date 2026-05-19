package com.demo.ss5_b4.service.impl;

import com.demo.ss5_b4.model.entity.Product;
import com.demo.ss5_b4.repository.ProductRepository;
import com.demo.ss5_b4.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;


    @Override
    public Page<Product> getAllProducts(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page - 1,size);
        return productRepository.findAll(pageable);
    }

    @Override
    public Product getProductById(Long proId) {
        return productRepository.findById(proId).orElse(null);
    }

    @Override
    public Product insertProduct(Product product) {
        product.setProId(null);
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Long proId, Product productDetails) {
        Product existingProduct = productRepository.findById(proId).orElse(null);

        if (existingProduct == null) {
            return null;
        }

        existingProduct.setProName(productDetails.getProName());
        existingProduct.setPrice(productDetails.getPrice());
        return productRepository.save(existingProduct);
    }

    @Override
    public Product updatePartialProduct(Long proId, Product productDetails) {
        Product existingProduct = productRepository.findById(proId).orElse(null);

        if (existingProduct == null) {
            return null;
        }
        if (productDetails.getProName() != null && !productDetails.getProName().trim().isEmpty()) {
            existingProduct.setProName(productDetails.getProName());
        }
        if (productDetails.getPrice() > 0) {
            existingProduct.setPrice(productDetails.getPrice());
        }

        return productRepository.save(existingProduct);
    }

    @Override
    public boolean deleteProduct(Long proId) {
        if (productRepository.existsById(proId)) {
            productRepository.deleteById(proId);
            return true;
        }
        return false;
    }
}
