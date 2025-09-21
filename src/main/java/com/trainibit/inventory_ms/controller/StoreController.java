package com.trainibit.inventory_ms.controller;


import com.trainibit.inventory_ms.dto.request.StoreRequest;
import com.trainibit.inventory_ms.dto.response.StoreResponse;
import com.trainibit.inventory_ms.model.Store;
import com.trainibit.inventory_ms.service.StoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/stores")
public class StoreController {

    @Autowired
    private StoreService storeService;


    @GetMapping()
    public ResponseEntity<List<StoreResponse>> getAllStore(){
        return ResponseEntity.ok(storeService.getAllStores());
    }

    @GetMapping("/{idStore}")
    public ResponseEntity<StoreResponse> getStoreById(@PathVariable Long idStore){
        return ResponseEntity.ok(storeService.getStoreById(idStore));
    }

    @PostMapping()
    public ResponseEntity<StoreResponse> createStore(@RequestBody StoreRequest storeRequest){
        return ResponseEntity.ok(storeService.createStore(storeRequest));
    }
}
