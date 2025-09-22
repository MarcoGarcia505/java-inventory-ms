package com.trainibit.inventory_ms.service;

import com.trainibit.inventory_ms.dto.request.ProductRequest;
import com.trainibit.inventory_ms.dto.request.ProductUpdateRequest;
import com.trainibit.inventory_ms.dto.response.ProductResponse;
import com.trainibit.inventory_ms.error.NoSuchElementException;
import com.trainibit.inventory_ms.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    Page<ProductResponse> getAllProducts(Pageable pageable);
    Page<ProductResponse> getAllProductsByNameCategoryShop(String name, Long categoryId, Long shopId, Pageable pageable);
    Page<ProductResponse> getAllProductsByNameCategory(String name, Long categoryId, Pageable pageable);
    ProductResponse getProductById(Long productId) throws NoSuchElementException;
    Product getProduct(Long productId);
    ProductResponse getProductAllByNameCategory(String productName, Long productCategory);
    ProductResponse createProduct(ProductRequest productRequest);
    ProductResponse updateProduct(Long idProduct, ProductUpdateRequest productRequest);
    void deleteProduct(Long idProduct);



}
