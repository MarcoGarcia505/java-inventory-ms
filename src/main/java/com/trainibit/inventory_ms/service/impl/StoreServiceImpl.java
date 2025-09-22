package com.trainibit.inventory_ms.service.impl;

import com.trainibit.inventory_ms.dto.request.StoreRequest;
import com.trainibit.inventory_ms.dto.response.StoreResponse;
import com.trainibit.inventory_ms.error.NoSuchElementException;
import com.trainibit.inventory_ms.mapper.StoreMapper;
import com.trainibit.inventory_ms.model.Store;
import com.trainibit.inventory_ms.repository.StoreRepository;
import com.trainibit.inventory_ms.service.StoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StoreServiceImpl implements StoreService {

    @Autowired
    private StoreRepository storeRepository;

    @Autowired
    private StoreMapper storeMapper;

    @Override
    public List<StoreResponse> getAllStores() {
        List<Store> stores = storeRepository.findAll();
        return storeMapper.entityToResponseAll(stores);
    }

    @Override
    public StoreResponse getStoreById(Long idStore) throws NoSuchElementException {
        Store store = storeRepository.findById(idStore).orElseThrow(() -> new NoSuchElementException("The shop doesn't exits"));
        return storeMapper.entityToResponse(store);
    }

    @Override
    public Store getStore(Long idStore) {
        Store store = storeRepository.findById(idStore).orElseThrow();
        return store;
    }

    @Override
    public StoreResponse createStore(StoreRequest storeRequest) {
        Store newStore = new Store();
        newStore.setName(storeRequest.getName());
        newStore.setFirstAddress(storeRequest.getFirstAddress());
        newStore.setSecondAddress(storeRequest.getSecondAddress());
        newStore.setThirdAddress(storeRequest.getThirdAddress());

        return storeMapper.entityToResponse(storeRepository.save(newStore));
    }
}
