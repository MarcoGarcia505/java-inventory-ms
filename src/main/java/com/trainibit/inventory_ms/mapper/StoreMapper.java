package com.trainibit.inventory_ms.mapper;

import com.trainibit.inventory_ms.dto.response.StoreResponse;
import com.trainibit.inventory_ms.model.Store;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StoreMapper {

    public StoreResponse entityToResponse(Store store){
        StoreResponse storeResponse = new StoreResponse();
        storeResponse.setId(store.getId());
        storeResponse.setName(store.getName());
        storeResponse.setFirstAddress(store.getFirstAddress());
        storeResponse.setSecondAddress(store.getSecondAddress());
        storeResponse.setThirdAddress(store.getThirdAddress());
        return storeResponse;
    }

    public List<StoreResponse> entityToResponseAll(List<Store> stores){
        List<StoreResponse> storesFormat = new ArrayList<>();
        stores.forEach(item -> storesFormat.add(entityToResponse(item)));
        return storesFormat;
    }
}
