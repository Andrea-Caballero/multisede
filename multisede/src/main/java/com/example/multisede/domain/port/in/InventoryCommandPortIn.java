package com.example.multisede.domain.port.in;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;

public interface InventoryCommandPortIn {

    void inventoryStock(String skuId, Store store, int stock);

    Inventory createInventory(Inventory inventory);
}
