package com.example.multisede.aplication.service;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.domain.port.in.InventoryCommandPortIn;
import com.example.multisede.domain.port.out.InventoryInterfacePortOut;
import com.example.multisede.infrastruture.exception.StockInsuficienteException;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class InventoryCommandService implements InventoryCommandPortIn {

    private final InventoryInterfacePortOut inventoryPortOut;

    @Override
    @Transactional
    @CacheEvict(
            value = "inventory",
            key = "#store.name() + ':' + #skuId"
    )
    public void inventoryStock(String skuId, Store store, int stock) {

        if (stock == 0) {
            throw new IllegalArgumentException("La cantidad no puede ser cero");
        }

        Inventory inventory = inventoryPortOut
                .findBySkuIdAndStore(skuId, store)
                .orElseThrow(() ->
                        new RuntimeException("Inventory not found")
                );

        int nuevoStock = inventory.getStock() + stock;

        if (nuevoStock < 0) {
            throw new StockInsuficienteException(
                    "Stock insuficiente para el producto " + skuId +
                            " en la tienda " + store
            );
        }

        inventory.setStock(nuevoStock);
        inventory.setUpdatedAt(LocalDateTime.now());

        inventoryPortOut.save(inventory);
    }

    @Transactional
    public Inventory createInventory(Inventory inventory) {

        System.out.println("Creating inventory: " + inventory);

        if (inventory.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }

        return inventoryPortOut.save(inventory);
    }

}
