package com.trainibit.inventory_ms.service.impl;

import com.trainibit.inventory_ms.dto.request.ProductRequest;
import com.trainibit.inventory_ms.dto.response.ProductResponse;
import com.trainibit.inventory_ms.mapper.ProductMapper;
import com.trainibit.inventory_ms.model.Product;
import com.trainibit.inventory_ms.repository.ProductRepository;
import com.trainibit.inventory_ms.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;

    @Override
    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return productMapper.entityToResponseAll(products);
    }

    @Override
    public Product getProductById(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow();
        return product;
    }

    @Override
    public ProductResponse getProductAllByNameCategory(String productName, Long productCategory) {
        Product product = productRepository.findById(productId).orElseThrow();
        return productMapper.entityToResponse(product);
    }

    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = new Product();
        product.setSku(productRequest.getSku());
        product.setName(productRequest.getName());
        product.setStock(productRequest.getStock());
        product.setPrice(productRequest.getPrice());

        return productMapper.entityToResponse(productRepository.save(product));
    }

    @Override
    public ProductResponse updateProduct(Long idProduct, ProductRequest productRequest) {
        Product product = getProductById(idProduct);
        return null;
    }

    @Override
    public void deleteProduct(Long idProduct) {
        productRepository.deleteById(idProduct);
    }
}
