package com.example.multisede.domain.port.in;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;

import java.util.Optional;

public interface InventoryQueryPortIn {

    Optional<Inventory> findInventory(String skuId, Store store);
}
