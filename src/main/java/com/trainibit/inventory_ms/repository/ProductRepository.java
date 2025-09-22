package com.trainibit.inventory_ms.repository;

import com.trainibit.inventory_ms.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findByNameContainingIgnoreCaseAndCategory_Id(String name, Long categoryId, Pageable pageable);
    Page<Product> findByNameContainingIgnoreCaseAndCategory_IdAndStore_Id(String nameProduct, Long categoryId, Long ShopId, Pageable pageable);
}
