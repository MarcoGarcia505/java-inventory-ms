package com.trainibit.inventory_ms.service;

import com.trainibit.inventory_ms.dto.request.StoreRequest;
import com.trainibit.inventory_ms.dto.response.StoreResponse;
import com.trainibit.inventory_ms.error.NoSuchElementException;
import com.trainibit.inventory_ms.model.Store;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface StoreService {
    List<StoreResponse> getAllStores();
    StoreResponse getStoreById(Long idStore) throws NoSuchElementException;
    StoreResponse createStore(StoreRequest store);
    Store getStore(Long idStore);

}
