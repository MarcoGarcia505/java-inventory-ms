package com.trainibit.inventory_ms.dto.response;

import com.trainibit.inventory_ms.model.Store;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StoreResponse {
    private Long id;
    private String name;
    private String firstAddress;
    private String secondAddress;
    private String thirdAddress;
}
