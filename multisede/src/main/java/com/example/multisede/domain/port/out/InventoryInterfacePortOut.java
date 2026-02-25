package com.example.multisede.domain.port.out;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;

import java.util.List;
import java.util.Optional;

public interface InventoryInterfacePortOut {

    Optional<Inventory> findBySkuIdAndStore(String skuId, Store store);

    Inventory save(Inventory inventory);

    void adjustStock(String skuId, Store store, int stock);

    List<Inventory> findBySkuId(String skuId);
}


