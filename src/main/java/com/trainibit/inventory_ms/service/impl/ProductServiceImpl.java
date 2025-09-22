package com.trainibit.inventory_ms.service.impl;

import com.trainibit.inventory_ms.dto.request.ProductRequest;
import com.trainibit.inventory_ms.dto.request.ProductUpdateRequest;
import com.trainibit.inventory_ms.dto.response.ProductResponse;
import com.trainibit.inventory_ms.error.NoSuchElementException;
import com.trainibit.inventory_ms.mapper.ProductMapper;
import com.trainibit.inventory_ms.model.Category;
import com.trainibit.inventory_ms.model.Product;
import com.trainibit.inventory_ms.model.Store;
import com.trainibit.inventory_ms.repository.ProductRepository;
import com.trainibit.inventory_ms.service.CategoryService;
import com.trainibit.inventory_ms.service.ProductService;
import com.trainibit.inventory_ms.service.StoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private StoreService storeService;

    @Autowired
    private CategoryService categoryService;

    @Override
    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        Page<ProductResponse> products = productRepository.findAll(pageable).map(item -> productMapper.entityToResponse(item));
        return products;
    }

    @Override
    public Page<ProductResponse> getAllProductsByNameCategoryShop(String name, Long categoryId, Long shopId, Pageable pageable) {
        Page<ProductResponse> products = productRepository.findByNameContainingIgnoreCaseAndCategory_IdAndStore_Id(name, categoryId, shopId, pageable).map(item -> productMapper.entityToResponse(item));
        return products;
    }

    @Override
    public Page<ProductResponse> getAllProductsByNameCategory(String name, Long categoryId, Pageable pageable) {
        Page<ProductResponse> products = productRepository.findByNameContainingIgnoreCaseAndCategory_Id(name, categoryId, pageable).map(item -> productMapper.entityToResponse(item));
        return products;
    }

    @Override
    public ProductResponse getProductById(Long productId) throws NoSuchElementException {
        Product product = productRepository.findById(productId.longValue()).orElseThrow(() -> new NoSuchElementException("The product doesn't exist"));
        return productMapper.entityToResponse(product);
    }

    @Override
    public Product getProduct(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow();
        return product;
    }

    @Override
    public ProductResponse getProductAllByNameCategory(String productName, Long productCategory) {
        Product product = productRepository.findById(1L).orElseThrow();
        return productMapper.entityToResponse(product);
    }

    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {
        Store store = storeService.getStore(productRequest.getStoreId());
        Category category = categoryService.getCategory(productRequest.getCategoryId());

        Product product = new Product();
        product.setSku(productRequest.getSku());
        product.setName(productRequest.getName());
        product.setStock(productRequest.getStock());
        product.setPrice(productRequest.getPrice());
        product.setStore(store);
        product.setCategory(category);

        return productMapper.entityToResponse(productRepository.save(product));
    }

    @Override
    public ProductResponse updateProduct(Long idProduct, ProductUpdateRequest productUpdateRequest) {
        Product product = getProduct(idProduct);

        if (productUpdateRequest.getSku() != null) {
            product.setSku(productUpdateRequest.getSku());
        }
        if (productUpdateRequest.getName() != null) {
            product.setName(productUpdateRequest.getName());
        }
        if (productUpdateRequest.getStock() != null) {
            product.setStock(productUpdateRequest.getStock());
        }
        if (productUpdateRequest.getPrice() != null) {
            product.setPrice(productUpdateRequest.getPrice());
        }
        if (productUpdateRequest.getCategoryId() != null) {
            Category category = categoryService.getCategory(productUpdateRequest.getCategoryId());
            product.setCategory(category);
        }
        if (productUpdateRequest.getStoreId() != null) {
            Store store = storeService.getStore(productUpdateRequest.getStoreId());
            product.setStore(store);
        }

        return productMapper.entityToResponse(productRepository.save(product));
    }

    @Override
    public void deleteProduct(Long idProduct) {
        Product product = getProduct(idProduct);
        productRepository.delete(product);
    }
}
