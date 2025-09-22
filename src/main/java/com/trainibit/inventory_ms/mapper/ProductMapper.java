package com.trainibit.inventory_ms.mapper;

import com.trainibit.inventory_ms.dto.response.ProductResponse;
import com.trainibit.inventory_ms.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class ProductMapper {

    public ProductResponse entityToResponse(Product product) {
        ProductResponse productResponse = new ProductResponse();
        productResponse.setId(product.getId());
        productResponse.setSku(product.getSku());
        productResponse.setName(product.getName());
        productResponse.setStock(product.getStock());
        productResponse.setPrice(product.getPrice());
        productResponse.setStoreId(product.getStore().getId());
        productResponse.setCategoryId(product.getCategory().getId());

        return productResponse;
    }

    public List<ProductResponse> entityToResponseAll(List<Product> products) {
        List<ProductResponse> productsResponse = new ArrayList<>();
        products.forEach(item -> productsResponse.add(entityToResponse(item)));

        return productsResponse;
    }
}
