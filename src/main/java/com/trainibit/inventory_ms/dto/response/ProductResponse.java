package com.trainibit.inventory_ms.dto.response;

import com.trainibit.inventory_ms.model.Category;
import com.trainibit.inventory_ms.model.Store;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class ProductResponse {
    private Long id;
    private String sku;
    private String name;
    private Integer stock;
    private Double price;
    private Long categoryId;
    private Long storeId;
}
