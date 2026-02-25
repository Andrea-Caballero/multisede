package com.example.multisede.aplication.service;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.domain.port.in.InventoryQueryPortIn;
import com.example.multisede.domain.port.out.InventoryInterfacePortOut;
import org.springframework.cache.annotation.Cacheable;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class InventoryQueryService implements InventoryQueryPortIn {

    private final InventoryInterfacePortOut inventoryPortOut;

    @Override
    @Cacheable(
            value = "inventory",
            key = "#store.name() + ':' + #skuId"
    )
    public Optional<Inventory> findInventory(String skuId, Store store) {
        return inventoryPortOut.findBySkuIdAndStore(skuId, store);
    }

    public List<Inventory> getInventoryBySku(String skuId) {
        return inventoryPortOut.findBySkuId(skuId);
    }

}
