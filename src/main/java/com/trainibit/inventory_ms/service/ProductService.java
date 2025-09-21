package com.trainibit.inventory_ms.service;

import com.trainibit.inventory_ms.dto.request.ProductRequest;
import com.trainibit.inventory_ms.dto.response.ProductResponse;
import com.trainibit.inventory_ms.model.Product;

import java.util.List;

public interface ProductService {
    List<ProductResponse> getAllProducts();
    Product getProductById(Long productId);
    ProductResponse getProductAllByNameCategory(String productName, Long productCategory);
    ProductResponse createProduct(ProductRequest productRequest);
    ProductResponse updateProduct(Long idProduct, ProductRequest productRequest);
    void deleteProduct(Long idProduct);



}
