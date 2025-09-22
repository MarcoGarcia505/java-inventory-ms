package com.trainibit.inventory_ms.controller;

import com.trainibit.inventory_ms.dto.request.ProductRequest;
import com.trainibit.inventory_ms.dto.request.ProductUpdateRequest;
import com.trainibit.inventory_ms.dto.response.ProductResponse;
import com.trainibit.inventory_ms.model.Product;
import com.trainibit.inventory_ms.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/{idProduct}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long idProduct) {
        return ResponseEntity.ok(productService.getProductById(idProduct));
    }

    @GetMapping
    public ResponseEntity<Page<ProductResponse>> getAllProducts(@PageableDefault(page = 0, size = 10, sort = {}) Pageable pageable) {
        return ResponseEntity.ok(productService.getAllProducts(pageable));
    }

    @GetMapping("/filters-by-shop")
    public ResponseEntity<Page<ProductResponse>> getAllProductsByNameCategoryShop(@RequestParam String name, @RequestParam Long categoryId, @RequestParam Long shopId, @PageableDefault(page = 0, size = 10, sort = {}) Pageable pageable) {
        return ResponseEntity.ok(productService.getAllProductsByNameCategoryShop(name, categoryId, shopId, pageable));
    }

    @GetMapping("/filters-by-category")
    public ResponseEntity<Page<ProductResponse>> getAllProductsByNameCategory(@RequestParam String name, @RequestParam Long categoryId, @PageableDefault(page = 0, size = 10, sort = {}) Pageable pageable) {
        return ResponseEntity.ok(productService.getAllProductsByNameCategory(name, categoryId, pageable));
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest productRequest) {
        return ResponseEntity.ok(productService.createProduct(productRequest));
    }

    @PutMapping("/{idProduct}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long idProduct, @Valid @RequestBody ProductUpdateRequest productUpdateRequest) {
        return ResponseEntity.ok(productService.updateProduct(idProduct, productUpdateRequest));
    }

    @DeleteMapping("/{idProduct}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long idProduct) {
        productService.deleteProduct(idProduct);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
