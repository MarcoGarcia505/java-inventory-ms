package com.trainibit.inventory_ms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class ProductRequest {
    @NotBlank
    @NotNull
    private String sku;
    @NotBlank
    @NotNull
    private String name;
    @PositiveOrZero
    @NotNull
    private Integer stock;
    @Positive
    @NotNull
    private Double price;
    @Positive
    private Long categoryId;
    @Positive
    private Long storeId;
}
