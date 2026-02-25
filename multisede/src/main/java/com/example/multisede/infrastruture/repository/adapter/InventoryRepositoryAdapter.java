package com.example.multisede.infrastruture.repository.adapter;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.domain.port.out.InventoryInterfacePortOut;
import com.example.multisede.infrastruture.repository.entity.InventoryEntity;
import com.example.multisede.infrastruture.repository.mapper.InventoryEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Component
@RequiredArgsConstructor
public class InventoryRepositoryAdapter
        implements InventoryInterfacePortOut {

    private final InventoryJpa inventoryJpa;

    @Override
    public Optional<Inventory> findBySkuIdAndStore(String skuId, Store store) {
        Optional<Inventory> result =
                inventoryJpa.findByIdSkuIdAndIdStore(skuId, store)
                        .map(InventoryEntityMapper::toDomain);

        System.out.println(">>> REPO RESULT PRESENT? " + result.isPresent());

        return result;
    }

    @Override
    public List<Inventory> findBySkuId(String skuId) {
        return inventoryJpa.findByIdSkuId(skuId)
                .stream()
                .map(InventoryEntityMapper::toDomain)
                .toList();
    }

    @Override
    public Inventory save(Inventory inventory) {

        String skuId = inventory.getSkuId();
        Store store = inventory.getStore();

        return inventoryJpa
                .findByIdSkuIdAndIdStore(skuId, store)
                .map(existing -> {
                    existing.setStock(inventory.getStock());
                    existing.setPrice(inventory.getPrice());
                    return InventoryEntityMapper.toDomain(
                            inventoryJpa.save(existing)
                    );
                })
                .orElseGet(() -> {
                    InventoryEntity entity =
                            InventoryEntityMapper.toEntity(inventory);
                    return InventoryEntityMapper.toDomain(
                            inventoryJpa.save(entity)
                    );
                });
    }


    @Transactional
    public Inventory createInventory(Inventory inventory) {

        String skuId = inventory.getSkuId();
        Store store = inventory.getStore();

        inventoryJpa.findByIdSkuIdAndIdStore(skuId, store)
                .ifPresent(i -> {
                    throw new IllegalArgumentException(
                            "El producto ya existe en la sede " + store
                    );
                });

        InventoryEntity entity =
                InventoryEntityMapper.toEntity(inventory);

        InventoryEntity saved = inventoryJpa.save(entity);

        return InventoryEntityMapper.toDomain(saved);
    }

    @Override
    @Transactional
    public void adjustStock(String skuId, Store store, int stock) {

        InventoryEntity entity = inventoryJpa
                .findByIdSkuIdAndIdStore(skuId, store)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe inventario para el SKU " + skuId + " en " + store
                ));

        entity.setStock(stock);
        inventoryJpa.save(entity);
    }
}
