package com.trainibit.inventory_ms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class ProductUpdateRequest {
    private String sku;
    private String name;
    @PositiveOrZero
    private Integer stock;
    @PositiveOrZero
    private Double price;
    @Positive
    private Long categoryId;
    @Positive
    private Long storeId;
}
