package com.example.multisede.infrastruture.repository.mapper;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.entity.InventoryId;
import com.example.multisede.infrastruture.repository.entity.InventoryEntity;

import java.time.LocalDateTime;


public class InventoryEntityMapper {

    private InventoryEntityMapper() {}

    public static InventoryEntity toEntity(Inventory inventory) {

        InventoryEntity entity = new InventoryEntity();

        InventoryId id = new InventoryId(
                inventory.getSkuId(),
                inventory.getStore()
        );

        entity.setId(id);
        entity.setStock(inventory.getStock());
        entity.setPrice(inventory.getPrice());
        entity.setUpdatedAt(
                inventory.getUpdatedAt() != null
                        ? inventory.getUpdatedAt()
                        : LocalDateTime.now()
        );

        return entity;
    }

    public static Inventory toDomain(InventoryEntity entity) {

        Inventory domain = new Inventory();
        domain.setSkuId(entity.getId().getSkuId());
        domain.setStore(entity.getId().getStore());
        domain.setStock(entity.getStock());
        domain.setPrice(entity.getPrice());
        domain.setUpdatedAt(entity.getUpdatedAt());

        return domain;
    }
}
