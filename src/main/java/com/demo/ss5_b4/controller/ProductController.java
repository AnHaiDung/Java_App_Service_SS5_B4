package com.demo.ss5_b4.controller;

import com.demo.ss5_b4.model.entity.Product;
import com.demo.ss5_b4.model.response.ApiDataResponse;
import com.demo.ss5_b4.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<Page<Product>>> getAllProducts(@RequestParam (value = "page",defaultValue = "1")Integer page) {
        int size = 2;
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Lấy danh sách sản phẩm thành công!", productService.getAllProducts(page,size),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/{proId}")
    public ResponseEntity<ApiDataResponse<Product>> getProductById(@PathVariable("proId") Long proId) {
        Product product = productService.getProductById(proId);
        if (product != null) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Tìm thấy sản phẩm mã số " + proId + " thành công!",
                    product,
                    HttpStatus.OK
            ), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "Không tìm thấy sản phẩm mã số " + proId,
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Product>> insertProduct( @RequestBody Product product) {
        Product savedProduct = productService.insertProduct(product);
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm mới sản phẩm " + product.getProName() + " thành công!",
                savedProduct,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{proId}")
    public ResponseEntity<ApiDataResponse<Product>> updateProduct(@PathVariable("proId") Long proId, @RequestBody Product product) {
        Product updatedProduct = productService.updateProduct(proId, product);

        if (updatedProduct != null) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Cập nhật toàn bộ sản phẩm " + proId + " thành công",
                    updatedProduct,
                    HttpStatus.OK
            ), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "Cập nhật thất bại! Không tìm thấy sản phẩm mã số " + proId,
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
    }

    // 5. Cập nhật một phần thông tin sản phẩm
    @PatchMapping("/{proId}")
    public ResponseEntity<ApiDataResponse<Product>> updatePartialProduct(
            @RequestBody Product product,
            @PathVariable("proId") Long proId) {

        Product patchedProduct = productService.updatePartialProduct(proId, product);

        if (patchedProduct != null) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Cập nhật một phần sản phẩm " + proId + " thành công",
                    patchedProduct,
                    HttpStatus.OK
            ), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "Cập nhật thất bại Không tìm thấy sản phẩm mã số " + proId,
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
    }

    // 6. Xóa sản phẩm theo ID
    @DeleteMapping("/{proId}")
    public ResponseEntity<ApiDataResponse<Void>> deleteProduct(@PathVariable("proId") Long proId) {
        boolean isDeleted = productService.deleteProduct(proId);

        if (isDeleted) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Xóa sản phẩm mã số " + proId + " thành công!",
                    null,
                    HttpStatus.NO_CONTENT
            ), HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "Xóa thất bại! Không tìm thấy sản phẩm mã số " + proId,
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
    }
}
