package com.trainibit.inventory_ms.dto.request;

import lombok.Data;

@Data
public class StoreRequest {
    private String name;
    private String firstAddress;
    private String secondAddress;
    private String thirdAddress;
}
